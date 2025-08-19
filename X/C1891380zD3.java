package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.retrofit2.Call;
import com.facebook.net.FrescoTTNetFetcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0zD3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891380zD3 extends C1887250z6O {
    public final /* synthetic */ Call LIZ;
    public final /* synthetic */ FrescoTTNetFetcher LIZIZ;

    @Override // X.InterfaceC1885640z3n
    public final void onCancellationRequested() {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            this.LIZ.cancel();
        } else {
            this.LIZIZ.LIZ.execute(new Runnable() { // from class: X.0zD7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ.cancel();
                }
            });
        }
    }

    public C1891380zD3(FrescoTTNetFetcher frescoTTNetFetcher, Call call) {
        this.LIZIZ = frescoTTNetFetcher;
        this.LIZ = call;
    }
}
