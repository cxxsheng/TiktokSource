package com.bytedance.android.ec.store.widget;

import X.C10758042n;
import X.C1CV8;
import X.C1CV9;
import X.C1CVA;
import X.C357840Dtj;
import Y.AUListenerS229S0100000_47;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class ECOverScrollExpandBehavior extends ControllableAppBarSnapBehavior {
    public static final C1CV8 Companion = new Object() { // from class: X.1CV8
    };
    public ValueAnimator animator;
    public boolean couldAnimate;
    public int deltaY;
    public int dyLast;
    public C1CVA expandController;
    public boolean expandEnable;
    public View expandTarget;
    public final Rect expandTargetBounds;
    public boolean isFullyCollapsing;
    public int lastHeight;
    public int originHeight;
    public C1CV9 relatingAdjustTarget;
    public int snapToHeadHeight;

    public final C1CV9 getRelatingAdjustTarget() {
        return null;
    }

    public final void setRelatingAdjustTarget(C1CV9 c1cv9) {
    }

    public final int getDeltaY() {
        return this.deltaY;
    }

    public final C1CVA getExpandController() {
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
        return ECStoreSettings.LJ();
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

    private final int expandLimit() {
        if (this.expandController == null) {
            return C357840Dtj.LIZIZ(0);
        }
        throw null;
    }

    public final int targetMaxHeight() {
        return targetOriginHeight() + expandLimit();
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

    public ECOverScrollExpandBehavior() {
        this.expandTargetBounds = new Rect();
    }

    private final void fullyCollapse() {
        if (this.deltaY <= 0) {
            return;
        }
        this.isFullyCollapsing = true;
        if (this.expandController == null) {
            this.deltaY = 0;
            if (this.couldAnimate) {
                ValueAnimator duration = ValueAnimator.ofInt(this.lastHeight, this.originHeight).setDuration(200L);
                this.animator = duration;
                duration.setInterpolator(new DecelerateInterpolator());
                duration.addUpdateListener(new AUListenerS229S0100000_47(this, 0));
                TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.1CV7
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
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ECOverScrollExpandBehavior eCOverScrollExpandBehavior = this.a;
                        eCOverScrollExpandBehavior.isFullyCollapsing = false;
                        eCOverScrollExpandBehavior.getExpandController();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ECOverScrollExpandBehavior eCOverScrollExpandBehavior = this.a;
                        ECOverScrollExpandBehavior.adjustTarget$default(eCOverScrollExpandBehavior, eCOverScrollExpandBehavior.getOriginHeight(), 0, 2, null);
                        ECOverScrollExpandBehavior eCOverScrollExpandBehavior2 = this.a;
                        eCOverScrollExpandBehavior2.isFullyCollapsing = false;
                        eCOverScrollExpandBehavior2.getExpandController();
                    }
                });
                duration.start();
                return;
            }
            adjustTarget$default(this, this.originHeight, 0, 2, null);
            this.isFullyCollapsing = false;
            return;
        }
        throw null;
    }

    public final void setDeltaY(int i) {
        this.deltaY = i;
    }

    public final void setExpandController(C1CVA c1cva) {
        this.expandController = c1cva;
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
    public ECOverScrollExpandBehavior(SnapStrategy snapStrategy) {
        super(snapStrategy);
        Intrinsics.checkNotNullParameter(snapStrategy, "snapStrategy");
        this.expandTargetBounds = new Rect();
    }

    public int applyAdjust(int i) {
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
        if (this.expandController == null) {
            if (iCoerceAtLeast >= this.originHeight + expandLimit() && this.expandController != null) {
                throw null;
            }
            return i2 - this.deltaY;
        }
        throw null;
    }

    public ECOverScrollExpandBehavior(float f, float f2) {
        super(f, f2);
        this.expandTargetBounds = new Rect();
    }

    public ECOverScrollExpandBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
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

    @Override // com.bytedance.android.ec.store.widget.ControllableAppBarSnapBehavior, com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return onTouchEvent(coordinatorLayout, (AppBarLayout) view, motionEvent);
    }

    @Override // com.bytedance.android.ec.store.widget.ControllableAppBarSnapBehavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        onStopNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i);
    }

    public static /* synthetic */ void refreshTargetOriginHeight$default(ECOverScrollExpandBehavior eCOverScrollExpandBehavior, Integer num, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                num = null;
            }
            eCOverScrollExpandBehavior.refreshTargetOriginHeight(num);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshTargetOriginHeight");
    }

    @Override // com.bytedance.android.ec.store.widget.ControllableAppBarSnapBehavior, com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout abl, View target, int i) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(abl, "abl");
        Intrinsics.checkNotNullParameter(target, "target");
        recover();
        this.dyLast = 0;
        super.onStopNestedScroll(coordinatorLayout, abl, target, i);
    }

    public static /* synthetic */ void adjustTarget$default(ECOverScrollExpandBehavior eCOverScrollExpandBehavior, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i2 = 0;
            }
            eCOverScrollExpandBehavior.adjustTarget(i, i2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: adjustTarget");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, float f, float f2) {
        int iCurrentOffset;
        ControllableAppBarSnapBehavior controllableAppBarSnapBehavior;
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
            if ((behavior instanceof ControllableAppBarSnapBehavior) && (controllableAppBarSnapBehavior = (ControllableAppBarSnapBehavior) behavior) != null) {
                iCurrentOffset = controllableAppBarSnapBehavior.currentOffset();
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

    @Override // com.bytedance.android.ec.store.widget.ControllableAppBarSnapBehavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        return onStartNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, view3, i, i2);
    }

    @Override // com.bytedance.android.ec.store.widget.ControllableAppBarSnapBehavior, com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public boolean onStartNestedScroll(CoordinatorLayout parent, AppBarLayout child, View directTargetChild, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        initOnce(parent);
        cancelRecover();
        boolean zOnStartNestedScroll = super.onStartNestedScroll(parent, child, directTargetChild, target, i, i2);
        if ((optEnable() || (target instanceof C10758042n)) && (readyToExpand() || readyToCollapse())) {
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
        if ((!zOptEnable && !(target instanceof C10758042n)) || this.isFullyCollapsing || (i2 >= 0 ? i2 <= 0 || !readyToCollapse() : !readyToExpand())) {
            super.onNestedPreScroll(coordinatorLayout, child, target, i, i2, consumed, i3);
            return;
        }
        if (zOptEnable) {
            boolean z = target instanceof C10758042n;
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

    @Override // com.bytedance.android.ec.store.widget.ControllableAppBarSnapBehavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5) {
        onNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i, i2, i3, i4, i5);
    }
}
