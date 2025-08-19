package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import defpackage.v2;

/* renamed from: X.12ZT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ZT extends RoundedLinearLayout {
    public int b;
    public View c;
    public View d;
    public ViewDragHelper e;
    public float f;
    public float g;

    public View getContentView() {
        return this.c;
    }

    public View getMenuView() {
        return this.d;
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        if (this.e.continueSettling(true)) {
            invalidate();
        }
    }

    public C12ZT(Context context) {
        super(context, null, 0);
        this.b = (int) UIUtils.dip2Px(context, 78);
        setBackgroundColor(0);
        setOrientation(0);
        this.e = ViewDragHelper.create(this, new ViewDragHelper.Callback() { // from class: X.12ZU
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewHorizontalDragRange(View view) {
                return this.LIZ.b;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onEdgeDragStarted(int i, int i2) {
                C12ZT c12zt = this.LIZ;
                ViewDragHelper viewDragHelper = c12zt.e;
                if (viewDragHelper == null) {
                    return;
                }
                viewDragHelper.captureChildView(c12zt.c, i2);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                if (view == this.LIZ.c) {
                    return true;
                }
                return false;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View view, int i, int i2) {
                C12ZT c12zt = this.LIZ;
                if (view != c12zt.c || i > 0) {
                    return 0;
                }
                return Math.max(i, -c12zt.b);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                boolean z;
                if (view != this.LIZ.c) {
                    return;
                }
                if ((f == 0.0f && Math.abs(view.getLeft()) > this.LIZ.b / 2.0f) || f < 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                C12ZT c12zt = this.LIZ;
                View view2 = c12zt.c;
                if (view2 != null) {
                    if (z) {
                        c12zt.e.smoothSlideViewTo(view2, -c12zt.b, 0);
                    } else {
                        c12zt.e.smoothSlideViewTo(view2, 0, 0);
                    }
                    c12zt.invalidate();
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
                View view2;
                C12ZT c12zt = this.LIZ;
                if (c12zt.c != view || (view2 = c12zt.d) == null) {
                    return;
                }
                ViewCompat.offsetLeftAndRight(view2, i3);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.views.RoundedLinearLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.e.processTouchEvent(motionEvent);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.v.LeftSlideView", "com_ss_android_ugc_aweme_openplatform_view_LeftSlideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r1 = r7.getAction()
            if (r1 == 0) goto L49
            r4 = 1
            if (r1 == r4) goto L43
            r0 = 2
            if (r1 == r0) goto L20
            r0 = 3
            if (r1 == r0) goto L43
        Lf:
            androidx.customview.widget.ViewDragHelper r0 = r6.e
            boolean r0 = r0.shouldInterceptTouchEvent(r7)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L75
            boolean r5 = r0.booleanValue()
            goto L56
        L20:
            float r1 = r7.getRawX()
            float r0 = r6.f
            float r1 = r1 - r0
            float r3 = r7.getRawY()
            float r0 = r6.g
            float r3 = r3 - r0
            android.view.ViewParent r2 = r6.getParent()
            float r1 = java.lang.Math.abs(r1)
            float r0 = java.lang.Math.abs(r3)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L3f
            r4 = 0
        L3f:
            r2.requestDisallowInterceptTouchEvent(r4)
            goto Lf
        L43:
            androidx.customview.widget.ViewDragHelper r0 = r6.e
            r0.cancel()
            goto Lf
        L49:
            float r0 = r7.getRawX()
            r6.f = r0
            float r0 = r7.getRawY()
            r6.g = r0
            goto Lf
        L56:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L68
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L68
            if (r0 == 0) goto L74
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L68
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L68
            if (r0 == 0) goto L74
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L68
            return r5
        L68:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.o.v.LeftSlideView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_openplatform_view_LeftSlideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L74:
            return r5
        L75:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12ZT.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }
}
