package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.169G, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C169G implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C169A a;

    public C169G(C169A c169a) {
        this.a = c169a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1025120cfr c1025120cfr;
        if (!TextUtils.isEmpty(C207705169k.LJFF(this.a.k))) {
            C169A c169a = this.a;
            if (!c169a.LJJJJJL(c169a.k) && (c1025120cfr = this.a.F) != null) {
                AnchorAnimationType anchorAnimationType = AnchorAnimationType.Double;
                InterfaceC21562519Ka interfaceC21562519KaLJIIIIZZ = C207705169k.LJIIIIZZ(c1025120cfr);
                if (interfaceC21562519KaLJIIIIZZ != null) {
                    interfaceC21562519KaLJIIIIZZ.L(anchorAnimationType);
                }
            }
        }
    }
}
