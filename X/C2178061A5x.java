package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;

/* renamed from: X.1A5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178061A5x implements RetrofitMetrics.IRequestLogReporterBridge {
    public static final C2178061A5x LIZ = new C2178061A5x();
    public static boolean LIZIZ = false;

    @Override // com.bytedance.retrofit2.RetrofitMetrics.IRequestLogReporterBridge
    public final boolean isAllErrorReport() {
        return NetworkParams.isAllErrorReport();
    }

    @Override // com.bytedance.retrofit2.RetrofitMetrics.IRequestLogReporterBridge
    public final void monitorApiOk(String str, Object obj) {
        try {
            BaseHttpRequestInfo baseHttpRequestInfo = (BaseHttpRequestInfo) obj;
            if (baseHttpRequestInfo.reported) {
                return;
            }
            baseHttpRequestInfo.reported = true;
            if (LIZIZ) {
                NetworkParams.monitorApiOkV2(str, baseHttpRequestInfo);
            } else {
                NetworkParams.monitorApiOk(str, baseHttpRequestInfo);
            }
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.TTNetRequestLogReporterBridge", "moapiok", "java/lang/ClassCastException", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.retrofit2.RetrofitMetrics.IRequestLogReporterBridge
    public final void monitorApiError(String str, Object obj, Throwable th) {
        try {
            BaseHttpRequestInfo baseHttpRequestInfo = (BaseHttpRequestInfo) obj;
            if (baseHttpRequestInfo.reported) {
                return;
            }
            baseHttpRequestInfo.reported = true;
            if (LIZIZ) {
                NetworkParams.monitorApiErrorV2(str, baseHttpRequestInfo, th);
            } else {
                NetworkParams.monitorApiError(str, baseHttpRequestInfo, th);
            }
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.TTNetRequestLogReporterBridge", "moapier", "java/lang/ClassCastException", ProfileManager.VERSION);
        }
    }
}
