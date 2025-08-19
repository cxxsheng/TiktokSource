package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289290jXw implements InterfaceC1289410jY8 {
    public static final C1289290jXw LIZ = new C1289290jXw();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static boolean LIZJ;

    @Override // X.InterfaceC1289410jY8
    public final boolean LIZLLL() {
        return ApmAgent.getServiceSwitch("net_quality_monitor");
    }

    @Override // X.InterfaceC1289410jY8
    public final boolean isReady() {
        if (LIZJ && ApmAgent.isConfigReady()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1289410jY8
    public final void LIZJ(RunnableC1289420jY9 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C0H2B.LJI().LJ(runnable);
    }

    @Override // X.InterfaceC1289410jY8
    public final void LIZIZ(JSONObject jSONObject) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("net_quality", jSONObject, "com.ss.android.ugc.aweme.legoImp.task.ApiUserInitTask", "com.ss.android.ugc.aweme.legoImp.task.ApiUserInitTask$ApiUserSender", "onSend", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    @Override // X.InterfaceC1289410jY8
    public final void LIZ(boolean z) throws JSONException {
        if (LIZIZ.compareAndSet(false, true)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", z ? 1 : 0);
                ApmAgent.monitorEvent("net_quality_monitor", jSONObject, null, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.api29", "rcastaonc", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }
}
