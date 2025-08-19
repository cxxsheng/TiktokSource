package X;

import android.os.SystemClock;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.enteranim.utils.EnterAnimAppLogger;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0rj8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1603750rj8 implements InterfaceC1604510rkM {
    public final /* synthetic */ ViewOnClickListenerC1603730rj6 LIZ;

    public final void LIZIZ() {
        DataCenter dataCenter = this.LIZ.a;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_enter_anim_showing", Boolean.TRUE);
        }
    }

    public final void LIZ() {
        IMemberMessage.IEffectConfigBean iEffectConfigBean;
        int i;
        ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj6 = this.LIZ;
        if (viewOnClickListenerC1603730rj6.f3489m > 0 && viewOnClickListenerC1603730rj6.g != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj62 = this.LIZ;
            long j = jUptimeMillis - viewOnClickListenerC1603730rj62.f3489m;
            BaseEnterUserMessage baseEnterUserMessage = viewOnClickListenerC1603730rj62.g;
            String userId = baseEnterUserMessage.LIZ;
            Intrinsics.checkNotNullParameter(userId, "userId");
            try {
                if ((!(baseEnterUserMessage instanceof C1604630rkY) || j >= 30000) && ((iEffectConfigBean = baseEnterUserMessage.LJIIJ) == null || !EnterAnimAppLogger.LIZLLL(iEffectConfigBean, baseEnterUserMessage) || j >= 30000)) {
                    if (j > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        i = 1;
                    } else if (j < 1000) {
                        i = 2;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("anim_exception", i);
                    if (j > 30000) {
                        jSONObject.put("anim_blocked", 1);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("anim_time_consume", j);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("msgId", userId);
                    LiveTracingMonitor.LJ("ttlive_high_level_msg_monitor", LiveTracingMonitor.EventModule.INTERACTIVITY, jSONObject, jSONObject2, jSONObject3);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.con2.v2.Tracer", "logAnimTime", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, (String) null);
            }
        }
        this.LIZ.z = System.currentTimeMillis();
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onModuleStop("user_enter");
        }
        ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj63 = this.LIZ;
        viewOnClickListenerC1603730rj63.n--;
        DataCenter dataCenter = viewOnClickListenerC1603730rj63.a;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_enter_anim_showing", Boolean.FALSE);
        }
        ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj64 = this.LIZ;
        if (viewOnClickListenerC1603730rj64.n < 0) {
            viewOnClickListenerC1603730rj64.n = 0;
        }
        viewOnClickListenerC1603730rj64.LJ();
    }

    public C1603750rj8(ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj6) {
        this.LIZ = viewOnClickListenerC1603730rj6;
    }

    public final void LIZJ(boolean z) {
        if (z) {
            ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj6 = this.LIZ;
            viewOnClickListenerC1603730rj6.n--;
        } else {
            ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj62 = this.LIZ;
            if (viewOnClickListenerC1603730rj62.n != 1) {
                return;
            }
            viewOnClickListenerC1603730rj62.n = 0;
        }
    }
}
