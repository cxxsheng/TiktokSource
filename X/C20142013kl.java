package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.toutiao.proxyserver.Proxy;
import java.util.Set;

/* renamed from: X.13kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20142013kl implements InterfaceC20142213kn {
    public final /* synthetic */ C20141413kf LIZ;

    public C20142013kl(C20141413kf c20141413kf) {
        this.LIZ = c20141413kf;
    }

    public final void LIZ(final C20144013l5 c20144013l5) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("afterExecute, ProxyTask: ");
        sb.append(c20144013l5);
        C13VE.LIZIZ("TAG_PROXY_ProxyServer", StringBuilderCache.release(sb), null);
        final int iLIZJ = c20144013l5.LIZJ();
        synchronized (this.LIZ.LJII) {
            Set<C20144013l5> set = this.LIZ.LJII.get(iLIZJ);
            if (set != null) {
                set.remove(c20144013l5);
            }
        }
        final InterfaceC20059713Ua interfaceC20059713Ua = Proxy.LJFF;
        if (interfaceC20059713Ua != null) {
            C20146313lS.LJIIIIZZ(new Runnable(iLIZJ, c20144013l5) { // from class: X.13km
                public CallbackRunnable _d_p;
                public final /* synthetic */ C20144013l5 b;

                @Override // java.lang.Runnable
                public final void run() {
                    ((C13UT) this.a).LIZIZ(this.b.c.get(), 0L, this.b.d.get());
                }

                {
                    this.b = c20144013l5;
                }
            });
        }
    }
}
