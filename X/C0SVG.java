package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0SVG, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SVG implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0SVF a;

    public C0SVG(C0SVF c0svf) {
        this.a = c0svf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0SVF c0svf = this.a;
        c0svf.b.invoke(Float.valueOf(c0svf.l));
    }
}
