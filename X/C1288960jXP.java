package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.bytedance.ttnet.http.RequestContext;
import org.json.JSONObject;

/* renamed from: X.0jXP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288960jXP implements NetworkParams.MonitorProcessHook<HttpRequestInfo>, InterfaceC1288970jXQ<HttpRequestInfo> {
    public final C1A61 LIZ;

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.MonitorProcessHook
    public final /* synthetic */ boolean handleApiSample(String str, String str2) {
        return NetworkParams.MonitorProcessHook.CC.$default$handleApiSample(this, str, str2);
    }

    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_api_all_refactor", 31744, false);
    }

    public C1288960jXP() {
        TTNetInit.setMonitorProcessHookV2(this);
        HttpRequestInfo.injectCreate();
        this.LIZ = new C1A61();
        if (SettingsManager.getInstance().getBooleanValue("network_report_all_error", false)) {
            NetworkParams.setAllErrorReportHook(new InterfaceC1288990jXS() { // from class: X.0jXR
            });
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.MonitorProcessHook
    public final void monitorApiOk(long j, long j2, String str, String str2, BaseHttpRequestInfo baseHttpRequestInfo) {
        T t2;
        HttpRequestInfo httpRequestInfo = (HttpRequestInfo) baseHttpRequestInfo;
        if (LIZ()) {
            if (httpRequestInfo != null && (t2 = httpRequestInfo.reqContext) != 0 && (t2 instanceof RequestContext)) {
                if (t2 != C818220VwX.LIZ) {
                    JSONObject jSONObject = ((RequestContext) t2).headers;
                    if (jSONObject != null && jSONObject.has("add_monitor_refactor_flag")) {
                        return;
                    }
                } else {
                    return;
                }
            }
            C1A62.LIZIZ(j, j2, str, str2, httpRequestInfo);
            return;
        }
        this.LIZ.monitorApiOk(j, j2, str, str2, httpRequestInfo);
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.MonitorProcessHook
    public final void monitorApiError(long j, long j2, String str, String str2, BaseHttpRequestInfo baseHttpRequestInfo, Throwable th) {
        String str3;
        HttpRequestInfo httpRequestInfo = (HttpRequestInfo) baseHttpRequestInfo;
        if (LIZ()) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (httpRequestInfo != null) {
                    str3 = httpRequestInfo.remoteIp;
                } else {
                    str3 = "";
                }
                C1A62.LIZ(httpRequestInfo, jSONObject);
                C1A62.LJII(th, jSONObject);
                C1A62.LJ(httpRequestInfo, jSONObject);
                C1A62.LIZJ(j, j2, str, str2, str3, httpRequestInfo, th, jSONObject);
                return;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.n.mon.mon25", "moapier", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        this.LIZ.monitorApiError(j, j2, str, str2, httpRequestInfo, th);
    }
}
