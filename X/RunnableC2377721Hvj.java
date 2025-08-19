package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.SoftReference;

/* renamed from: X.1Hvj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class RunnableC2377721Hvj implements InterfaceC2377831Hvu, Runnable {
    public static SoftReference<Handler> e;
    public final boolean a = C667602cJ.LIZ;
    public final C2377781Hvp b;
    public boolean c;
    public boolean d;

    public static Handler LIZIZ() {
        Handler handler;
        SoftReference<Handler> softReference = e;
        if (softReference != null && (handler = softReference.get()) != null) {
            return handler;
        }
        Handler handler2 = new Handler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        e = new SoftReference<>(handler2);
        return handler2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d = false;
        if (!this.c) {
            return;
        }
        this.c = false;
        C2377731Hvk.LIZ().LIZIZ(this.b);
    }

    @Override // X.InterfaceC2377831Hvu
    public final boolean end() {
        if (this.a) {
            LIZ("end");
        }
        if (this.d) {
            this.d = false;
            LIZIZ().removeCallbacks(this);
        }
        if (!this.c) {
            return false;
        }
        this.c = false;
        return C2377731Hvk.LIZ().LIZIZ(this.b);
    }

    @Override // X.InterfaceC2377831Hvu
    public final boolean begin() {
        InterfaceC2377831Hvu interfaceC2377831Hvu;
        if (this.a) {
            LIZ("begin");
        }
        if (this.d) {
            this.d = false;
            LIZIZ().removeCallbacks(this);
        }
        if (this.c) {
            return false;
        }
        C2377731Hvk c2377731HvkLIZ = C2377731Hvk.LIZ();
        C2377781Hvp c2377781Hvp = this.b;
        if (c2377731HvkLIZ.LIZ == 2) {
            if (c2377731HvkLIZ.LIZJ) {
                C2377781Hvp c2377781Hvp2 = c2377731HvkLIZ.LIZLLL;
                if (c2377781Hvp != c2377781Hvp2 && c2377781Hvp.LIZIZ && (c2377781Hvp2 == null || (interfaceC2377831Hvu = c2377781Hvp2.LJIIJ) == null || interfaceC2377831Hvu.end())) {
                    c2377731HvkLIZ.LIZLLL = c2377781Hvp;
                    c2377731HvkLIZ.LIZJ = true;
                    c2377731HvkLIZ.LIZIZ.LIZ(c2377781Hvp);
                }
            } else {
                c2377731HvkLIZ.LIZLLL = c2377781Hvp;
                c2377731HvkLIZ.LIZJ = true;
                c2377731HvkLIZ.LIZIZ.LIZ(c2377781Hvp);
            }
            this.c = true;
            long j = this.b.LJI;
            if (j > 0) {
                this.d = LIZIZ().postDelayed(this, j);
            }
            return true;
        }
        return false;
    }

    public RunnableC2377721Hvj(C2377781Hvp c2377781Hvp) {
        this.b = c2377781Hvp;
        c2377781Hvp.LJIIJ = this;
    }

    public final void LIZ(String str) {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Client->");
        sb.append(str);
        sb.append(" must call in MainThread, ");
        sb.append(this.b);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }
}
