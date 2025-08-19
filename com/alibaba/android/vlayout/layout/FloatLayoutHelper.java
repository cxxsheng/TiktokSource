package com.alibaba.android.vlayout.layout;

import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.LayoutManagerHelper;
import com.alibaba.android.vlayout.OrientationHelperEx;
import com.alibaba.android.vlayout.VirtualLayoutManager;

/* loaded from: classes46.dex */
public class FloatLayoutHelper extends FixAreaLayoutHelper {
    public int mAlignType;
    public boolean mDoNormalHandle;
    public View mFixView;
    public int mTransitionX;
    public int mTransitionY;
    public int mX;
    public int mY;
    public int mZIndex = 1;
    public int mPos = -1;
    public final View.OnTouchListener touchDragListener = new View.OnTouchListener() { // from class: com.alibaba.android.vlayout.layout.FloatLayoutHelper.1
        public int bottomMargin;
        public boolean isDrag;
        public int lastPosX;
        public int lastPosY;
        public int leftMargin;
        public int mTouchSlop;
        public final Rect parentLoction = new Rect();
        public int parentViewHeight;
        public int parentViewWidth;
        public int rightMargin;
        public int topMargin;

        private void doPullOverAnimation(View view) {
            ObjectAnimator objectAnimatorOfFloat;
            if (view.getTranslationX() + (view.getWidth() / 2) + view.getLeft() > this.parentViewWidth / 2) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), (((this.parentViewWidth - view.getWidth()) - view.getLeft()) - this.rightMargin) - FloatLayoutHelper.this.mAdjuster.right);
                FloatLayoutHelper.this.mTransitionX = (((this.parentViewWidth - view.getWidth()) - view.getLeft()) - this.rightMargin) - FloatLayoutHelper.this.mAdjuster.right;
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), (-view.getLeft()) + this.leftMargin + FloatLayoutHelper.this.mAdjuster.left);
                FloatLayoutHelper.this.mTransitionX = (-view.getLeft()) + this.leftMargin + FloatLayoutHelper.this.mAdjuster.left;
            }
            FloatLayoutHelper.this.mTransitionY = (int) view.getTranslationY();
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x00fe  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
            /*
                Method dump skipped, instructions count: 294
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.layout.FloatLayoutHelper.AnonymousClass1.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    };
    public boolean dragEnable = true;

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public boolean requireLayoutView() {
        return false;
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper
    public void setBgColor(int i) {
    }

    public boolean shouldBeDraw(int i, int i2) {
        return true;
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public View getFixedView() {
        return this.mFixView;
    }

    public void setAlignType(int i) {
        this.mAlignType = i;
    }

    public void setX(int i) {
        this.mX = i;
    }

    public void setY(int i) {
        this.mY = i;
    }

    public void setDragEnable(boolean z) {
        View.OnTouchListener onTouchListener;
        this.dragEnable = z;
        View view = this.mFixView;
        if (view != null) {
            if (z) {
                onTouchListener = this.touchDragListener;
            } else {
                onTouchListener = null;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, onTouchListener);
        }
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
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, null);
            layoutManagerHelper.removeChildView(this.mFixView);
            layoutManagerHelper.recycleView(this.mFixView);
            this.mFixView = null;
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void onRangeChange(int i, int i2) {
        this.mPos = i;
    }

    public void setDefaultLocation(int i, int i2) {
        this.mX = i;
        this.mY = i2;
    }

    private void doMeasureAndLayout(View view, LayoutManagerHelper layoutManagerHelper) {
        boolean z;
        int childMeasureSpec;
        int paddingLeft;
        int paddingTop;
        int decoratedMeasurement;
        int contentWidth;
        int decoratedMeasurementInOther;
        int contentHeight;
        int decoratedMeasurement2;
        int decoratedMeasurementInOther2;
        int decoratedMeasurementInOther3;
        int decoratedMeasurementInOther4;
        int decoratedMeasurement3;
        int childMeasureSpec2;
        if (view != null && layoutManagerHelper != null) {
            VirtualLayoutManager.LayoutParams layoutParams = (VirtualLayoutManager.LayoutParams) view.getLayoutParams();
            if (layoutManagerHelper.getOrientation() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int childMeasureSpec3 = layoutManagerHelper.getChildMeasureSpec((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingLeft()) - layoutManagerHelper.getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
                if (!Float.isNaN(layoutParams.mAspectRatio) && layoutParams.mAspectRatio > 0.0f) {
                    childMeasureSpec2 = layoutManagerHelper.getChildMeasureSpec((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingTop()) - layoutManagerHelper.getPaddingBottom(), (int) ((View.MeasureSpec.getSize(childMeasureSpec3) / layoutParams.mAspectRatio) + 0.5f), z);
                } else if (!Float.isNaN(this.mAspectRatio) && this.mAspectRatio > 0.0f) {
                    childMeasureSpec2 = layoutManagerHelper.getChildMeasureSpec((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingTop()) - layoutManagerHelper.getPaddingBottom(), (int) ((View.MeasureSpec.getSize(childMeasureSpec3) / this.mAspectRatio) + 0.5f), z);
                } else {
                    childMeasureSpec2 = layoutManagerHelper.getChildMeasureSpec((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingTop()) - layoutManagerHelper.getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, z);
                }
                layoutManagerHelper.measureChild(view, childMeasureSpec3, childMeasureSpec2);
            } else {
                int childMeasureSpec4 = layoutManagerHelper.getChildMeasureSpec((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingTop()) - layoutManagerHelper.getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, z);
                if (!Float.isNaN(layoutParams.mAspectRatio) && layoutParams.mAspectRatio > 0.0f) {
                    childMeasureSpec = layoutManagerHelper.getChildMeasureSpec((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingLeft()) - layoutManagerHelper.getPaddingRight(), (int) ((View.MeasureSpec.getSize(childMeasureSpec4) * layoutParams.mAspectRatio) + 0.5f), true);
                } else if (!Float.isNaN(this.mAspectRatio) && this.mAspectRatio > 0.0f) {
                    childMeasureSpec = layoutManagerHelper.getChildMeasureSpec((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingLeft()) - layoutManagerHelper.getPaddingRight(), (int) ((View.MeasureSpec.getSize(childMeasureSpec4) * this.mAspectRatio) + 0.5f), true);
                } else {
                    childMeasureSpec = layoutManagerHelper.getChildMeasureSpec((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingLeft()) - layoutManagerHelper.getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
                }
                layoutManagerHelper.measureChild(view, childMeasureSpec, childMeasureSpec4);
            }
            OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
            int i = this.mAlignType;
            if (i == 1) {
                paddingTop = layoutManagerHelper.getPaddingTop() + this.mY + this.mAdjuster.top;
                contentWidth = ((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingRight()) - this.mX) - this.mAdjuster.right;
                paddingLeft = ((contentWidth - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) - view.getMeasuredWidth();
                contentHeight = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + view.getMeasuredHeight();
            } else if (i == 2) {
                paddingLeft = layoutManagerHelper.getPaddingLeft() + this.mX + this.mAdjuster.left;
                contentHeight = ((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingBottom()) - this.mY) - this.mAdjuster.bottom;
                contentWidth = view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                paddingTop = ((contentHeight - view.getMeasuredHeight()) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            } else if (i == 3) {
                contentWidth = ((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingRight()) - this.mX) - this.mAdjuster.right;
                contentHeight = ((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingBottom()) - this.mY) - this.mAdjuster.bottom;
                if (z) {
                    decoratedMeasurement2 = mainOrientationHelper.getDecoratedMeasurementInOther(view);
                } else {
                    decoratedMeasurement2 = mainOrientationHelper.getDecoratedMeasurement(view);
                }
                paddingLeft = contentWidth - decoratedMeasurement2;
                if (z) {
                    decoratedMeasurementInOther2 = mainOrientationHelper.getDecoratedMeasurement(view);
                } else {
                    decoratedMeasurementInOther2 = mainOrientationHelper.getDecoratedMeasurementInOther(view);
                }
                paddingTop = contentHeight - decoratedMeasurementInOther2;
            } else {
                paddingLeft = layoutManagerHelper.getPaddingLeft() + this.mX + this.mAdjuster.left;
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
            if (paddingLeft < layoutManagerHelper.getPaddingLeft() + this.mAdjuster.left) {
                paddingLeft = this.mAdjuster.left + layoutManagerHelper.getPaddingLeft();
                if (z) {
                    decoratedMeasurement3 = mainOrientationHelper.getDecoratedMeasurementInOther(view);
                } else {
                    decoratedMeasurement3 = mainOrientationHelper.getDecoratedMeasurement(view);
                }
                contentWidth = decoratedMeasurement3 + paddingLeft;
            }
            if (contentWidth > (layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingRight()) - this.mAdjuster.right) {
                contentWidth = (layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingRight()) - this.mAdjuster.right;
                paddingLeft = ((contentWidth - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) - view.getMeasuredWidth();
            }
            if (paddingTop < layoutManagerHelper.getPaddingTop() + this.mAdjuster.top) {
                paddingTop = this.mAdjuster.top + layoutManagerHelper.getPaddingTop();
                if (z) {
                    decoratedMeasurementInOther4 = mainOrientationHelper.getDecoratedMeasurement(view);
                } else {
                    decoratedMeasurementInOther4 = mainOrientationHelper.getDecoratedMeasurementInOther(view);
                }
                contentHeight = paddingTop + decoratedMeasurementInOther4;
            }
            if (contentHeight > (layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingBottom()) - this.mAdjuster.bottom) {
                contentHeight = (layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingBottom()) - this.mAdjuster.bottom;
                if (z) {
                    decoratedMeasurementInOther3 = mainOrientationHelper.getDecoratedMeasurement(view);
                } else {
                    decoratedMeasurementInOther3 = mainOrientationHelper.getDecoratedMeasurementInOther(view);
                }
                paddingTop = contentHeight - decoratedMeasurementInOther3;
            }
            layoutChildWithMargin(view, paddingLeft, paddingTop, contentWidth, contentHeight, layoutManagerHelper);
        }
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public void beforeLayout(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutManagerHelper layoutManagerHelper) {
        super.beforeLayout(recycler, state, layoutManagerHelper);
        View view = this.mFixView;
        if (view != null && layoutManagerHelper.isViewHolderUpdated(view)) {
            layoutManagerHelper.removeChildView(this.mFixView);
            layoutManagerHelper.recycleView(this.mFixView);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mFixView, null);
            this.mFixView = null;
        }
        this.mDoNormalHandle = false;
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper
    public void layoutViews(RecyclerView.Recycler recycler, RecyclerView.State state, VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper) {
        if (isOutOfRange(layoutStateWrapper.getCurrentPosition())) {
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
        layoutManagerHelper.getChildViewHolder(next).setIsRecyclable(false);
        boolean zIsPreLayout = state.isPreLayout();
        this.mDoNormalHandle = zIsPreLayout;
        if (zIsPreLayout) {
            layoutManagerHelper.addChildView(layoutStateWrapper, next);
        }
        this.mFixView = next;
        next.setClickable(true);
        doMeasureAndLayout(next, layoutManagerHelper);
        layoutChunkResult.mConsumed = 0;
        layoutChunkResult.mIgnoreConsumed = true;
        handleStateOnResult(layoutChunkResult, next);
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public void afterLayout(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3, LayoutManagerHelper layoutManagerHelper) {
        super.afterLayout(recycler, state, i, i2, i3, layoutManagerHelper);
        if (this.mPos < 0) {
            return;
        }
        if (this.mDoNormalHandle) {
            this.mFixView = null;
            return;
        }
        if (shouldBeDraw(i, i2)) {
            View view = this.mFixView;
            if (view != null) {
                if (view.getParent() == null) {
                    layoutManagerHelper.addFixedView(this.mFixView);
                    if (this.dragEnable) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mFixView, this.touchDragListener);
                    }
                    this.mFixView.setTranslationX(this.mTransitionX);
                    this.mFixView.setTranslationY(this.mTransitionY);
                    return;
                }
                layoutManagerHelper.showView(this.mFixView);
                if (this.dragEnable) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mFixView, this.touchDragListener);
                }
                layoutManagerHelper.addFixedView(this.mFixView);
                return;
            }
            View viewForPosition = recycler.getViewForPosition(this.mPos);
            this.mFixView = viewForPosition;
            layoutManagerHelper.getChildViewHolder(viewForPosition).setIsRecyclable(false);
            doMeasureAndLayout(this.mFixView, layoutManagerHelper);
            layoutManagerHelper.addFixedView(this.mFixView);
            this.mFixView.setTranslationX(this.mTransitionX);
            this.mFixView.setTranslationY(this.mTransitionY);
            if (!this.dragEnable) {
                return;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mFixView, this.touchDragListener);
        }
    }
}
