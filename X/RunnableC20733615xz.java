package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.15xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20733615xz implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C20733415xx a;

    public RunnableC20733615xz(C20733415xx c20733415xx) {
        this.a = c20733415xx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC20734715yA abstractC20734715yAPoll;
        C20733415xx c20733415xx = this.a;
        if (!c20733415xx.LJIIIIZZ || c20733415xx.LJIIIZ || c20733415xx.LJFF <= c20733415xx.LIZIZ.size()) {
            return;
        }
        C20733415xx c20733415xx2 = this.a;
        synchronized (c20733415xx2) {
            abstractC20734715yAPoll = c20733415xx2.LIZ.poll();
            if (abstractC20734715yAPoll != null) {
                c20733415xx2.LIZIZ.add(abstractC20734715yAPoll);
            }
        }
        if (abstractC20734715yAPoll != null) {
            if (!abstractC20734715yAPoll.LIZLLL) {
                abstractC20734715yAPoll.LIZLLL = true;
                abstractC20734715yAPoll.LIZ = System.currentTimeMillis();
                abstractC20734715yAPoll.LJIIIIZZ.LIZIZ();
            }
            C20733415xx c20733415xx3 = this.a;
            c20733415xx3.LJIILIIL.post(new RunnableC20733615xz(c20733415xx3));
        }
    }
}
