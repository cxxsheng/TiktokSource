package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ad.poketto.PokettoConfigProvider;
import com.bytedance.android.ad.poketto.util.LogExtra;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335341GMv {
    public static final InterfaceC2335381GMz LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1GMw] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1GMy] */
    static {
        ServiceManager.getService(PokettoConfigProvider.class);
        final C2335331GMu c2335331GMu = new C2335331GMu();
        if (!(c2335331GMu instanceof C2335371GMy)) {
            c2335331GMu = new C2335361GMx(c2335331GMu) { // from class: X.1GMy
                public final ReentrantReadWriteLock LIZIZ = new ReentrantReadWriteLock();

                @Override // X.C2335361GMx, X.InterfaceC2335381GMz
                public final <V extends InterfaceC2335271GMo> C2335251GMm<V> LIZ(long j, String str) {
                    ReentrantReadWriteLock.ReadLock lock = this.LIZIZ.readLock();
                    lock.lock();
                    try {
                        return super.LIZ(j, str);
                    } finally {
                        lock.unlock();
                    }
                }
            };
        }
        if (!(c2335331GMu instanceof C2335351GMw)) {
            c2335331GMu = new C2335361GMx(c2335331GMu) { // from class: X.1GMw
                @Override // X.C2335361GMx, X.InterfaceC2335381GMz
                public final <V extends InterfaceC2335271GMo> C2335251GMm<V> LIZ(long j, String str) {
                    C2335181GMf c2335181GMf;
                    try {
                        return super.LIZ(j, str);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ad.poketto.ca.SafeCache", "lo", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C2335181GMf.LJ.getClass();
                        if (j <= 0) {
                            c2335181GMf = C2335181GMf.LIZLLL;
                        } else {
                            LogExtra.LIZLLL.getClass();
                            c2335181GMf = new C2335181GMf(j, LogExtra.LIZIZ(str), LogExtra.LIZ(str));
                        }
                        return new C2335251GMm<>(c2335181GMf, null, 1);
                    }
                }
            };
        }
        LIZ = c2335331GMu;
    }

    public static InterfaceC2335271GMo LIZ(long j, String str) throws JSONException {
        C2335251GMm c2335251GMmLIZ = LIZ.LIZ(j, str);
        InterfaceC2335271GMo interfaceC2335271GMo = (InterfaceC2335271GMo) c2335251GMmLIZ.LIZIZ;
        if (interfaceC2335271GMo == null && c2335251GMmLIZ.LIZJ > 0) {
            ((PokettoConfigProvider) ServiceManager.getService(PokettoConfigProvider.class)).provideCommonParams();
            int i = C1GN0.LIZ;
            new JSONObject().putOpt("result", Integer.valueOf(c2335251GMmLIZ.LIZJ));
            throw null;
        }
        return interfaceC2335271GMo;
    }
}
