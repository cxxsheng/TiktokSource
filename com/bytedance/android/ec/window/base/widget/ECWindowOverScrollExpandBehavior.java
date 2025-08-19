package com.bytedance.android.ec.window.base.widget;

import X.C0OE7;
import X.C0OE8;
import X.C0OE9;
import X.C357840Dtj;
import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.ec.window.base.setting.ECWindowSettings;
import com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandBehavior;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class ECWindowOverScrollExpandBehavior extends WindowControllableAppBarSnapBehavior {
    public static final C0OE8 Companion = new Object() { // from class: X.0OE8
    };
    public ValueAnimator animator;
    public boolean couldAnimate;
    public int deltaY;
    public int dyLast;
    public C0OE7 expandController;
    public boolean expandEnable;
    public View expandTarget;
    public final Rect expandTargetBounds;
    public boolean isFullyCollapsing;
    public int lastHeight;
    public int originHeight;
    public C0OE9 relatingAdjustTarget;
    public int snapToHeadHeight;

    public final C0OE9 getRelatingAdjustTarget() {
        return null;
    }

    public final void setRelatingAdjustTarget(C0OE9 c0oe9) {
    }

    public final int getDeltaY() {
        return this.deltaY;
    }

    public final C0OE7 getExpandController() {
        return this.expandController;
    }

    public final int getLastHeight() {
        return this.lastHeight;
    }

    public final int getOriginHeight() {
        return this.originHeight;
    }

    public final int getSnapToHeadHeight() {
        return this.snapToHeadHeight;
    }

    public final int targetOriginHeight() {
        return this.originHeight;
    }

    private final boolean optEnable() {
        return ECWindowSettings.LIZ();
    }

    public void recover() {
        if (!this.isFullyCollapsing) {
            fullyCollapse();
        }
    }

    private final void cancelRecover() {
        ValueAnimator valueAnimator;
        if (this.isFullyCollapsing && (valueAnimator = this.animator) != null) {
            valueAnimator.cancel();
        }
    }

    public final int targetMaxHeight() {
        return targetOriginHeight() + expandLimit();
    }

    private final int expandLimit() {
        C0OE7 c0oe7 = this.expandController;
        if (c0oe7 != null) {
            return c0oe7.LIZ();
        }
        return C357840Dtj.LIZIZ(0);
    }

    public final boolean isExpand() {
        this.expandTargetBounds.setEmpty();
        View view = this.expandTarget;
        if (view != null) {
            view.getGlobalVisibleRect(this.expandTargetBounds);
        }
        if (this.expandTargetBounds.bottom > this.originHeight) {
            return true;
        }
        return false;
    }

    private final boolean readyToCollapse() {
        this.expandTargetBounds.setEmpty();
        View view = this.expandTarget;
        if (view != null) {
            view.getGlobalVisibleRect(this.expandTargetBounds);
        }
        int i = this.expandTargetBounds.bottom;
        int i2 = this.originHeight;
        if (i > i2 && i <= i2 + expandLimit()) {
            return true;
        }
        return false;
    }

    private final boolean readyToExpand() {
        this.expandTargetBounds.setEmpty();
        View view = this.expandTarget;
        if (view != null) {
            view.getGlobalVisibleRect(this.expandTargetBounds);
        }
        int i = this.expandTargetBounds.bottom;
        int i2 = this.originHeight;
        if (i >= i2 && i < i2 + expandLimit()) {
            return true;
        }
        return false;
    }

    public ECWindowOverScrollExpandBehavior() {
        this.expandTargetBounds = new Rect();
    }

    private final void fullyCollapse() {
        long jLJFF;
        int i = this.deltaY;
        if (i <= 0) {
            return;
        }
        this.isFullyCollapsing = true;
        C0OE7 c0oe7 = this.expandController;
        if (c0oe7 != null) {
            c0oe7.onRelease(this.originHeight + i);
        }
        this.deltaY = 0;
        if (this.couldAnimate) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.lastHeight, this.originHeight);
            C0OE7 c0oe72 = this.expandController;
            if (c0oe72 != null) {
                jLJFF = c0oe72.LJFF();
            } else {
                jLJFF = 200;
            }
            ValueAnimator duration = valueAnimatorOfInt.setDuration(jLJFF);
            this.animator = duration;
            duration.setInterpolator(new DecelerateInterpolator());
            duration.addUpdateListener(new AUListenerS199S0100000_14(this, 4));
            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0OE6
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior = this.a;
                    ECWindowOverScrollExpandBehavior.adjustTarget$default(eCWindowOverScrollExpandBehavior, eCWindowOverScrollExpandBehavior.getOriginHeight(), 0, 2, null);
                    ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior2 = this.a;
                    eCWindowOverScrollExpandBehavior2.isFullyCollapsing = false;
                    C0OE7 expandController = eCWindowOverScrollExpandBehavior2.getExpandController();
                    if (expandController != null) {
                        expandController.LIZLLL();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior = this.a;
                    eCWindowOverScrollExpandBehavior.isFullyCollapsing = false;
                    C0OE7 expandController = eCWindowOverScrollExpandBehavior.getExpandController();
                    if (expandController != null) {
                        expandController.LIZLLL();
                    }
                }
            });
            duration.start();
            return;
        }
        adjustTarget$default(this, this.originHeight, 0, 2, null);
        this.isFullyCollapsing = false;
        C0OE7 c0oe73 = this.expandController;
        if (c0oe73 == null) {
            return;
        }
        c0oe73.LIZLLL();
    }

    public final void setDeltaY(int i) {
        this.deltaY = i;
    }

    public final void setExpandController(C0OE7 c0oe7) {
        this.expandController = c0oe7;
    }

    public final void setExpandEnable(boolean z) {
        this.expandEnable = z;
    }

    public final void setLastHeight(int i) {
        this.lastHeight = i;
    }

    public final void setOriginHeight(int i) {
        this.originHeight = i;
    }

    public final void setSnapToHeadHeight(int i) {
        this.snapToHeadHeight = i;
    }

    public void initOnce(View coordinator) {
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        if (this.expandTarget == null) {
            this.expandTarget = coordinator.findViewWithTag("ecOverScrollExpandTarget");
        }
        if (this.originHeight <= 0) {
            refreshTargetOriginHeight$default(this, null, 1, null);
        }
        this.couldAnimate = true;
    }

    public final void refreshTargetOriginHeight(Integer num) {
        int measuredHeight;
        if (num != null) {
            measuredHeight = num.intValue();
        } else {
            View view = this.expandTarget;
            if (view != null) {
                measuredHeight = view.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
        }
        this.originHeight = measuredHeight;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowOverScrollExpandBehavior(WindowSnapStrategy snapStrategy) {
        super(snapStrategy);
        Intrinsics.checkNotNullParameter(snapStrategy, "snapStrategy");
        this.expandTargetBounds = new Rect();
    }

    public int applyAdjust(int i) {
        C0OE7 c0oe7;
        if (i < 0 && !this.expandEnable) {
            return 0;
        }
        int i2 = this.deltaY;
        int i3 = (-i) + i2;
        this.deltaY = i3;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i3, 0), expandLimit());
        this.deltaY = iCoerceAtMost;
        int i4 = this.originHeight;
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtMost + i4, i4);
        adjustTarget(iCoerceAtLeast, this.deltaY);
        C0OE7 c0oe72 = this.expandController;
        if (c0oe72 != null) {
            c0oe72.LIZIZ(iCoerceAtLeast);
        }
        if (iCoerceAtLeast >= this.originHeight + expandLimit() && (c0oe7 = this.expandController) != null) {
            c0oe7.LJ();
        }
        return i2 - this.deltaY;
    }

    public ECWindowOverScrollExpandBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.expandTargetBounds = new Rect();
    }

    public ECWindowOverScrollExpandBehavior(float f, float f2) {
        super(f, f2);
        this.expandTargetBounds = new Rect();
    }

    public void adjustTarget(int i, int i2) {
        if (i == this.lastHeight) {
            return;
        }
        this.lastHeight = i;
        View view = this.expandTarget;
        if (view != null) {
            view.getLayoutParams().height = i;
            view.requestLayout();
        }
    }

    @Override // com.bytedance.android.ec.window.base.widget.WindowControllableAppBarSnapBehavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        onStopNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i);
    }

    public static /* synthetic */ void refreshTargetOriginHeight$default(ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior, Integer num, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                num = null;
            }
            eCWindowOverScrollExpandBehavior.refreshTargetOriginHeight(num);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshTargetOriginHeight");
    }

    @Override // com.bytedance.android.ec.window.base.widget.WindowControllableAppBarSnapBehavior, com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout abl, View target, int i) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(abl, "abl");
        Intrinsics.checkNotNullParameter(target, "target");
        recover();
        this.dyLast = 0;
        super.onStopNestedScroll(coordinatorLayout, abl, target, i);
    }

    public static /* synthetic */ void adjustTarget$default(ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i2 = 0;
            }
            eCWindowOverScrollExpandBehavior.adjustTarget(i, i2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: adjustTarget");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, float f, float f2) {
        int iCurrentOffset;
        WindowControllableAppBarSnapBehavior windowControllableAppBarSnapBehavior;
        CoordinatorLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (Intrinsics.areEqual(child.getTag(), "no_fling")) {
            ViewGroup.LayoutParams layoutParams2 = child.getLayoutParams();
            CoordinatorLayout.Behavior behavior = null;
            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                behavior = layoutParams.getBehavior();
            }
            if ((behavior instanceof WindowControllableAppBarSnapBehavior) && (windowControllableAppBarSnapBehavior = (WindowControllableAppBarSnapBehavior) behavior) != null) {
                iCurrentOffset = windowControllableAppBarSnapBehavior.currentOffset();
            } else {
                iCurrentOffset = 0;
            }
            if (Math.abs(iCurrentOffset) < Math.abs(child.getTotalScrollRange())) {
                return true;
            }
        }
        if (f2 > 100.0f) {
            this.couldAnimate = false;
        }
        return super.onNestedPreFling(coordinatorLayout, (CoordinatorLayout) child, target, f, f2);
    }

    @Override // com.bytedance.android.ec.window.base.widget.WindowControllableAppBarSnapBehavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        return onStartNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, view3, i, i2);
    }

    @Override // com.bytedance.android.ec.window.base.widget.WindowControllableAppBarSnapBehavior, com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public boolean onStartNestedScroll(CoordinatorLayout parent, AppBarLayout child, View directTargetChild, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        initOnce(parent);
        cancelRecover();
        boolean zOnStartNestedScroll = super.onStartNestedScroll(parent, child, directTargetChild, target, i, i2);
        if ((optEnable() || (target instanceof ECWindowOverScrollExpandContainer)) && (readyToExpand() || readyToCollapse())) {
            return true;
        }
        return zOnStartNestedScroll;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        onNestedPreScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i, i2, iArr, i3);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, int i, int i2, int[] consumed, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        boolean zOptEnable = optEnable();
        if ((!zOptEnable && !(target instanceof ECWindowOverScrollExpandContainer)) || this.isFullyCollapsing || (i2 >= 0 ? i2 <= 0 || !readyToCollapse() : !readyToExpand())) {
            super.onNestedPreScroll(coordinatorLayout, child, target, i, i2, consumed, i3);
            return;
        }
        if (zOptEnable) {
            boolean z = target instanceof ECWindowOverScrollExpandContainer;
            if (z) {
                i4 = 0;
            } else {
                i4 = this.dyLast;
            }
            int i5 = i4 + i2;
            int iApplyAdjust = applyAdjust(i5);
            if (z) {
                i2 = iApplyAdjust;
            }
            consumed[1] = i2;
            this.dyLast = i5;
            return;
        }
        applyAdjust(i2);
    }
}
