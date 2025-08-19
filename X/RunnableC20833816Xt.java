package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.16Xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20833816Xt implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C20832116Xc a;

    public RunnableC20833816Xt(C20832116Xc c20832116Xc) {
        this.a = c20832116Xc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.c.setMaxWidth(this.a.j.getLeft() - this.a.c.getLeft());
    }
}
