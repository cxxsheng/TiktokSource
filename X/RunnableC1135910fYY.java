package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.luckybird.pendant.core.view.material.element.FormatTextView;

/* renamed from: X.0fYY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1135910fYY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1134280fVv a;
    public final /* synthetic */ MainPendantView b;

    public RunnableC1135910fYY(C1134280fVv c1134280fVv, MainPendantView mainPendantView) {
        this.a = c1134280fVv;
        this.b = mainPendantView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1134380fW5 c1134380fW5LJFF = null;
        this.a.LJ(null);
        MainPendantView mainPendantView = this.b;
        mainPendantView.u = null;
        FormatTextView formatTextView = mainPendantView.Q;
        C1134320fVz c1134320fVzLIZLLL = this.a.LIZLLL();
        C1134320fVz c1134320fVzLIZLLL2 = this.a.LIZLLL();
        if (c1134320fVzLIZLLL2 != null) {
            c1134380fW5LJFF = c1134320fVzLIZLLL2.LJFF();
        }
        mainPendantView.e2(formatTextView, c1134320fVzLIZLLL, c1134380fW5LJFF);
    }
}
