package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.facebook.net.FrescoTTNetFetcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0zD4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891390zD4 extends C1887250z6O {
    public final /* synthetic */ InterfaceC1891590zDO LIZ;
    public final /* synthetic */ FrescoTTNetFetcher LIZIZ;

    @Override // X.InterfaceC1885640z3n
    public final void onCancellationRequested() {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            C2370611HkG c2370611HkG = ((C2370581HkD) this.LIZ).LJ;
            if (c2370611HkG != null) {
                c2370611HkG.LIZ();
                return;
            }
            return;
        }
        this.LIZIZ.LIZ.execute(new Runnable() { // from class: X.0zD5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2370611HkG c2370611HkG2 = ((C2370581HkD) this.a.LIZ).LJ;
                if (c2370611HkG2 != null) {
                    c2370611HkG2.LIZ();
                }
            }
        });
    }

    public C1891390zD4(FrescoTTNetFetcher frescoTTNetFetcher, InterfaceC1891590zDO interfaceC1891590zDO) {
        this.LIZIZ = frescoTTNetFetcher;
        this.LIZ = interfaceC1891590zDO;
    }
}
