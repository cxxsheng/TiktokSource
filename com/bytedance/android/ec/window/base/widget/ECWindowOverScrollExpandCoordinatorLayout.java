package com.bytedance.android.ec.window.base.widget;

import X.C612510NtW;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowOverScrollExpandCoordinatorLayout extends CoordinatorLayout {
    public final Lazy a;
    public int b;
    public int c;
    public boolean d;
    public VelocityTracker e;
    public float f;
    public boolean g;
    public boolean h;

    public final boolean getTouchStoreInfoAreaSnapToheadEnable() {
        return this.h;
    }

    public final float getVelocityY() {
        return this.f;
    }

    private final int getTouchSlop() {
        return ((Number) this.a.getValue()).intValue();
    }

    public final Triple<AppBarLayout, ECWindowOverScrollExpandBehavior, ECWindowOverScrollExpandContainer> LIZIZ() {
        Object behavior;
        CoordinatorLayout.LayoutParams layoutParams;
        Iterator<T> it = ViewKt.getChildren(this).iterator();
        while (true) {
            ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior = null;
            if (!it.hasNext()) {
                return null;
            }
            View view = (View) it.next();
            if (view instanceof AppBarLayout) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                    behavior = layoutParams.getBehavior();
                } else {
                    behavior = null;
                }
                if (behavior instanceof ECWindowOverScrollExpandBehavior) {
                    eCWindowOverScrollExpandBehavior = (ECWindowOverScrollExpandBehavior) behavior;
                }
                View viewLIZ = C612510NtW.LIZ(view, AFLambdaS368S0000000_14.get$arr$(30));
                if (eCWindowOverScrollExpandBehavior != null && viewLIZ != null) {
                    ((AppBarLayout) view).addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) eCWindowOverScrollExpandBehavior);
                    eCWindowOverScrollExpandBehavior.initOnce(this);
                    return new Triple<>(view, eCWindowOverScrollExpandBehavior, viewLIZ);
                }
            }
        }
    }

    public final void setTouchStoreInfoAreaSnapToheadEnable(boolean z) {
        this.h = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        VelocityTracker velocityTracker;
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            if (!this.g) {
                return super.dispatchTouchEvent(ev);
            }
            if (this.e == null) {
                this.e = VelocityTracker.obtain();
            }
            int actionMasked = ev.getActionMasked();
            if (actionMasked == 0) {
                VelocityTracker velocityTracker2 = this.e;
                if (velocityTracker2 == null) {
                    this.e = VelocityTracker.obtain();
                } else {
                    Intrinsics.checkNotNull(velocityTracker2);
                    velocityTracker2.clear();
                }
                VelocityTracker velocityTracker3 = this.e;
                Intrinsics.checkNotNull(velocityTracker3);
                velocityTracker3.addMovement(ev);
            } else if (actionMasked == 2) {
                VelocityTracker velocityTracker4 = this.e;
                Intrinsics.checkNotNull(velocityTracker4);
                velocityTracker4.addMovement(ev);
                VelocityTracker velocityTracker5 = this.e;
                if (velocityTracker5 != null) {
                    velocityTracker5.computeCurrentVelocity(1000);
                }
                VelocityTracker velocityTracker6 = this.e;
                Intrinsics.checkNotNull(velocityTracker6);
                this.f = velocityTracker6.getYVelocity();
            } else if ((actionMasked == 1 || actionMasked == 3) && (velocityTracker = this.e) != null) {
                Intrinsics.checkNotNull(velocityTracker);
                velocityTracker.recycle();
                this.e = null;
            }
            return super.dispatchTouchEvent(ev);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.w.ECWindowOverScrollExpandCoordinatorLayout", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.g
            if (r0 != 0) goto L14
            boolean r0 = super.onInterceptTouchEvent(r7)
        L8:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Ld4
            boolean r5 = r0.booleanValue()
            goto Lb5
        L14:
            boolean r0 = com.bytedance.android.ec.window.base.setting.ECWindowSettings.LIZ()
            if (r0 != 0) goto L1f
            boolean r0 = super.onInterceptTouchEvent(r7)
            goto L8
        L1f:
            kotlin.Triple r0 = r6.LIZIZ()
            if (r0 == 0) goto Laf
            if (r7 == 0) goto Laf
            java.lang.Object r1 = r0.getSecond()
            com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandBehavior r1 = (com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandBehavior) r1
            java.lang.Object r0 = r0.getThird()
            com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandContainer r0 = (com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandContainer) r0
            boolean r0 = LIZ(r7, r0, r1)
            if (r0 != 0) goto L3e
            boolean r0 = super.onInterceptTouchEvent(r7)
            goto L8
        L3e:
            int r1 = r7.getActionMasked()
            r0 = 1
            if (r1 == 0) goto L9e
            r4 = 0
            r2 = -1
            if (r1 == r0) goto L97
            r0 = 2
            if (r1 == r0) goto L54
            r0 = 3
            if (r1 == r0) goto L97
        L4f:
            boolean r0 = super.onInterceptTouchEvent(r7)
            goto L8
        L54:
            int r3 = r6.b
            if (r3 >= 0) goto L8b
            r3 = 0
        L59:
            float r0 = r7.getRawX()
            int r0 = (int) r0
            r6.b = r0
            int r1 = r6.c
            if (r1 < 0) goto L6b
            float r0 = r7.getRawY()
            int r0 = (int) r0
            int r4 = r1 - r0
        L6b:
            float r0 = r7.getRawY()
            int r0 = (int) r0
            r6.c = r0
            int r1 = java.lang.Math.abs(r3)
            int r0 = java.lang.Math.abs(r4)
            if (r1 >= r0) goto L92
            if (r4 >= 0) goto L92
            int r1 = java.lang.Math.abs(r4)
            int r0 = r6.getTouchSlop()
            if (r1 <= r0) goto L92
            r0 = 1
            goto L8
        L8b:
            float r0 = r7.getRawX()
            int r0 = (int) r0
            int r3 = r3 - r0
            goto L59
        L92:
            r6.b = r2
            r6.c = r2
            goto L4f
        L97:
            r6.d = r4
            r6.b = r2
            r6.c = r2
            goto L4f
        L9e:
            r6.d = r0
            float r0 = r7.getRawX()
            int r0 = (int) r0
            r6.b = r0
            float r0 = r7.getRawY()
            int r0 = (int) r0
            r6.c = r0
            goto L4f
        Laf:
            boolean r0 = super.onInterceptTouchEvent(r7)
            goto L8
        Lb5:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lc7
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc7
            if (r0 == 0) goto Ld3
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lc7
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lc7
            if (r0 == 0) goto Ld3
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Lc7
            return r5
        Lc7:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.wi.ba.w.ECWindowOverScrollExpandCoordinatorLayout"
            java.lang.String r0 = "com_bytedance_android_ec_window_base_widget_ECWindowOverScrollExpandCoordinatorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ld3:
            return r5
        Ld4:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandCoordinatorLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0111  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandCoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECWindowOverScrollExpandCoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowOverScrollExpandCoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 27));
        this.b = -1;
        this.c = -1;
        this.g = true;
    }

    public static boolean LIZ(MotionEvent motionEvent, ECWindowOverScrollExpandContainer eCWindowOverScrollExpandContainer, ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior) {
        if (!eCWindowOverScrollExpandBehavior.couldOffsetDown()) {
            return false;
        }
        int iTargetOriginHeight = eCWindowOverScrollExpandBehavior.targetOriginHeight();
        int iTargetMaxHeight = eCWindowOverScrollExpandBehavior.targetMaxHeight();
        if (iTargetOriginHeight <= 0 || iTargetMaxHeight <= iTargetOriginHeight) {
            return false;
        }
        Rect rect = new Rect();
        if (!eCWindowOverScrollExpandContainer.getGlobalVisibleRect(rect) || motionEvent.getRawY() <= rect.bottom) {
            return false;
        }
        int iTargetOriginHeight2 = eCWindowOverScrollExpandBehavior.targetOriginHeight();
        int iTargetMaxHeight2 = eCWindowOverScrollExpandBehavior.targetMaxHeight();
        int iHeight = rect.height();
        if (iTargetOriginHeight2 > iHeight || iHeight >= iTargetMaxHeight2) {
            return false;
        }
        return true;
    }
}
