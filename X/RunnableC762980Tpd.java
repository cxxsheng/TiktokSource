package X;

import android.graphics.RectF;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Tpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC762980Tpd implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;
    public final /* synthetic */ C763040Tpj b;
    public final /* synthetic */ C0SXG c;

    public RunnableC762980Tpd(View view, C763040Tpj c763040Tpj, C0SXG c0sxg) {
        this.a = view;
        this.b = c763040Tpj;
        this.c = c0sxg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.LJ.set(new RectF(0.0f, 0.0f, this.a.getWidth(), this.a.getHeight()));
        C763040Tpj c763040Tpj = this.b;
        C0SXG c0sxg = this.c;
        c763040Tpj.LIZJ = c0sxg;
        c0sxg.setEnableFakeFeedView(true);
    }
}
