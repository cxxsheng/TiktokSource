package com.alibaba.android.vlayout.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.LayoutManagerHelper;
import com.alibaba.android.vlayout.OrientationHelperEx;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.alibaba.android.vlayout.layout.FixAreaLayoutHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* loaded from: classes46.dex */
public class FixLayoutHelper extends FixAreaLayoutHelper {
    public boolean isAddFixViewImmediately;
    public boolean isRemoveFixViewImmediately;
    public int mAlignType;
    public boolean mDoNormalHandle;
    public View mFixView;
    public FixViewAppearAnimatorListener mFixViewAppearAnimatorListener;
    public FixViewDisappearAnimatorListener mFixViewDisappearAnimatorListener;
    public int mPos;
    public boolean mShouldDrawn;
    public boolean mSketchMeasure;
    public int mX;
    public int mY;

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public boolean requireLayoutView() {
        return false;
    }

    @Override // com.alibaba.android.vlayout.layout.MarginLayoutHelper
    public void setMargin(int i, int i2, int i3, int i4) {
    }

    public boolean shouldBeDraw(LayoutManagerHelper layoutManagerHelper, int i, int i2, int i3) {
        return true;
    }

    public static class FixViewAppearAnimatorListener extends AnimatorListenerAdapter {
        public DelegateAnimatorListener _d_p;
        public View mFixView;
        public LayoutManagerHelper mLayoutManagerHelper;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        public FixViewAppearAnimatorListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.mFixView.setVisibility(0);
        }

