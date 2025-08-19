package X;

import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293540jen implements InterfaceC1555070qSc {
    @Override // X.InterfaceC1555070qSc
    public final void LIZIZ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TerminalMonitor.monitorCommonLog("service_monitor", "hybrid_ttwebview_monitor", data);
    }

    @Override // X.InterfaceC1555070qSc
    public final void LJFF(Exception e, String message, Map<String, String> data) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(data, "data");
        ExceptionMonitor.ensureNotReachHere(e, message, data);
    }

    @Override // X.InterfaceC1555070qSc
    public final void LIZ(String str, Integer num, JSONObject jSONObject, JSONObject jSONObject2, boolean z) throws JSONException {
        int iIntValue;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject2 != null) {
            if (!z) {
                try {
                    jSONObject2.put("tag", "ttlive_sdk");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.mon.MonitorSessionManager$reportor$1", "safpu", "java/lang/Exception", ProfileManager.VERSION);
                }
                try {
                    jSONObject2.put("aid", String.valueOf(AppContextManager.INSTANCE.getAppId()));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cro1.mon.MonitorSessionManager$reportor$1", "safpu", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject(MiPushMessage.KEY_EXTRA)) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("client_category")) != null && Intrinsics.areEqual(jSONObjectOptJSONObject2.optString("type"), "lynx")) {
            try {
                C545901xm.LIZ(jSONObjectOptJSONObject2, jSONObjectOptJSONObject.optJSONObject("client_metric"), jSONObjectOptJSONObject.optJSONObject("client_extra"));
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.cro1.mon.mon25", "pic2eve1andrttea", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        TerminalMonitor.monitorStatusAndDuration(str, iIntValue, jSONObject, jSONObject2);
    }
}
