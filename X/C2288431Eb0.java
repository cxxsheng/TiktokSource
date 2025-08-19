package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import com.bytedance.ies.xelement.viewpager.CustomAppBarLayoutNG;
import com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288431Eb0 extends AbstractC2235581CVd<CustomAppBarLayoutNG> implements NestedScrollingChild2 {
    public final LynxFoldViewNG g;
    public float h;
    public float i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f4832m;
    public Boolean n;
    public final NestedScrollingChildHelper o;

    @Override // X.AbstractC2235581CVd
    public int getLayoutIntRes() {
        return R.layout.__res_0x7f0d4502;
    }

    public final LynxFoldViewNG getMFoldview() {
        return this.g;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.o.isNestedScrollingEnabled();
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
        return this.o.hasNestedScrollingParent(i);
    }

    public final void setNestedScrollAsChild(boolean z) {
        this.k = z;
        setNestedScrollingEnabled(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.o.setNestedScrollingEnabled(z);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        this.o.stopNestedScroll(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        if (this.k) {
            return startNestedScroll(i, 0);
        }
        return super.startNestedScroll(i);
    }

    public final boolean LIZ(MotionEvent motionEvent) {
        Boolean bool;
        if (this.g.isEnableNewGesture() && (bool = this.f4832m) != null) {
            Intrinsics.checkNotNull(bool);
            if (!bool.booleanValue() && (motionEvent == null || motionEvent.getActionMasked() != 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.g.isEnableNewGesture()) {
            Boolean bool = this.f4832m;
            if (bool != null && Intrinsics.areEqual(bool, Boolean.FALSE)) {
                return true;
            }
            if (this.f4832m != null && !this.l) {
                if (motionEvent != null) {
                    motionEvent.setAction(0);
                }
                this.l = true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG r0 = r6.g
            boolean r0 = r0.isEnableNewGesture()
            r5 = 1
            r4 = 0
            if (r0 == 0) goto L1e
            com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG r0 = r6.g
            boolean r0 = r0.getIncludeNativeGesture()
            if (r0 != 0) goto L1e
        L12:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto Le0
            boolean r5 = r0.booleanValue()
            goto Lc1
        L1e:
            boolean r0 = r6.LIZ(r7)
            if (r0 != 0) goto L12
            com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG r0 = r6.g
            boolean r0 = r0.isEnableNewGesture()
            if (r0 == 0) goto L45
            java.lang.Boolean r0 = r6.n
            if (r0 == 0) goto L45
            java.lang.Boolean r0 = r6.n
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L45
            java.lang.Boolean r0 = r6.n
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r4 = r0.booleanValue()
            goto L12
        L45:
            r6.j = r4
            if (r7 == 0) goto L6d
            int r0 = r7.getAction()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r1 = 2
            if (r2 == 0) goto L6d
            int r0 = r2.intValue()
            if (r0 != 0) goto L76
            float r0 = r7.getX()
            r6.h = r0
            float r0 = r7.getY()
            r6.i = r0
            boolean r0 = r6.k
            if (r0 == 0) goto L6d
            r6.startNestedScroll(r1, r4)
        L6d:
            boolean r0 = r6.getMScrollEnable()
            if (r0 != 0) goto Lbb
            boolean r4 = r6.j
            goto L12
        L76:
            int r0 = r2.intValue()
            if (r0 != r5) goto L89
            float r0 = r7.getX()
            r6.h = r0
            float r0 = r7.getY()
            r6.i = r0
            goto L6d
        L89:
            int r0 = r2.intValue()
            if (r0 != r1) goto L6d
            boolean r0 = r6.getMScrollEnable()
            if (r0 != 0) goto L6d
            float r3 = r7.getX()
            float r2 = r7.getY()
            float r0 = r6.h
            float r0 = r3 - r0
            float r1 = java.lang.Math.abs(r0)
            float r0 = r6.i
            float r0 = r2 - r0
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto Lb8
            r6.h = r3
            r6.i = r2
            r6.j = r4
            goto L6d
        Lb8:
            r6.j = r5
            goto L6d
        Lbb:
            boolean r4 = super.onInterceptTouchEvent(r7)
            goto L12
        Lc1:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld3
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld3
            if (r0 == 0) goto Ldf
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld3
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld3
            if (r0 == 0) goto Ldf
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Ld3
            return r5
        Ld3:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.xe.vie4.foldview.FoldViewLayoutNG"
            java.lang.String r0 = "com_bytedance_ies_xelement_viewpager_foldview_FoldViewLayoutNG_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ldf:
            return r5
        Le0:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2288431Eb0.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    @Override // X.AbstractC2235581CVd, androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.LIZ(r7)
            r2 = 0
            if (r0 != 0) goto L32
            com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG r0 = r6.g
            boolean r0 = r0.isEnableNewGesture()
            r4 = 1
            if (r0 == 0) goto L99
            java.lang.Boolean r0 = r6.n
            if (r0 == 0) goto L99
            r0 = 1
        L15:
            r3 = 2
            r5 = 0
            if (r0 == 0) goto L28
            if (r7 == 0) goto L28
            int r0 = r7.getActionMasked()
            if (r0 != 0) goto L61
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r4)
        L28:
            boolean r0 = r6.getMScrollEnable()
            if (r0 == 0) goto L3d
            boolean r2 = super.onTouchEvent(r7)
        L32:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto Lbb
            boolean r5 = r0.booleanValue()
            goto L9c
        L3d:
            if (r7 == 0) goto L32
            int r0 = r7.getActionMasked()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L32
            int r0 = r1.intValue()
            if (r0 != 0) goto L57
            boolean r0 = r6.k
            if (r0 == 0) goto L32
            r6.startNestedScroll(r3, r2)
            goto L32
        L57:
            int r0 = r1.intValue()
            if (r0 != r4) goto L32
            super.performClick()
            goto L32
        L61:
            int r0 = r7.getActionMasked()
            if (r0 != r3) goto L89
            android.view.ViewParent r1 = r6.getParent()
            boolean r0 = r6.j
            r1.requestDisallowInterceptTouchEvent(r0)
            java.lang.Boolean r0 = r6.n
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r2 = r0.booleanValue()
            java.lang.Boolean r0 = r6.n
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L32
            boolean r2 = super.onTouchEvent(r7)
            goto L32
        L89:
            int r0 = r7.getActionMasked()
            if (r0 == r4) goto L96
            int r1 = r7.getActionMasked()
            r0 = 3
            if (r1 != r0) goto L28
        L96:
            r6.n = r5
            goto L28
        L99:
            r0 = 0
            goto L15
        L9c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lae
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lae
            if (r0 == 0) goto Lba
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lae
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lae
            if (r0 == 0) goto Lba
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Lae
            return r5
        Lae:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.xe.vie4.foldview.FoldViewLayoutNG"
            java.lang.String r0 = "com_bytedance_ies_xelement_viewpager_foldview_FoldViewLayoutNG_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lba:
            return r5
        Lbb:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2288431Eb0.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return this.o.startNestedScroll(i, i2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        if (this.k) {
            return this.o.dispatchNestedPreFling(f, f2);
        }
        return super.dispatchNestedPreFling(f, f2);
    }

    public C2288431Eb0(Context context, LynxFoldViewNG mFoldview) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mFoldview, "mFoldview");
        new LinkedHashMap();
        super(context);
        this.g = mFoldview;
        this.l = true;
        this.o = new NestedScrollingChildHelper(this);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        if (this.k) {
            return this.o.dispatchNestedFling(f, f2, z);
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
        return this.o.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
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
        return this.o.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }
}