        public void bindAction(LayoutManagerHelper layoutManagerHelper, View view) {
            this.mLayoutManagerHelper = layoutManagerHelper;
            this.mFixView = view;
        }
    }

    public static class FixViewDisappearAnimatorListener extends AnimatorListenerAdapter {
        public DelegateAnimatorListener _d_p;
        public boolean isAnimating;
        public Runnable mEndAction;
        public View mFixView;
        public LayoutManagerHelper mLayoutManagerHelper;
        public RecyclerView.Recycler mRecycler;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        public FixViewDisappearAnimatorListener() {
        }

        public boolean isAnimating() {
            return this.isAnimating;
        }

        public void withEndAction(Runnable runnable) {
            this.mEndAction = runnable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.mLayoutManagerHelper.removeChildView(this.mFixView);
            this.mRecycler.recycleView(this.mFixView);
            this.isAnimating = false;
            Runnable runnable = this.mEndAction;
            if (runnable != null) {
                runnable.run();
                this.mEndAction = null;
            }
        }

        public void bindAction(RecyclerView.Recycler recycler, LayoutManagerHelper layoutManagerHelper, View view) {
            this.isAnimating = true;
            this.mRecycler = recycler;
            this.mLayoutManagerHelper = layoutManagerHelper;
            this.mFixView = view;
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public View getFixedView() {
        return this.mFixView;
    }

    public void setAlignType(int i) {
        this.mAlignType = i;
    }

    public void setSketchMeasure(boolean z) {
        this.mSketchMeasure = z;
    }

    public void setX(int i) {
        this.mX = i;
    }

    public void setY(int i) {
        this.mY = i;
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public void setItemCount(int i) {
        if (i > 0) {
            super.setItemCount(1);
        } else {
            super.setItemCount(0);
        }
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper
    public void onClear(LayoutManagerHelper layoutManagerHelper) {
        super.onClear(layoutManagerHelper);
        View view = this.mFixView;
        if (view != null) {
            layoutManagerHelper.removeChildView(view);
            layoutManagerHelper.recycleView(this.mFixView);
            this.mFixView.animate().cancel();
            this.mFixView = null;
            this.isAddFixViewImmediately = false;
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void onRangeChange(int i, int i2) {
        this.mPos = i;
    }

    public FixLayoutHelper(int i, int i2) {
        this(0, i, i2);
    }

    public void addFixViewWithAnimator(LayoutManagerHelper layoutManagerHelper, View view) {
        ViewPropertyAnimator viewPropertyAnimatorOnGetFixViewAppearAnimator;
        FixAreaLayoutHelper.FixViewAnimatorHelper fixViewAnimatorHelper = this.mFixViewAnimatorHelper;
        if (fixViewAnimatorHelper != null && (viewPropertyAnimatorOnGetFixViewAppearAnimator = fixViewAnimatorHelper.onGetFixViewAppearAnimator(view)) != null) {
            view.setVisibility(4);
            layoutManagerHelper.addFixedView(view);
            this.mFixViewAppearAnimatorListener.bindAction(layoutManagerHelper, view);
            viewPropertyAnimatorOnGetFixViewAppearAnimator.setListener(this.mFixViewAppearAnimatorListener).start();
        } else {
            layoutManagerHelper.addFixedView(view);
        }
        this.isRemoveFixViewImmediately = false;
    }

    public void doMeasureAndLayout(View view, LayoutManagerHelper layoutManagerHelper) {
        boolean z;
        int childMeasureSpec;
        int paddingLeft;
        int paddingTop;
        int decoratedMeasurement;
        int contentWidth;
        int decoratedMeasurementInOther;
        int contentHeight;
        int measuredHeight;
        int i;
        int childMeasureSpec2;
        if (view != null && layoutManagerHelper != null) {
            VirtualLayoutManager.LayoutParams layoutParams = (VirtualLayoutManager.LayoutParams) view.getLayoutParams();
            OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
            if (layoutManagerHelper.getOrientation() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int contentWidth2 = (layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingLeft()) - layoutManagerHelper.getPaddingRight();
                int i2 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                if (i2 < 0) {
                    if (this.mSketchMeasure) {
                        i2 = -1;
                    } else {
                        i2 = -2;
                    }
                }
                int childMeasureSpec3 = layoutManagerHelper.getChildMeasureSpec(contentWidth2, i2, false);
                if (!Float.isNaN(layoutParams.mAspectRatio) && layoutParams.mAspectRatio > 0.0f) {
                    childMeasureSpec2 = layoutManagerHelper.getChildMeasureSpec((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingTop()) - layoutManagerHelper.getPaddingBottom(), (int) ((View.MeasureSpec.getSize(childMeasureSpec3) / layoutParams.mAspectRatio) + 0.5f), false);
                } else if (!Float.isNaN(this.mAspectRatio) && this.mAspectRatio > 0.0f) {
                    childMeasureSpec2 = layoutManagerHelper.getChildMeasureSpec((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingTop()) - layoutManagerHelper.getPaddingBottom(), (int) ((View.MeasureSpec.getSize(childMeasureSpec3) / this.mAspectRatio) + 0.5f), false);
                } else {
                    int contentHeight2 = (layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingTop()) - layoutManagerHelper.getPaddingBottom();
                    int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                    if (i3 < 0) {
                        boolean z2 = this.mSketchMeasure;
                        i3 = -2;
                    }
                    childMeasureSpec2 = layoutManagerHelper.getChildMeasureSpec(contentHeight2, i3, false);
                }
                layoutManagerHelper.measureChildWithMargins(view, childMeasureSpec3, childMeasureSpec2);
            } else {
                int contentHeight3 = (layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingTop()) - layoutManagerHelper.getPaddingBottom();
                int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                if (i4 < 0) {
                    if (this.mSketchMeasure) {
                        i4 = -1;
                    } else {
                        i4 = -2;
                    }
                }
                int childMeasureSpec4 = layoutManagerHelper.getChildMeasureSpec(contentHeight3, i4, false);
                if (!Float.isNaN(layoutParams.mAspectRatio) && layoutParams.mAspectRatio > 0.0f) {
                    childMeasureSpec = layoutManagerHelper.getChildMeasureSpec((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingLeft()) - layoutManagerHelper.getPaddingRight(), (int) ((View.MeasureSpec.getSize(childMeasureSpec4) * layoutParams.mAspectRatio) + 0.5f), false);
                } else if (!Float.isNaN(this.mAspectRatio) && this.mAspectRatio > 0.0f) {
                    childMeasureSpec = layoutManagerHelper.getChildMeasureSpec((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingLeft()) - layoutManagerHelper.getPaddingRight(), (int) ((View.MeasureSpec.getSize(childMeasureSpec4) * this.mAspectRatio) + 0.5f), false);
                } else {
                    int contentWidth3 = (layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingLeft()) - layoutManagerHelper.getPaddingRight();
                    int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                    if (i5 < 0) {
                        boolean z3 = this.mSketchMeasure;
                        i5 = -2;
                    }
                    childMeasureSpec = layoutManagerHelper.getChildMeasureSpec(contentWidth3, i5, false);
                }
                layoutManagerHelper.measureChildWithMargins(view, childMeasureSpec, childMeasureSpec4);
            }
            int i6 = this.mAlignType;
            if (i6 == 1) {
                paddingTop = layoutManagerHelper.getPaddingTop() + this.mY + this.mAdjuster.top;
                contentWidth = ((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingRight()) - this.mX) - this.mAdjuster.right;
                paddingLeft = ((contentWidth - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) - view.getMeasuredWidth();
                contentHeight = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + view.getMeasuredHeight();
            } else {
                if (i6 == 2) {
                    paddingLeft = layoutManagerHelper.getPaddingLeft() + this.mX + this.mAdjuster.left;
                    contentHeight = ((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingBottom()) - this.mY) - this.mAdjuster.bottom;
                    contentWidth = view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    measuredHeight = (contentHeight - view.getMeasuredHeight()) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    i = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                } else if (i6 == 3) {
                    contentWidth = ((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingRight()) - this.mX) - this.mAdjuster.right;
                    contentHeight = ((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingBottom()) - this.mY) - this.mAdjuster.bottom;
                    paddingLeft = ((contentWidth - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) - view.getMeasuredWidth();
                    measuredHeight = (contentHeight - view.getMeasuredHeight()) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    i = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                } else {
                    paddingLeft = this.mAdjuster.left + layoutManagerHelper.getPaddingLeft() + this.mX;
                    paddingTop = layoutManagerHelper.getPaddingTop() + this.mY + this.mAdjuster.top;
                    if (z) {
                        decoratedMeasurement = mainOrientationHelper.getDecoratedMeasurementInOther(view);
                    } else {
                        decoratedMeasurement = mainOrientationHelper.getDecoratedMeasurement(view);
                    }
                    contentWidth = decoratedMeasurement + paddingLeft;
                    if (z) {
                        decoratedMeasurementInOther = mainOrientationHelper.getDecoratedMeasurement(view);
                    } else {
                        decoratedMeasurementInOther = mainOrientationHelper.getDecoratedMeasurementInOther(view);
                    }
                    contentHeight = decoratedMeasurementInOther + paddingTop;
                }
                paddingTop = measuredHeight - i;
            }
            layoutChildWithMargin(view, paddingLeft, paddingTop, contentWidth, contentHeight, layoutManagerHelper);
        }
    }

    public FixLayoutHelper(int i, int i2, int i3) {
        this.mPos = -1;
        this.mShouldDrawn = true;
        this.isRemoveFixViewImmediately = true;
        this.mFixViewAppearAnimatorListener = new FixViewAppearAnimatorListener();
        this.mFixViewDisappearAnimatorListener = new FixViewDisappearAnimatorListener();
        this.mAlignType = i;
        this.mX = i2;
        this.mY = i3;
        setItemCount(1);
    }

    private void removeFixViewWithAnimator(RecyclerView.Recycler recycler, LayoutManagerHelper layoutManagerHelper, View view) {
        FixAreaLayoutHelper.FixViewAnimatorHelper fixViewAnimatorHelper;
        if (!this.isRemoveFixViewImmediately && (fixViewAnimatorHelper = this.mFixViewAnimatorHelper) != null) {
            ViewPropertyAnimator viewPropertyAnimatorOnGetFixViewDisappearAnimator = fixViewAnimatorHelper.onGetFixViewDisappearAnimator(view);
            if (viewPropertyAnimatorOnGetFixViewDisappearAnimator != null) {
                this.mFixViewDisappearAnimatorListener.bindAction(recycler, layoutManagerHelper, view);
                viewPropertyAnimatorOnGetFixViewDisappearAnimator.setListener(this.mFixViewDisappearAnimatorListener).start();
                this.isAddFixViewImmediately = false;
                return;
            } else {
                layoutManagerHelper.removeChildView(view);
                recycler.recycleView(view);
                this.isAddFixViewImmediately = false;
                return;
            }
        }
        layoutManagerHelper.removeChildView(view);
        recycler.recycleView(view);
        this.isAddFixViewImmediately = false;
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public void beforeLayout(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutManagerHelper layoutManagerHelper) {
        super.beforeLayout(recycler, state, layoutManagerHelper);
        View view = this.mFixView;
        if (view != null && layoutManagerHelper.isViewHolderUpdated(view)) {
            layoutManagerHelper.removeChildView(this.mFixView);
            recycler.recycleView(this.mFixView);
            this.mFixView = null;
            this.isAddFixViewImmediately = true;
        }
        this.mDoNormalHandle = false;
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper
    public void layoutViews(RecyclerView.Recycler recycler, RecyclerView.State state, VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper) {
        if (isOutOfRange(layoutStateWrapper.getCurrentPosition())) {
            return;
        }
        if (!this.mShouldDrawn) {
            layoutStateWrapper.skipCurrentPosition();
            return;
        }
        View next = this.mFixView;
        if (next == null) {
            next = layoutStateWrapper.next(recycler);
        } else {
            layoutStateWrapper.skipCurrentPosition();
        }
        if (next == null) {
            layoutChunkResult.mFinished = true;
            return;
        }
        boolean zIsPreLayout = state.isPreLayout();
        this.mDoNormalHandle = zIsPreLayout;
        if (zIsPreLayout) {
            layoutManagerHelper.addChildView(layoutStateWrapper, next);
        }
        this.mFixView = next;
        doMeasureAndLayout(next, layoutManagerHelper);
        layoutChunkResult.mConsumed = 0;
        layoutChunkResult.mIgnoreConsumed = true;
        handleStateOnResult(layoutChunkResult, next);
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public void afterLayout(final RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3, final LayoutManagerHelper layoutManagerHelper) {
        super.afterLayout(recycler, state, i, i2, i3, layoutManagerHelper);
        if (this.mPos < 0) {
            return;
        }
        if (this.mDoNormalHandle && state.isPreLayout()) {
            View view = this.mFixView;
            if (view != null) {
                layoutManagerHelper.removeChildView(view);
                recycler.recycleView(this.mFixView);
                this.isAddFixViewImmediately = false;
            }
            this.mFixView = null;
            return;
        }
        if (shouldBeDraw(layoutManagerHelper, i, i2, i3)) {
            this.mShouldDrawn = true;
            View view2 = this.mFixView;
            if (view2 != null) {
                if (view2.getParent() == null) {
                    addFixViewWithAnimator(layoutManagerHelper, this.mFixView);
                    return;
                } else {
                    layoutManagerHelper.addFixedView(this.mFixView);
                    this.isRemoveFixViewImmediately = false;
                    return;
                }
            }
            Runnable runnable = new Runnable() { // from class: com.alibaba.android.vlayout.layout.FixLayoutHelper.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    FixLayoutHelper fixLayoutHelper = FixLayoutHelper.this;
                    fixLayoutHelper.mFixView = recycler.getViewForPosition(fixLayoutHelper.mPos);
                    FixLayoutHelper fixLayoutHelper2 = FixLayoutHelper.this;
                    fixLayoutHelper2.doMeasureAndLayout(fixLayoutHelper2.mFixView, layoutManagerHelper);
                    FixLayoutHelper fixLayoutHelper3 = FixLayoutHelper.this;
                    if (fixLayoutHelper3.isAddFixViewImmediately) {
                        layoutManagerHelper.addFixedView(fixLayoutHelper3.mFixView);
                        FixLayoutHelper.this.isRemoveFixViewImmediately = false;
                    } else {
                        fixLayoutHelper3.addFixViewWithAnimator(layoutManagerHelper, fixLayoutHelper3.mFixView);
                    }
                }
            };
            if (this.mFixViewDisappearAnimatorListener.isAnimating()) {
                this.mFixViewDisappearAnimatorListener.withEndAction(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        this.mShouldDrawn = false;
        View view3 = this.mFixView;
        if (view3 == null) {
            return;
        }
        removeFixViewWithAnimator(recycler, layoutManagerHelper, view3);
        this.mFixView = null;
    }
}
