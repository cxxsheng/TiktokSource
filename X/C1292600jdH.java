package X;

import O.O;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.http.RequestContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jdH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292600jdH implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        BaseRequestContext baseRequestContext;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        try {
            Object extraInfo = request.getExtraInfo();
            if (extraInfo == null) {
                extraInfo = new RequestContext();
                request.setExtraInfo(extraInfo);
            }
            if ((extraInfo instanceof BaseRequestContext) && (baseRequestContext = (BaseRequestContext) extraInfo) != null) {
                AccessibilityCommonToolExtKt.LJ("set timeout again from 15s to 60s");
                baseRequestContext.protect_timeout = 60000L;
                baseRequestContext.socket_connect_timeout = 60000L;
                baseRequestContext.socket_read_timeout = 60000L;
                baseRequestContext.socket_write_timeout = 60000L;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.con1.rem.rep3.htt5", "int", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
