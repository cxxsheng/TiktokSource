package X;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* renamed from: X.0zXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractRunnableC1904130zXc implements Runnable {
    public CallbackRunnable _d_p;
    public final WeakReference<InterfaceC1148280fsV> a;
    public final WeakReference<InterfaceC1903800zX5> b;
    public final InterfaceC1148280fsV c;
    public final InterfaceC1903800zX5 d;
    public final WeakReference<Context> e;

    public AbstractRunnableC1904130zXc(InterfaceC1148280fsV interfaceC1148280fsV, InterfaceC1903800zX5 interfaceC1903800zX5, Context context) {
        this.a = new WeakReference<>(interfaceC1148280fsV);
        this.b = new WeakReference<>(interfaceC1903800zX5);
        this.e = new WeakReference<>(context);
        if (C2368421Hgj.LIZJ.LJIIL) {
            this.c = interfaceC1148280fsV;
            this.d = interfaceC1903800zX5;
        } else {
            this.c = null;
            this.d = null;
        }
    }
}
