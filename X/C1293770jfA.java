package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0jfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293770jfA implements Interceptor {
    public final boolean a;

    public C1293770jfA(boolean z) {
        this.a = z;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Request request;
        Request requestLIZ;
        if (this.a && !C1916610zrk.LIZIZ) {
            if (chain != null) {
                request = chain.request();
            } else {
                request = null;
            }
            if (request == null) {
                requestLIZ = null;
            } else {
                MutableRequest mutableRequest = new MutableRequest(request);
                try {
                    mutableRequest.LIZJ.LJFF("X-Dito-Use-Data-Compress", ProfileManager.VERSION);
                    mutableRequest.LIZJ.LJFF("X-Dito-Target-Compress-Version", "0.0.1");
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.req1.dit44", "hre", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                requestLIZ = mutableRequest.LIZ();
            }
            if (chain == null) {
                return null;
            }
            return chain.proceed(requestLIZ);
        }
        AbstractC1913470zmg abstractC1913470zmg = C1916610zrk.LIZ;
        if (chain == null) {
            return null;
        }
        return chain.proceed(chain.request());
    }
}
