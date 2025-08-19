package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.facebook.imagepipeline.backends.okhttp3.OkHttpNetworkFetcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import okhttp3.Call;

/* renamed from: X.0zCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1891290zCu extends C1887250z6O {
    public final /* synthetic */ Call LIZ;
    public final /* synthetic */ OkHttpNetworkFetcher LIZIZ;

    @Override // X.InterfaceC1885640z3n
    public void onCancellationRequested() {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            this.LIZ.cancel();
        } else {
            this.LIZIZ.mCancellationExecutor.execute(new Runnable() { // from class: X.0zCv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    this.a.LIZ.cancel();
                }
            });
        }
    }

    public C1891290zCu(OkHttpNetworkFetcher okHttpNetworkFetcher, Call call) {
        this.LIZIZ = okHttpNetworkFetcher;
        this.LIZ = call;
    }
}
