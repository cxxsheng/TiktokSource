package X;

import android.R;
import android.app.Activity;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.ss.android.ugc.aweme.widget.SwipeBackLayout;

/* renamed from: X.1Eor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2297021Eor extends ViewDragHelper.Callback {
    public final InterfaceC1303160juJ LIZ;
    public final /* synthetic */ SwipeBackLayout LIZIZ;

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final int getViewHorizontalDragRange(View view) {
        return this.LIZIZ.g;
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final int getViewVerticalDragRange(View view) {
        return this.LIZIZ.f;
    }

    public C2297021Eor(SwipeBackLayout swipeBackLayout) {
        this.LIZIZ = swipeBackLayout;
        this.LIZ = new InterfaceC1303160juJ() { // from class: X.1Eou
            @Override // X.InterfaceC1303160juJ
            public final void LIZ() {
                Activity activity = (Activity) this.LIZ.LIZIZ.getContext();
                activity.finish();
                activity.overridePendingTransition(0, R.anim.fade_out);
            }
        };
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final void onViewDragStateChanged(int i) {
        SwipeBackLayout swipeBackLayout = this.LIZIZ;
        int i2 = swipeBackLayout.h;
        if (i == i2) {
            return;
        }
        if ((i2 == 1 || i2 == 2) && i == 0 && swipeBackLayout.i == swipeBackLayout.getDragRange()) {
            this.LIZ.LIZ();
        }
        this.LIZIZ.h = i;
    }

    public C2297021Eor(SwipeBackLayout swipeBackLayout, InterfaceC1303160juJ interfaceC1303160juJ) {
        this.LIZIZ = swipeBackLayout;
        this.LIZ = new InterfaceC1303160juJ() { // from class: X.1Eou
            @Override // X.InterfaceC1303160juJ
            public final void LIZ() {
                Activity activity = (Activity) this.LIZ.LIZIZ.getContext();
                activity.finish();
                activity.overridePendingTransition(0, R.anim.fade_out);
            }
        };
        this.LIZ = interfaceC1303160juJ;
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final boolean tryCaptureView(View view, int i) {
        SwipeBackLayout swipeBackLayout = this.LIZIZ;
        if (view == swipeBackLayout.d && swipeBackLayout.j) {
            return true;
        }
        return false;
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final int clampViewPositionHorizontal(View view, int i, int i2) {
        View view2;
        SwipeBackLayout swipeBackLayout = this.LIZIZ;
        if (swipeBackLayout.a == SwipeBackLayout.DragDirectMode.HORIZONTAL) {
            View view3 = swipeBackLayout.e;
            if ((view3 == null || !ViewCompat.canScrollHorizontally(view3, -1)) && i > 0) {
                this.LIZIZ.b = SwipeBackLayout.DragEdge.LEFT;
            } else {
                View view4 = this.LIZIZ.e;
                if ((view4 == null || !ViewCompat.canScrollHorizontally(view4, 1)) && i < 0) {
                    this.LIZIZ.b = SwipeBackLayout.DragEdge.RIGHT;
                }
            }
        }
        SwipeBackLayout swipeBackLayout2 = this.LIZIZ;
        if (swipeBackLayout2.b == SwipeBackLayout.DragEdge.LEFT && (((view2 = swipeBackLayout2.e) == null || !ViewCompat.canScrollHorizontally(view2, -1)) && i > 0)) {
            return Math.min(Math.max(i, this.LIZIZ.getPaddingLeft()), this.LIZIZ.g);
        }
        SwipeBackLayout swipeBackLayout3 = this.LIZIZ;
        if (swipeBackLayout3.b != SwipeBackLayout.DragEdge.RIGHT) {
            return 0;
        }
        View view5 = swipeBackLayout3.e;
        if ((view5 != null && ViewCompat.canScrollHorizontally(view5, 1)) || i >= 0) {
            return 0;
        }
        SwipeBackLayout swipeBackLayout4 = this.LIZIZ;
        return Math.min(Math.max(i, -swipeBackLayout4.g), swipeBackLayout4.getPaddingLeft());
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final int clampViewPositionVertical(View view, int i, int i2) {
        View view2;
        SwipeBackLayout swipeBackLayout = this.LIZIZ;
        if (swipeBackLayout.a == SwipeBackLayout.DragDirectMode.VERTICAL) {
            View view3 = swipeBackLayout.e;
            if ((view3 == null || !ViewCompat.canScrollVertically(view3, -1)) && i > 0) {
                this.LIZIZ.b = SwipeBackLayout.DragEdge.TOP;
            } else if (!this.LIZIZ.LIZ() && i < 0) {
                this.LIZIZ.b = SwipeBackLayout.DragEdge.BOTTOM;
            }
        }
        SwipeBackLayout swipeBackLayout2 = this.LIZIZ;
        if (swipeBackLayout2.b == SwipeBackLayout.DragEdge.TOP && (((view2 = swipeBackLayout2.e) == null || !ViewCompat.canScrollVertically(view2, -1)) && i > 0)) {
            return Math.min(Math.max(i, this.LIZIZ.getPaddingTop()), this.LIZIZ.f);
        }
        SwipeBackLayout swipeBackLayout3 = this.LIZIZ;
        if (swipeBackLayout3.b != SwipeBackLayout.DragEdge.BOTTOM || swipeBackLayout3.LIZ() || i >= 0) {
            return 0;
        }
        SwipeBackLayout swipeBackLayout4 = this.LIZIZ;
        return Math.min(Math.max(i, -swipeBackLayout4.f), swipeBackLayout4.getPaddingTop());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0124  */
    @Override // androidx.customview.widget.ViewDragHelper.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewReleased(android.view.View r13, float r14, float r15) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2297021Eor.onViewReleased(android.view.View, float, float):void");
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
        int i5 = C2297031Eos.LIZ[this.LIZIZ.b.ordinal()];
        if (i5 != 1 && i5 != 2) {
            if (i5 == 3 || i5 == 4) {
                this.LIZIZ.i = Math.abs(i);
            }
        } else {
            this.LIZIZ.i = Math.abs(i2);
        }
        SwipeBackLayout swipeBackLayout = this.LIZIZ;
        float f = swipeBackLayout.i / swipeBackLayout.f13714m;
        if (f >= 1.0f) {
            f = 1.0f;
        }
        swipeBackLayout.getDragRange();
        InterfaceC1297440jl5 interfaceC1297440jl5 = this.LIZIZ.s;
        if (interfaceC1297440jl5 != null) {
            interfaceC1297440jl5.LIZ(f);
        }
    }
}
