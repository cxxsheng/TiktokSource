package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1EJf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2283441EJf implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final /* synthetic */ DmtSlidingPaneLayout b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.getParent() == this.b) {
            this.a.setLayerType(0, null);
            DmtSlidingPaneLayout dmtSlidingPaneLayout = this.b;
            View view = this.a;
            ViewCompat.setLayerPaint(view, dmtSlidingPaneLayout.LJII(view).LIZLLL);
        }
        this.b.s.remove(this);
    }

    public RunnableC2283441EJf(DmtSlidingPaneLayout dmtSlidingPaneLayout, View view) {
        this.b = dmtSlidingPaneLayout;
        this.a = view;
    }
}
