package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;

/* renamed from: X.0gZf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175040gZf implements InterfaceC1174800gZH {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public ViewGroup LJ;
    public boolean LJFF;
    public int LJI;

    public final int LIZ() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = this.LIZ;
        if ((viewGroup2 != null && viewGroup2.getVisibility() == 8) || (viewGroup = this.LIZ) == null) {
            return 0;
        }
        return viewGroup.getMeasuredHeight();
    }

    public final int LIZIZ() {
        boolean localVisibleRect;
        Rect rect = new Rect();
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            localVisibleRect = viewGroup.getLocalVisibleRect(rect);
        } else {
            localVisibleRect = true;
        }
        if (rect.top == 0) {
            return 0;
        }
        if (localVisibleRect) {
            return 1;
        }
        return 2;
    }

    public final boolean LIZJ() {
        View view;
        ViewGroup viewGroup = this.LIZ;
        if ((viewGroup != null && viewGroup.getVisibility() == 8) || (view = this.LIZLLL) == null || view.getVisibility() == 8 || !this.LJFF) {
            return false;
        }
        if (LIZIZ() != 2) {
            return true;
        }
        if (this.LJI != LIZ()) {
            LJ(LIZ());
        }
        return false;
    }

    public final void LIZLLL() {
        int iLIZIZ = LIZIZ();
        if (iLIZIZ != 0) {
            if (iLIZIZ != 2) {
                int i = this.LJI;
                if (i > 0) {
                    View view = this.LIZIZ;
                    if (view != null) {
                        view.scrollBy(0, -i);
                    }
                    LJ(0);
                    return;
                }
                return;
            }
            View view2 = this.LIZIZ;
            if (view2 != null) {
                view2.scrollBy(0, -LIZ());
            }
            LJ(0);
            return;
        }
        LJ(0);
    }

    public final void LJ(int i) {
        Integer numValueOf;
        View view;
        this.LJI = i;
        View view2 = this.LIZIZ;
        ViewGroup.LayoutParams layoutParams = null;
        if (view2 != null) {
            numValueOf = Integer.valueOf(view2.getMeasuredHeight());
        } else {
            numValueOf = null;
        }
        if (this.LJ != null && numValueOf != null) {
            int iIntValue = (numValueOf.intValue() + i) - LIZ();
            View view3 = this.LIZJ;
            int measuredHeight = 0;
            if ((view3 == null || view3.getVisibility() != 8) && (view = this.LIZJ) != null) {
                measuredHeight = view.getMeasuredHeight();
            }
            int i2 = iIntValue - measuredHeight;
            ViewGroup viewGroup = this.LJ;
            if (viewGroup != null) {
                layoutParams = viewGroup.getLayoutParams();
            }
            if (i2 > 0) {
                if (layoutParams != null) {
                    layoutParams.height = i2;
                }
                ViewGroup viewGroup2 = this.LJ;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
                }
            }
        }
    }

    public C1175040gZf(View view, View view2, View view3, ViewGroup viewGroup) {
        ViewTreeObserver viewTreeObserver;
        this.LIZ = viewGroup;
        this.LIZIZ = view;
        this.LIZJ = view2;
        this.LIZLLL = view3;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener(this) { // from class: X.0gZs
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                }
            });
        }
        this.LJFF = true;
    }
}
