package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.xelement.ecomfoldview.ECLynxFoldView;
import com.bytedance.ies.xelement.viewpager.CustomAppBarLayoutNG;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288441Eb1 extends AbstractC2235581CVd<CustomAppBarLayoutNG> implements NestedScrollingChild2 {
    public final ECLynxFoldView g;
    public float h;
    public float i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f4833m;
    public final NestedScrollingChildHelper n;

    @Override // X.AbstractC2235581CVd
    public int getLayoutIntRes() {
        return R.layout.__res_0x7f0d4502;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.n.isNestedScrollingEnabled();
    }

    @Override // android.view.View
    public final boolean performClick() {
        return super.performClick();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean hasNestedScrollingParent() {
        if (this.k) {
            return hasNestedScrollingParent(0);
        }
        return super.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        if (this.k) {
            stopNestedScroll(0);
        }
    }

    @Override // X.AbstractC2235581CVd
    public void setScrollEnable(boolean z) {
        setMScrollEnable(z);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        return this.n.hasNestedScrollingParent(i);
    }

    public final void setNestedScrollAsChild(boolean z) {
        this.k = z;
        setNestedScrollingEnabled(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.n.setNestedScrollingEnabled(z);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        this.n.stopNestedScroll(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        if (this.k) {
            return startNestedScroll(i, 0);
        }
        return super.startNestedScroll(i);
    }

    public final void LIZ(View unFoldView) {
        Intrinsics.checkNotNullParameter(unFoldView, "unFoldView");
        CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(new ViewGroup.LayoutParams(-1, -1));
        layoutParams.setBehavior(new AppBarLayout.ScrollingViewBehavior());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(unFoldView, layoutParams);
        addView(unFoldView);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.g.isEnableNewGesture()) {
            Boolean bool = this.f4833m;
            if (bool != null && Intrinsics.areEqual(bool, Boolean.FALSE)) {
                return true;
            }
            if (this.f4833m != null && !this.l) {
                if (motionEvent != null) {
                    motionEvent.setAction(0);
                }
                this.l = true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // X.AbstractC2235581CVd, androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            com.bytedance.android.ec.hybrid.xelement.ecomfoldview.ECLynxFoldView r0 = r6.g
            boolean r0 = r0.isEnableNewGesture()
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L1f
            java.lang.Boolean r0 = r6.f4833m
            if (r0 == 0) goto L17
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L1f
        L17:
            if (r7 == 0) goto L29
            int r0 = r7.getActionMasked()
            if (r0 != 0) goto L29
        L1f:
            boolean r0 = r6.getMScrollEnable()
            if (r0 == 0) goto L34
            boolean r2 = super.onTouchEvent(r7)
        L29:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L78
            boolean r5 = r0.booleanValue()
            goto L59
        L34:
            if (r7 == 0) goto L29
            int r0 = r7.getActionMasked()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L29
            int r0 = r1.intValue()
            if (r0 != 0) goto L4f
            boolean r0 = r6.k
            if (r0 == 0) goto L29
            r0 = 2
            r6.startNestedScroll(r0, r2)
            goto L29
        L4f:
            int r0 = r1.intValue()
            if (r0 != r3) goto L29
            super.performClick()
            goto L29
        L59:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L6b
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L6b
            if (r0 == 0) goto L77
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L6b
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L6b
            if (r0 == 0) goto L77
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L6b
            return r5
        L6b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.hy.xe.ecomfoldview.ECFoldViewLayout"
            java.lang.String r0 = "com_bytedance_android_ec_hybrid_xelement_ecomfoldview_ECFoldViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L77:
            return r5
        L78:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2288441Eb1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            com.bytedance.android.ec.hybrid.xelement.ecomfoldview.ECLynxFoldView r0 = r6.g
            boolean r0 = r0.isEnableNewGesture()
            r5 = 1
            r4 = 0
            if (r0 == 0) goto L1f
            java.lang.Boolean r0 = r6.f4833m
            if (r0 == 0) goto L17
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L1f
        L17:
            if (r7 == 0) goto L4f
            int r0 = r7.getActionMasked()
            if (r0 != 0) goto L4f
        L1f:
            r6.j = r4
            if (r7 == 0) goto L47
            int r0 = r7.getAction()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r1 = 2
            if (r2 == 0) goto L47
            int r0 = r2.intValue()
            if (r0 != 0) goto L5f
            float r0 = r7.getX()
            r6.h = r0
            float r0 = r7.getY()
            r6.i = r0
            boolean r0 = r6.k
            if (r0 == 0) goto L47
            r6.startNestedScroll(r1, r4)
        L47:
            boolean r0 = r6.getMScrollEnable()
            if (r0 != 0) goto L5a
            boolean r4 = r6.j
        L4f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto Lc3
            boolean r5 = r0.booleanValue()
            goto La4
        L5a:
            boolean r4 = super.onInterceptTouchEvent(r7)
            goto L4f
        L5f:
            int r0 = r2.intValue()
            if (r0 != r5) goto L72
            float r0 = r7.getX()
            r6.h = r0
            float r0 = r7.getY()
            r6.i = r0
            goto L47
        L72:
            int r0 = r2.intValue()
            if (r0 != r1) goto L47
            boolean r0 = r6.getMScrollEnable()
            if (r0 != 0) goto L47
            float r3 = r7.getX()
            float r2 = r7.getY()
            float r0 = r6.h
            float r0 = r3 - r0
            float r1 = java.lang.Math.abs(r0)
            float r0 = r6.i
            float r0 = r2 - r0
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto La1
            r6.h = r3
            r6.i = r2
            r6.j = r4
            goto L47
        La1:
            r6.j = r5
            goto L47
        La4:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb6
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb6
            if (r0 == 0) goto Lc2
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb6
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb6
            if (r0 == 0) goto Lc2
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Lb6
            return r5
        Lb6:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.hy.xe.ecomfoldview.ECFoldViewLayout"
            java.lang.String r0 = "com_bytedance_android_ec_hybrid_xelement_ecomfoldview_ECFoldViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lc2:
            return r5
        Lc3:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2288441Eb1.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return this.n.startNestedScroll(i, i2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        if (this.k) {
            return this.n.dispatchNestedPreFling(f, f2);
        }
        return super.dispatchNestedPreFling(f, f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2288441Eb1(Context context, ECLynxFoldView foldView) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(foldView, "foldView");
        this.g = foldView;
        this.l = true;
        this.n = new NestedScrollingChildHelper(this);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        if (this.k) {
            return this.n.dispatchNestedFling(f, f2, z);
        }
        return super.dispatchNestedFling(f, f2, z);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return super.onStartNestedScroll(child, target, i, i2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        if (this.k) {
            return dispatchNestedPreScroll(i, i2, iArr, iArr2, 0);
        }
        return super.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.n.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        if (this.k) {
            return dispatchNestedScroll(i, i2, i3, i4, iArr, 0);
        }
        return super.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.n.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }
}
