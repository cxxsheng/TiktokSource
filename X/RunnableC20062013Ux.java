package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.toutiao.proxyserver.Preloader;

/* renamed from: X.13Ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20062013Ux implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a = false;
    public final /* synthetic */ String b;
    public final /* synthetic */ Preloader c;

    @Override // java.lang.Runnable
    public final void run() {
        Preloader preloader = this.c;
        boolean z = this.a;
        preloader.LIZ(z ? 1 : 0, C20063913Vq.LIZ(this.b));
    }

    public RunnableC20062013Ux(Preloader preloader, String str) {
        this.c = preloader;
        this.b = str;
    }
}
