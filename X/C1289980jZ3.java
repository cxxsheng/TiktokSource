package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import org.json.JSONObject;

/* renamed from: X.0jZ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289980jZ3 implements InterfaceC936960aNf {
    public C1289980jZ3() {
        C1290030jZ8.LIZ.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // X.InterfaceC936960aNf
    public final boolean LJJJIL(String str) {
        return !ApmAgent.getServiceSwitch(str);
    }

    @Override // X.InterfaceC936960aNf
    public final void LLLJ(String str) {
        C1290030jZ8.LIZ.LJFF(str);
    }

    @Override // X.InterfaceC936960aNf
    public final void ensureNotReachHere(Throwable th, String str) {
        ExceptionMonitor.ensureNotReachHere(th, str);
    }

    @Override // X.InterfaceC936960aNf
    public final void monitorCommonLog(String str, JSONObject jSONObject) {
        TerminalMonitor.monitorCommonLog(str, jSONObject);
        if (jSONObject != null) {
            try {
                if ("live_client_monitor_log".equals(str) && "playing".equals(jSONObject.optString("event_key"))) {
                    ApmAgent.trafficStats(jSONObject.optLong("download_size_delta", -1L), jSONObject.optString("live_stream_session_id", ""), "live", "", null, jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv263", "mocoml", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC936960aNf
    public final void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        TerminalMonitor.monitorDuration(str, jSONObject, jSONObject2);
    }

    @Override // X.InterfaceC936960aNf
    public final void monitorStatusRate(String str, int i, JSONObject jSONObject) {
        TerminalMonitor.monitorStatusRate(str, i, jSONObject);
    }

    @Override // X.InterfaceC936960aNf
    public final void LLILLJJLI(long j, long j2, String str) {
        String string = null;
        try {
            string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALogConfig").getMethod("getLogDirPath", new Class[0]), GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog").getDeclaredField("sConfig").get(null), new Object[0]).toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv3.liv263", "galodir", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        ApmAgent.activeUploadAlog(string, j, j2, str, null);
    }

    @Override // X.InterfaceC936960aNf
    public final void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        ApmAgent.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }
}
