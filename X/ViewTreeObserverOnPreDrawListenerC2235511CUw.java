package X;

import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;

/* renamed from: X.1CUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class ViewTreeObserverOnPreDrawListenerC2235511CUw implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ CoordinatorLayout a;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.a.onChildViewsChanged(0);
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    public ViewTreeObserverOnPreDrawListenerC2235511CUw(CoordinatorLayout coordinatorLayout) {
        this.a = coordinatorLayout;
    }
}
