package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0BBT, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BBT implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0BBL a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;

    public C0BBT(C0BBL c0bbl, String str, boolean z) {
        this.a = c0bbl;
        this.b = str;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.vV(this.b, this.c);
    }
}
