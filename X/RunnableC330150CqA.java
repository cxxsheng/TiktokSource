package X;

import android.view.View;
import com.bytedance.android.shopping.legacy.DragRelativeLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0CqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC330150CqA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;
    public final /* synthetic */ DragRelativeLayout b;

    public RunnableC330150CqA(View view, DragRelativeLayout dragRelativeLayout) {
        this.a = view;
        this.b = dragRelativeLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.requestLayout();
        this.b.setEnableKeepLayout(true);
    }
}
