package X;

import android.view.View;
import androidx.customview.widget.ViewDragHelper;
import androidx.drawerlayout.widget.DrawerLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1EJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2283471EJi extends ViewDragHelper.Callback {
    public final int LIZ;
    public ViewDragHelper LIZIZ;
    public final RunnableC2283481EJj LIZJ = new Runnable() { // from class: X.1EJj
        public CallbackRunnable _d_p;

        /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r9 = this;
                X.1EJi r3 = r9.a
                androidx.customview.widget.ViewDragHelper r0 = r3.LIZIZ
                int r8 = r0.getEdgeSize()
                int r0 = r3.LIZ
                r6 = 1
                r4 = 3
                if (r0 != r4) goto L64
                r2 = 1
            Lf:
                androidx.drawerlayout.widget.DrawerLayout r0 = r3.LIZLLL
                android.view.View r7 = r0.findDrawerWithGravity(r4)
                if (r7 == 0) goto L27
                int r0 = r7.getWidth()
                int r5 = -r0
                int r5 = r5 + r8
            L1d:
                if (r7 == 0) goto L27
                if (r2 == 0) goto L28
                int r0 = r7.getLeft()
                if (r0 < r5) goto L2e
            L27:
                return
            L28:
                int r0 = r7.getLeft()
                if (r0 <= r5) goto L27
            L2e:
                androidx.drawerlayout.widget.DrawerLayout r0 = r3.LIZLLL
                int r0 = r0.getDrawerLockMode(r7)
                if (r0 != 0) goto L27
                android.view.ViewGroup$LayoutParams r2 = r7.getLayoutParams()
                androidx.drawerlayout.widget.DrawerLayout$LayoutParams r2 = (androidx.drawerlayout.widget.DrawerLayout.LayoutParams) r2
                androidx.customview.widget.ViewDragHelper r1 = r3.LIZIZ
                int r0 = r7.getTop()
                r1.smoothSlideViewTo(r7, r5, r0)
                r2.isPeeking = r6
                androidx.drawerlayout.widget.DrawerLayout r0 = r3.LIZLLL
                r0.invalidate()
                int r0 = r3.LIZ
                if (r0 != r4) goto L51
                r4 = 5
            L51:
                androidx.drawerlayout.widget.DrawerLayout r0 = r3.LIZLLL
                android.view.View r1 = r0.findDrawerWithGravity(r4)
                if (r1 == 0) goto L5e
                androidx.drawerlayout.widget.DrawerLayout r0 = r3.LIZLLL
                r0.closeDrawer(r1)
            L5e:
                androidx.drawerlayout.widget.DrawerLayout r0 = r3.LIZLLL
                r0.cancelChildViewTouch()
                return
            L64:
                r2 = 0
                r1 = 5
                if (r2 != 0) goto Lf
                androidx.drawerlayout.widget.DrawerLayout r0 = r3.LIZLLL
                android.view.View r7 = r0.findDrawerWithGravity(r1)
                androidx.drawerlayout.widget.DrawerLayout r0 = r3.LIZLLL
                int r5 = r0.getWidth()
                int r5 = r5 - r8
                goto L1d
            */
            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2283481EJj.run():void");
        }
    };
    public final /* synthetic */ DrawerLayout LIZLLL;

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final boolean onEdgeLock(int i) {
        return false;
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final int getViewHorizontalDragRange(View view) {
        if (this.LIZLLL.isDrawerView(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final void onViewDragStateChanged(int i) {
        this.LIZLLL.updateDrawerState(this.LIZ, i, this.LIZIZ.getCapturedView());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EJj] */
    public C2283471EJi(DrawerLayout drawerLayout, int i) {
        this.LIZLLL = drawerLayout;
        this.LIZ = i;
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final void onEdgeTouched(int i, int i2) {
        TimonTransmit.android_view_View_postDelayed(this.LIZLLL, this.LIZJ, 160L);
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final void onViewCaptured(View view, int i) {
        ((DrawerLayout.LayoutParams) view.getLayoutParams()).isPeeking = false;
        int i2 = 3;
        if (this.LIZ == 3) {
            i2 = 5;
        }
        View viewFindDrawerWithGravity = this.LIZLLL.findDrawerWithGravity(i2);
        if (viewFindDrawerWithGravity != null) {
            this.LIZLLL.closeDrawer(viewFindDrawerWithGravity);
        }
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final boolean tryCaptureView(View view, int i) {
        if (this.LIZLLL.isDrawerView(view) && this.LIZLLL.checkDrawerViewAbsoluteGravity(view, this.LIZ) && this.LIZLLL.getDrawerLockMode(view) == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final void onEdgeDragStarted(int i, int i2) {
        View viewFindDrawerWithGravity;
        if ((i & 1) == 1) {
            viewFindDrawerWithGravity = this.LIZLLL.findDrawerWithGravity(3);
        } else {
            viewFindDrawerWithGravity = this.LIZLLL.findDrawerWithGravity(5);
        }
        if (viewFindDrawerWithGravity != null && this.LIZLLL.getDrawerLockMode(viewFindDrawerWithGravity) == 0) {
            this.LIZIZ.captureChildView(viewFindDrawerWithGravity, i2);
        }
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final int clampViewPositionVertical(View view, int i, int i2) {
        return view.getTop();
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final int clampViewPositionHorizontal(View view, int i, int i2) {
        if (this.LIZLLL.checkDrawerViewAbsoluteGravity(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i, 0));
        }
        int width = this.LIZLLL.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i, width));
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final void onViewReleased(View view, float f, float f2) {
        int width;
        float drawerViewOffset = this.LIZLLL.getDrawerViewOffset(view);
        int width2 = view.getWidth();
        if (this.LIZLLL.checkDrawerViewAbsoluteGravity(view, 3)) {
            width = (f > 0.0f || (f == 0.0f && drawerViewOffset > 0.5f)) ? 0 : -width2;
        } else {
            width = this.LIZLLL.getWidth();
            if (f < 0.0f || (f == 0.0f && drawerViewOffset > 0.5f)) {
                width -= width2;
            }
        }
        this.LIZIZ.settleCapturedViewAt(width, view.getTop());
        this.LIZLLL.invalidate();
    }

    @Override // androidx.customview.widget.ViewDragHelper.Callback
    public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
        float width;
        int i5;
        int width2 = view.getWidth();
        if (this.LIZLLL.checkDrawerViewAbsoluteGravity(view, 3)) {
            width = i + width2;
        } else {
            width = this.LIZLLL.getWidth() - i;
        }
        float f = width / width2;
        this.LIZLLL.setDrawerViewOffset(view, f);
        if (f == 0.0f) {
            i5 = 4;
        } else {
            i5 = 0;
        }
        view.setVisibility(i5);
        this.LIZLLL.invalidate();
    }
}
