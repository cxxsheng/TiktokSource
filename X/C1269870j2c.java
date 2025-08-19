package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: X.0j2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269870j2c implements Interceptor {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static final Object LIZJ = new Object();

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = chain.request();
        if (!LIZ && request != null && request.url() != null && C1290670jaA.LIZIZ(request.url().toString())) {
            Object obj = LIZJ;
            synchronized (obj) {
                if (!LIZ) {
                    try {
                        obj.wait(1000L);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.ok.pre52.ens", "wafin1", "java/lang/InterruptedException", ProfileManager.VERSION);
                    } catch (Throwable th) {
                        LIZ = true;
                        throw th;
                    }
                    LIZ = true;
                }
            }
        }
        if (C1269880j2d.LIZJ(request)) {
            C997103oM.LIZ.LJ(System.currentTimeMillis() - jCurrentTimeMillis, "ensure_connection_interceptor_duration");
        }
        Request request2 = chain.request();
        if (!LIZIZ && request2 != null && request2.url() != null && C1290670jaA.LIZIZ(request2.url().toString())) {
            return C1270290j3I.LIZ(chain, "preload timeout");
        }
        return chain.proceed(chain.request());
    }
}
