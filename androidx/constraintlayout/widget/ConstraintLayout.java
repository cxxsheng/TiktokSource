package androidx.constraintlayout.widget;

import X.C0XNL;
import X.C2227371Bzo;
import X.C2347981Gor;
import X.C2347991Gos;
import X.C2348001Got;
import X.C2348021Gov;
import X.C2348031Gow;
import X.C2348171GpA;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes48.dex */
public class ConstraintLayout extends ViewGroup {
    public static final String VERSION = "ConstraintLayout-1.1.3";
    public SparseArray<View> mChildrenByIds;
    public ArrayList<ConstraintHelper> mConstraintHelpers;
    public ConstraintSet mConstraintSet;
    public int mConstraintSetId;
    public HashMap<String, Integer> mDesignIds;
    public boolean mDirtyHierarchy;
    public int mLastMeasureHeight;
    public int mLastMeasureHeightMode;
    public int mLastMeasureHeightSize;
    public int mLastMeasureWidth;
    public int mLastMeasureWidthMode;
    public int mLastMeasureWidthSize;
    public C2347991Gos mLayoutWidget;
    public int mMaxHeight;
    public int mMaxWidth;
    public C2347981Gor mMetrics;
    public int mMinHeight;
    public int mMinWidth;
    public int mOptimizationLevel;
    public final ArrayList<ConstraintWidget> mVariableDimensionsWidgets;

    public boolean androidx_constraintlayout_widget_ConstraintLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return androidx_constraintlayout_widget_ConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int baselineToBaseline;
        public int bottomToBottom;
        public int bottomToTop;
        public float circleAngle;
        public int circleConstraint;
        public int circleRadius;
        public boolean constrainedHeight;
        public boolean constrainedWidth;
        public String dimensionRatio;
        public int dimensionRatioSide;
        public float dimensionRatioValue;
        public int editorAbsoluteX;
        public int editorAbsoluteY;
        public int endToEnd;
        public int endToStart;
        public int goneBottomMargin;
        public int goneEndMargin;
        public int goneLeftMargin;
        public int goneRightMargin;
        public int goneStartMargin;
        public int goneTopMargin;
        public int guideBegin;
        public int guideEnd;
        public float guidePercent;
        public boolean helped;
        public float horizontalBias;
        public int horizontalChainStyle;
        public boolean horizontalDimensionFixed;
        public float horizontalWeight;
        public boolean isGuideline;
        public boolean isHelper;
        public boolean isInPlaceholder;
        public int leftToLeft;
        public int leftToRight;
        public int matchConstraintDefaultHeight;
        public int matchConstraintDefaultWidth;
        public int matchConstraintMaxHeight;
        public int matchConstraintMaxWidth;
        public int matchConstraintMinHeight;
        public int matchConstraintMinWidth;
        public float matchConstraintPercentHeight;
        public float matchConstraintPercentWidth;
        public boolean needsBaseline;
        public int orientation;
        public int resolveGoneLeftMargin;
        public int resolveGoneRightMargin;
        public int resolvedGuideBegin;
        public int resolvedGuideEnd;
        public float resolvedGuidePercent;
        public float resolvedHorizontalBias;
        public int resolvedLeftToLeft;
        public int resolvedLeftToRight;
        public int resolvedRightToLeft;
        public int resolvedRightToRight;
        public int rightToLeft;
        public int rightToRight;
        public int startToEnd;
        public int startToStart;
        public int topToBottom;
        public int topToTop;
        public float verticalBias;
        public int verticalChainStyle;
        public boolean verticalDimensionFixed;
        public float verticalWeight;
        public ConstraintWidget widget;

        public void reset() {
            ConstraintWidget constraintWidget = this.widget;
            if (constraintWidget != null) {
                constraintWidget.LJIILJJIL();
            }
        }

        public void validate() {
            this.isGuideline = false;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.constrainedWidth) {
                this.horizontalDimensionFixed = false;
                this.matchConstraintDefaultWidth = 1;
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.constrainedHeight) {
                this.verticalDimensionFixed = false;
                this.matchConstraintDefaultHeight = 1;
            }
            if (i == 0 || i == -1) {
                this.horizontalDimensionFixed = false;
                if (i == 0 && this.matchConstraintDefaultWidth == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.constrainedWidth = true;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.verticalDimensionFixed = false;
                if (i2 == 0 && this.matchConstraintDefaultHeight == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.constrainedHeight = true;
                }
            }
            if (this.guidePercent != -1.0f || this.guideBegin != -1 || this.guideEnd != -1) {
                this.isGuideline = true;
                this.horizontalDimensionFixed = true;
                this.verticalDimensionFixed = true;
                if (!(this.widget instanceof C2348021Gov)) {
                    this.widget = new C2348021Gov();
                }
                ((C2348021Gov) this.widget).LJJIFFI(this.orientation);
            }
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.circleConstraint = -1;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = -1;
            this.goneTopMargin = -1;
            this.goneRightMargin = -1;
            this.goneBottomMargin = -1;
            this.goneStartMargin = -1;
            this.goneEndMargin = -1;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolveGoneLeftMargin = -1;
            this.resolveGoneRightMargin = -1;
            this.resolvedHorizontalBias = 0.5f;
            this.widget = new ConstraintWidget();
            this.helped = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.circleConstraint = -1;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = -1;
            this.goneTopMargin = -1;
            this.goneRightMargin = -1;
            this.goneBottomMargin = -1;
            this.goneStartMargin = -1;
            this.goneEndMargin = -1;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolveGoneLeftMargin = -1;
            this.resolveGoneRightMargin = -1;
            this.resolvedHorizontalBias = 0.5f;
            this.widget = new ConstraintWidget();
            this.helped = false;
            this.guideBegin = layoutParams.guideBegin;
            this.guideEnd = layoutParams.guideEnd;
            this.guidePercent = layoutParams.guidePercent;
            this.leftToLeft = layoutParams.leftToLeft;
            this.leftToRight = layoutParams.leftToRight;
            this.rightToLeft = layoutParams.rightToLeft;
            this.rightToRight = layoutParams.rightToRight;
            this.topToTop = layoutParams.topToTop;
            this.topToBottom = layoutParams.topToBottom;
            this.bottomToTop = layoutParams.bottomToTop;
            this.bottomToBottom = layoutParams.bottomToBottom;
            this.baselineToBaseline = layoutParams.baselineToBaseline;
            this.circleConstraint = layoutParams.circleConstraint;
            this.circleRadius = layoutParams.circleRadius;
            this.circleAngle = layoutParams.circleAngle;
            this.startToEnd = layoutParams.startToEnd;
            this.startToStart = layoutParams.startToStart;
            this.endToStart = layoutParams.endToStart;
            this.endToEnd = layoutParams.endToEnd;
            this.goneLeftMargin = layoutParams.goneLeftMargin;
            this.goneTopMargin = layoutParams.goneTopMargin;
            this.goneRightMargin = layoutParams.goneRightMargin;
            this.goneBottomMargin = layoutParams.goneBottomMargin;
            this.goneStartMargin = layoutParams.goneStartMargin;
            this.goneEndMargin = layoutParams.goneEndMargin;
            this.horizontalBias = layoutParams.horizontalBias;
            this.verticalBias = layoutParams.verticalBias;
            this.dimensionRatio = layoutParams.dimensionRatio;
            this.dimensionRatioValue = layoutParams.dimensionRatioValue;
            this.dimensionRatioSide = layoutParams.dimensionRatioSide;
            this.horizontalWeight = layoutParams.horizontalWeight;
            this.verticalWeight = layoutParams.verticalWeight;
            this.horizontalChainStyle = layoutParams.horizontalChainStyle;
            this.verticalChainStyle = layoutParams.verticalChainStyle;
            this.constrainedWidth = layoutParams.constrainedWidth;
            this.constrainedHeight = layoutParams.constrainedHeight;
            this.matchConstraintDefaultWidth = layoutParams.matchConstraintDefaultWidth;
            this.matchConstraintDefaultHeight = layoutParams.matchConstraintDefaultHeight;
            this.matchConstraintMinWidth = layoutParams.matchConstraintMinWidth;
            this.matchConstraintMaxWidth = layoutParams.matchConstraintMaxWidth;
            this.matchConstraintMinHeight = layoutParams.matchConstraintMinHeight;
            this.matchConstraintMaxHeight = layoutParams.matchConstraintMaxHeight;
            this.matchConstraintPercentWidth = layoutParams.matchConstraintPercentWidth;
            this.matchConstraintPercentHeight = layoutParams.matchConstraintPercentHeight;
            this.editorAbsoluteX = layoutParams.editorAbsoluteX;
            this.editorAbsoluteY = layoutParams.editorAbsoluteY;
            this.orientation = layoutParams.orientation;
            this.horizontalDimensionFixed = layoutParams.horizontalDimensionFixed;
            this.verticalDimensionFixed = layoutParams.verticalDimensionFixed;
            this.needsBaseline = layoutParams.needsBaseline;
            this.isGuideline = layoutParams.isGuideline;
            this.resolvedLeftToLeft = layoutParams.resolvedLeftToLeft;
            this.resolvedLeftToRight = layoutParams.resolvedLeftToRight;
            this.resolvedRightToLeft = layoutParams.resolvedRightToLeft;
            this.resolvedRightToRight = layoutParams.resolvedRightToRight;
            this.resolveGoneLeftMargin = layoutParams.resolveGoneLeftMargin;
            this.resolveGoneRightMargin = layoutParams.resolveGoneRightMargin;
            this.resolvedHorizontalBias = layoutParams.resolvedHorizontalBias;
            this.widget = layoutParams.widget;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00bd  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void resolveLayoutDirection(int r8) {
            /*
                Method dump skipped, instructions count: 257
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.resolveLayoutDirection(int):void");
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.circleConstraint = -1;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = -1;
            this.goneTopMargin = -1;
            this.goneRightMargin = -1;
            this.goneBottomMargin = -1;
            this.goneStartMargin = -1;
            this.goneEndMargin = -1;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolveGoneLeftMargin = -1;
            this.resolveGoneRightMargin = -1;
            this.resolvedHorizontalBias = 0.5f;
            this.widget = new ConstraintWidget();
            this.helped = false;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) throws NumberFormatException {
            int i;
            super(context, attributeSet);
            this.guideBegin = -1;
            this.guideEnd = -1;
            this.guidePercent = -1.0f;
            this.leftToLeft = -1;
            this.leftToRight = -1;
            this.rightToLeft = -1;
            this.rightToRight = -1;
            this.topToTop = -1;
            this.topToBottom = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.baselineToBaseline = -1;
            this.circleConstraint = -1;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
            this.goneLeftMargin = -1;
            this.goneTopMargin = -1;
            this.goneRightMargin = -1;
            this.goneBottomMargin = -1;
            this.goneStartMargin = -1;
            this.goneEndMargin = -1;
            this.horizontalBias = 0.5f;
            this.verticalBias = 0.5f;
            this.dimensionRatioSide = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.matchConstraintPercentWidth = 1.0f;
            this.matchConstraintPercentHeight = 1.0f;
            this.editorAbsoluteX = -1;
            this.editorAbsoluteY = -1;
            this.orientation = -1;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            this.resolvedLeftToLeft = -1;
            this.resolvedLeftToRight = -1;
            this.resolvedRightToLeft = -1;
            this.resolvedRightToRight = -1;
            this.resolveGoneLeftMargin = -1;
            this.resolveGoneRightMargin = -1;
            this.resolvedHorizontalBias = 0.5f;
            this.widget = new ConstraintWidget();
            this.helped = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.orientation, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, com.ss.android.ugc.aweme.R.attr.barrierDirection, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401a7, com.ss.android.ugc.aweme.R.attr.constraint_referenced_ids, com.ss.android.ugc.aweme.R.attr.__res_0x7f04031d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040426, com.ss.android.ugc.aweme.R.attr.__res_0x7f040603, com.ss.android.ugc.aweme.R.attr.__res_0x7f040613, com.ss.android.ugc.aweme.R.attr.__res_0x7f040619, com.ss.android.ugc.aweme.R.attr.__res_0x7f040622, com.ss.android.ugc.aweme.R.attr.__res_0x7f040624, com.ss.android.ugc.aweme.R.attr.__res_0x7f04063a, com.ss.android.ugc.aweme.R.attr.layout_constrainedWidth, com.ss.android.ugc.aweme.R.attr.layout_constraintBottom_toBottomOf, com.ss.android.ugc.aweme.R.attr.layout_constraintBottom_toTopOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f040667, com.ss.android.ugc.aweme.R.attr.__res_0x7f040668, com.ss.android.ugc.aweme.R.attr.layout_constraintEnd_toEndOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f04066a, com.ss.android.ugc.aweme.R.attr.layout_constraintGuide_percent, com.ss.android.ugc.aweme.R.attr.__res_0x7f04066f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040671, com.ss.android.ugc.aweme.R.attr.__res_0x7f040672, com.ss.android.ugc.aweme.R.attr.layout_constraintHorizontal_chainStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040674, com.ss.android.ugc.aweme.R.attr.layout_constraintLeft_toLeftOf, com.ss.android.ugc.aweme.R.attr.layout_constraintLeft_toRightOf, com.ss.android.ugc.aweme.R.attr.layout_constraintRight_toLeftOf, com.ss.android.ugc.aweme.R.attr.layout_constraintRight_toRightOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f04067b, com.ss.android.ugc.aweme.R.attr.layout_constraintStart_toStartOf, com.ss.android.ugc.aweme.R.attr.layout_constraintTop_toBottomOf, com.ss.android.ugc.aweme.R.attr.layout_constraintTop_toTopOf, com.ss.android.ugc.aweme.R.attr.layout_constraintVertical_bias, com.ss.android.ugc.aweme.R.attr.layout_constraintVertical_chainStyle, com.ss.android.ugc.aweme.R.attr.layout_constraintWidth_default, com.ss.android.ugc.aweme.R.attr.__res_0x7f040685, com.ss.android.ugc.aweme.R.attr.layout_constraintWidth_percent, com.ss.android.ugc.aweme.R.attr.__res_0x7f040697, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069b, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069e, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a1, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406b1, com.ss.android.ugc.aweme.R.attr.__res_0x7f040777, com.ss.android.ugc.aweme.R.attr.__res_0x7f040778, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e5, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407ea, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f040803});
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                int i3 = C2227371Bzo.LIZ.get(index);
                switch (i3) {
                    case 1:
                        this.orientation = typedArrayObtainStyledAttributes.getInt(index, this.orientation);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.circleConstraint);
                        this.circleConstraint = resourceId;
                        if (resourceId == -1) {
                            this.circleConstraint = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.circleRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.circleRadius);
                        break;
                    case 4:
                        float f = typedArrayObtainStyledAttributes.getFloat(index, this.circleAngle) % 360.0f;
                        this.circleAngle = f;
                        if (f < 0.0f) {
                            this.circleAngle = (360.0f - f) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.guideBegin = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.guideBegin);
                        break;
                    case 6:
                        this.guideEnd = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.guideEnd);
                        break;
                    case 7:
                        this.guidePercent = typedArrayObtainStyledAttributes.getFloat(index, this.guidePercent);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.leftToLeft);
                        this.leftToLeft = resourceId2;
                        if (resourceId2 == -1) {
                            this.leftToLeft = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.leftToRight);
                        this.leftToRight = resourceId3;
                        if (resourceId3 == -1) {
                            this.leftToRight = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.rightToLeft);
                        this.rightToLeft = resourceId4;
                        if (resourceId4 == -1) {
                            this.rightToLeft = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.rightToRight);
                        this.rightToRight = resourceId5;
                        if (resourceId5 == -1) {
                            this.rightToRight = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.topToTop);
                        this.topToTop = resourceId6;
                        if (resourceId6 == -1) {
                            this.topToTop = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.topToBottom);
                        this.topToBottom = resourceId7;
                        if (resourceId7 == -1) {
                            this.topToBottom = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.bottomToTop);
                        this.bottomToTop = resourceId8;
                        if (resourceId8 == -1) {
                            this.bottomToTop = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.bottomToBottom);
                        this.bottomToBottom = resourceId9;
                        if (resourceId9 == -1) {
                            this.bottomToBottom = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.baselineToBaseline);
                        this.baselineToBaseline = resourceId10;
                        if (resourceId10 == -1) {
                            this.baselineToBaseline = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.startToEnd);
                        this.startToEnd = resourceId11;
                        if (resourceId11 == -1) {
                            this.startToEnd = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.startToStart);
                        this.startToStart = resourceId12;
                        if (resourceId12 == -1) {
                            this.startToStart = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.endToStart);
                        this.endToStart = resourceId13;
                        if (resourceId13 == -1) {
                            this.endToStart = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.endToEnd);
                        this.endToEnd = resourceId14;
                        if (resourceId14 == -1) {
                            this.endToEnd = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.goneLeftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneLeftMargin);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        this.goneTopMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneTopMargin);
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        this.goneRightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneRightMargin);
                        break;
                    case 24:
                        this.goneBottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneBottomMargin);
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        this.goneStartMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneStartMargin);
                        break;
                    case 26:
                        this.goneEndMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.goneEndMargin);
                        break;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        this.constrainedWidth = typedArrayObtainStyledAttributes.getBoolean(index, this.constrainedWidth);
                        break;
                    case 28:
                        this.constrainedHeight = typedArrayObtainStyledAttributes.getBoolean(index, this.constrainedHeight);
                        break;
                    case 29:
                        this.horizontalBias = typedArrayObtainStyledAttributes.getFloat(index, this.horizontalBias);
                        break;
                    case 30:
                        this.verticalBias = typedArrayObtainStyledAttributes.getFloat(index, this.verticalBias);
                        break;
                    case 31:
                        this.matchConstraintDefaultWidth = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 32:
                        this.matchConstraintDefaultHeight = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                        try {
                            this.matchConstraintMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.matchConstraintMinWidth);
                            break;
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.matchConstraintMinWidth) == -2) {
                                this.matchConstraintMinWidth = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        try {
                            this.matchConstraintMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.matchConstraintMaxWidth);
                            break;
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.matchConstraintMaxWidth) == -2) {
                                this.matchConstraintMaxWidth = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                        this.matchConstraintPercentWidth = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.matchConstraintPercentWidth));
                        break;
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                        try {
                            this.matchConstraintMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.matchConstraintMinHeight);
                            break;
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.matchConstraintMinHeight) == -2) {
                                this.matchConstraintMinHeight = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                        try {
                            this.matchConstraintMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.matchConstraintMaxHeight);
                            break;
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.matchConstraintMaxHeight) == -2) {
                                this.matchConstraintMaxHeight = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                        this.matchConstraintPercentHeight = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.matchConstraintPercentHeight));
                        break;
                    default:
                        switch (i3) {
                            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.dimensionRatio = string;
                                this.dimensionRatioValue = Float.NaN;
                                this.dimensionRatioSide = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.dimensionRatio.indexOf(44);
                                    if (iIndexOf > 0 && iIndexOf < length - 1) {
                                        String strSubstring = this.dimensionRatio.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.dimensionRatioSide = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.dimensionRatioSide = 1;
                                        }
                                        i = iIndexOf + 1;
                                    } else {
                                        i = 0;
                                    }
                                    int iIndexOf2 = this.dimensionRatio.indexOf(58);
                                    if (iIndexOf2 >= 0 && iIndexOf2 < length - 1) {
                                        String strSubstring2 = this.dimensionRatio.substring(i, iIndexOf2);
                                        String strSubstring3 = this.dimensionRatio.substring(iIndexOf2 + 1);
                                        if (strSubstring2.length() <= 0 || strSubstring3.length() <= 0) {
                                            break;
                                        } else {
                                            try {
                                                float f2 = Float.parseFloat(strSubstring2);
                                                float f3 = Float.parseFloat(strSubstring3);
                                                if (f2 <= 0.0f || f3 <= 0.0f) {
                                                    break;
                                                } else if (this.dimensionRatioSide == 1) {
                                                    this.dimensionRatioValue = Math.abs(f3 / f2);
                                                    break;
                                                } else {
                                                    this.dimensionRatioValue = Math.abs(f2 / f3);
                                                    break;
                                                }
                                            } catch (NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    } else {
                                        String strSubstring4 = this.dimensionRatio.substring(i);
                                        if (strSubstring4.length() > 0) {
                                            this.dimensionRatioValue = Float.parseFloat(strSubstring4);
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    break;
                                }
                                break;
                            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                                this.horizontalWeight = typedArrayObtainStyledAttributes.getFloat(index, this.horizontalWeight);
                                break;
                            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                                this.verticalWeight = typedArrayObtainStyledAttributes.getFloat(index, this.verticalWeight);
                                break;
                            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                this.horizontalChainStyle = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.verticalChainStyle = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.editorAbsoluteX = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.editorAbsoluteX);
                                break;
                            case 50:
                                this.editorAbsoluteY = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.editorAbsoluteY);
                                break;
                        }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            validate();
        }
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.LJJZZIII;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    private void updateHierarchy() throws Resources.NotFoundException, NumberFormatException {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).isLayoutRequested()) {
                this.mVariableDimensionsWidgets.clear();
                setChildrenConstraints();
                return;
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    private void updatePostMeasures() {
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof Placeholder) {
                Placeholder placeholder = (Placeholder) childAt;
                if (placeholder.b != null) {
                    LayoutParams layoutParams = (LayoutParams) placeholder.getLayoutParams();
                    LayoutParams layoutParams2 = (LayoutParams) placeholder.b.getLayoutParams();
                    ConstraintWidget constraintWidget = layoutParams2.widget;
                    constraintWidget.LJJJJLL = 0;
                    layoutParams.widget.LJIL(constraintWidget.LJIIJ());
                    layoutParams.widget.LJIJ(layoutParams2.widget.LJI());
                    layoutParams2.widget.LJJJJLL = 8;
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            do {
                this.mConstraintHelpers.get(i).getClass();
                i++;
            } while (i < size);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02fd  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setChildrenConstraints() throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1161
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.setChildrenConstraints():void");
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        INVOKESPECIAL_androidx_constraintlayout_widget_ConstraintLayout_com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
    }

    public void setConstraintSet(ConstraintSet constraintSet) {
        this.mConstraintSet = constraintSet;
    }

    public void fillMetrics(C2347981Gor c2347981Gor) {
        this.mLayoutWidget.LJJLIIIJJI.getClass();
    }

    public void setOptimizationLevel(int i) {
        this.mLayoutWidget.LJJZZIII = i;
    }

    public void solveLinearSystem(String str) {
        this.mLayoutWidget.LJJIFFI();
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public View getViewById(int i) {
        return this.mChildrenByIds.get(i);
    }

    public void setMaxHeight(int i) {
        if (i == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i;
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public final ConstraintWidget getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).widget;
    }

    @Override // android.view.View
    public void setId(int i) {
        this.mChildrenByIds.remove(getId());
        super.setId(i);
        this.mChildrenByIds.put(getId(), this);
    }

    private final ConstraintWidget getTargetWidget(int i) {
        if (i == 0) {
            return this.mLayoutWidget;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.mChildrenByIds.get(i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != this && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent() == this) {
                    onViewAdded(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
            } else {
                return null;
            }
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == this) {
            return this.mLayoutWidget;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            return ((LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()).widget;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        ConstraintWidget viewWidget = getViewWidget(view);
        this.mLayoutWidget.LJJLIIIJ.remove(viewWidget);
        viewWidget.LJJIIJZLJL = null;
        this.mConstraintHelpers.remove(view);
        this.mVariableDimensionsWidgets.remove(viewWidget);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof C2348021Gov)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            C2348021Gov c2348021Gov = new C2348021Gov();
            layoutParams.widget = c2348021Gov;
            layoutParams.isGuideline = true;
            c2348021Gov.LJJIFFI(layoutParams.orientation);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.LJ();
            ((LayoutParams) view.getLayoutParams()).isHelper = true;
            if (!this.mConstraintHelpers.contains(constraintHelper)) {
                this.mConstraintHelpers.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Object tag;
        Canvas canvas2 = canvas;
        super.dispatchDraw(canvas2);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length == 4) {
                        int i2 = Integer.parseInt(strArrSplit[0]);
                        int i3 = Integer.parseInt(strArrSplit[1]);
                        int i4 = Integer.parseInt(strArrSplit[2]);
                        int i5 = (int) ((i2 / 1080.0f) * width);
                        int i6 = (int) ((i3 / 1920.0f) * height);
                        int i7 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i5;
                        float f2 = i6;
                        float f3 = i5 + ((int) ((i4 / 1080.0f) * width));
                        canvas2.drawLine(f, f2, f3, f2, paint);
                        float f4 = i6 + i7;
                        Canvas canvas3 = canvas2;
                        canvas3.drawLine(f3, f2, f3, f4, paint);
                        canvas3.drawLine(f3, f4, f, f4, paint);
                        canvas3.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas3.drawLine(f, f2, f3, f4, paint);
                        canvas2 = canvas3;
                        canvas2.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mVariableDimensionsWidgets = new ArrayList<>(100);
        this.mLayoutWidget = new C2347991Gos();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = UserPublishActiveness.INVALID_VALUE;
        this.mMaxHeight = UserPublishActiveness.INVALID_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 7;
        this.mConstraintSet = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        init(null);
    }

    private void init(AttributeSet attributeSet) {
        this.mLayoutWidget.LJJJJLI = this;
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.orientation, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, com.ss.android.ugc.aweme.R.attr.barrierDirection, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401a7, com.ss.android.ugc.aweme.R.attr.constraint_referenced_ids, com.ss.android.ugc.aweme.R.attr.__res_0x7f04031d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040426, com.ss.android.ugc.aweme.R.attr.__res_0x7f040603, com.ss.android.ugc.aweme.R.attr.__res_0x7f040613, com.ss.android.ugc.aweme.R.attr.__res_0x7f040619, com.ss.android.ugc.aweme.R.attr.__res_0x7f040622, com.ss.android.ugc.aweme.R.attr.__res_0x7f040624, com.ss.android.ugc.aweme.R.attr.__res_0x7f04063a, com.ss.android.ugc.aweme.R.attr.layout_constrainedWidth, com.ss.android.ugc.aweme.R.attr.layout_constraintBottom_toBottomOf, com.ss.android.ugc.aweme.R.attr.layout_constraintBottom_toTopOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f040667, com.ss.android.ugc.aweme.R.attr.__res_0x7f040668, com.ss.android.ugc.aweme.R.attr.layout_constraintEnd_toEndOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f04066a, com.ss.android.ugc.aweme.R.attr.layout_constraintGuide_percent, com.ss.android.ugc.aweme.R.attr.__res_0x7f04066f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040671, com.ss.android.ugc.aweme.R.attr.__res_0x7f040672, com.ss.android.ugc.aweme.R.attr.layout_constraintHorizontal_chainStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040674, com.ss.android.ugc.aweme.R.attr.layout_constraintLeft_toLeftOf, com.ss.android.ugc.aweme.R.attr.layout_constraintLeft_toRightOf, com.ss.android.ugc.aweme.R.attr.layout_constraintRight_toLeftOf, com.ss.android.ugc.aweme.R.attr.layout_constraintRight_toRightOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f04067b, com.ss.android.ugc.aweme.R.attr.layout_constraintStart_toStartOf, com.ss.android.ugc.aweme.R.attr.layout_constraintTop_toBottomOf, com.ss.android.ugc.aweme.R.attr.layout_constraintTop_toTopOf, com.ss.android.ugc.aweme.R.attr.layout_constraintVertical_bias, com.ss.android.ugc.aweme.R.attr.layout_constraintVertical_chainStyle, com.ss.android.ugc.aweme.R.attr.layout_constraintWidth_default, com.ss.android.ugc.aweme.R.attr.__res_0x7f040685, com.ss.android.ugc.aweme.R.attr.layout_constraintWidth_percent, com.ss.android.ugc.aweme.R.attr.__res_0x7f040697, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069b, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069e, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a1, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406b1, com.ss.android.ugc.aweme.R.attr.__res_0x7f040777, com.ss.android.ugc.aweme.R.attr.__res_0x7f040778, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e5, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407ea, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f040803});
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 3) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == 4) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == 1) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == 2) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == 59) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == 9) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.mConstraintSet = constraintSet;
                        constraintSet.LJIIJJI(resourceId, getContext());
                    } catch (Resources.NotFoundException unused) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.LJJZZIII = this.mOptimizationLevel;
    }

    public static void INVOKESPECIAL_androidx_constraintlayout_widget_ConstraintLayout_com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(ViewGroup viewGroup, View view) {
        RemoveViewLancet.addHookInfoIfEnabled(viewGroup, view);
        super.removeView(view);
    }

    public Object getDesignInformation(int i, Object obj) {
        HashMap<String, Integer> map;
        if (i == 0 && (obj instanceof String) && (map = this.mDesignIds) != null && map.containsKey(obj)) {
            return this.mDesignIds.get(obj);
        }
        return null;
    }

    public static boolean androidx_constraintlayout_widget_ConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ConstraintLayout constraintLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(constraintLayout.androidx_constraintlayout_widget_ConstraintLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, constraintLayout);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mVariableDimensionsWidgets = new ArrayList<>(100);
        this.mLayoutWidget = new C2347991Gos();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = UserPublishActiveness.INVALID_VALUE;
        this.mMaxHeight = UserPublishActiveness.INVALID_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 7;
        this.mConstraintSet = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        init(attributeSet);
    }

    private void internalMeasureChildren(int i, int i2) {
        boolean z;
        int childMeasureSpec;
        int childMeasureSpec2;
        int baseline;
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                ConstraintWidget constraintWidget = layoutParams.widget;
                if (!layoutParams.isGuideline && !layoutParams.isHelper) {
                    constraintWidget.LJJJJLL = childAt.getVisibility();
                    int measuredWidth = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                    int measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                    boolean z2 = true;
                    if (!layoutParams.horizontalDimensionFixed && !layoutParams.verticalDimensionFixed && layoutParams.matchConstraintDefaultWidth != 1 && measuredWidth != -1 && layoutParams.matchConstraintDefaultHeight != 1 && measuredHeight != -1) {
                        z = false;
                        z2 = false;
                    } else {
                        if (measuredWidth == 0) {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, -2);
                            z = true;
                        } else if (measuredWidth == -1) {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, -1);
                            z = false;
                        } else {
                            if (measuredWidth == -2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, measuredWidth);
                        }
                        if (measuredHeight == 0) {
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
                        } else if (measuredHeight == -1) {
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingTop, -1);
                            z2 = false;
                        } else {
                            if (measuredHeight != -2) {
                                z2 = false;
                            }
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingTop, measuredHeight);
                        }
                        childAt.measure(childMeasureSpec, childMeasureSpec2);
                        measuredWidth = childAt.getMeasuredWidth();
                        measuredHeight = childAt.getMeasuredHeight();
                    }
                    constraintWidget.LJIL(measuredWidth);
                    constraintWidget.LJIJ(measuredHeight);
                    if (z) {
                        constraintWidget.LJJJJIZL = measuredWidth;
                    }
                    if (z2) {
                        constraintWidget.LJJJJJ = measuredHeight;
                    }
                    if (layoutParams.needsBaseline && (baseline = childAt.getBaseline()) != -1) {
                        constraintWidget.LJJJIL = baseline;
                    }
                }
            }
        }
    }

    private void setSelfDimensionBehaviour(int i, int i2) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        getLayoutParams();
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    dimensionBehaviour = dimensionBehaviour2;
                } else {
                    size = Math.min(this.mMaxWidth, size) - paddingLeft;
                    dimensionBehaviour = dimensionBehaviour2;
                }
            } else {
                dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            }
            size = 0;
        } else {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 0) {
                if (mode2 == 1073741824) {
                    size2 = Math.min(this.mMaxHeight, size2) - paddingTop;
                }
            } else {
                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            }
            size2 = 0;
        } else {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        C2347991Gos c2347991Gos = this.mLayoutWidget;
        c2347991Gos.LJJJJ = 0;
        c2347991Gos.LJJJJI = 0;
        c2347991Gos.LJIJI(dimensionBehaviour);
        this.mLayoutWidget.LJIL(size);
        this.mLayoutWidget.LJIJJLI(dimensionBehaviour2);
        this.mLayoutWidget.LJIJ(size2);
        C2347991Gos c2347991Gos2 = this.mLayoutWidget;
        int paddingLeft2 = (this.mMinWidth - getPaddingLeft()) - getPaddingRight();
        if (paddingLeft2 < 0) {
            c2347991Gos2.LJJJJ = 0;
        } else {
            c2347991Gos2.LJJJJ = paddingLeft2;
        }
        C2347991Gos c2347991Gos3 = this.mLayoutWidget;
        int paddingTop2 = (this.mMinHeight - getPaddingTop()) - getPaddingBottom();
        if (paddingTop2 < 0) {
            c2347991Gos3.LJJJJI = 0;
        } else {
            c2347991Gos3.LJJJJI = paddingTop2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00da A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void internalMeasureDimensions(int r25, int r26) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.internalMeasureDimensions(int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        boolean z;
        boolean z2;
        boolean z3;
        int iCombineMeasuredStates;
        boolean z4;
        char c;
        boolean z5;
        boolean z6;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int baseline;
        int i3;
        int i4;
        boolean z7;
        boolean z8;
        boolean z9;
        C2348171GpA c2348171GpA;
        C2348171GpA c2348171GpA2;
        System.currentTimeMillis();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        C2347991Gos c2347991Gos = this.mLayoutWidget;
        c2347991Gos.LJJIJIIJIL = paddingLeft;
        c2347991Gos.LJJIJIL = paddingTop;
        int i5 = this.mMaxWidth;
        int[] iArr = c2347991Gos.LJIILLIIL;
        iArr[0] = i5;
        iArr[1] = this.mMaxHeight;
        if (getLayoutDirection() == 1) {
            z = true;
        } else {
            z = false;
        }
        c2347991Gos.LJJLIIIJILLIZJL = z;
        setSelfDimensionBehaviour(i, i2);
        int iLJIIJ = this.mLayoutWidget.LJIIJ();
        int iLJI = this.mLayoutWidget.LJI();
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            updateHierarchy();
            z2 = true;
        } else {
            z2 = false;
        }
        if ((this.mOptimizationLevel & 8) == 8) {
            z3 = true;
            C2347991Gos c2347991Gos2 = this.mLayoutWidget;
            int size3 = c2347991Gos2.LJJLIIIJ.size();
            c2347991Gos2.LJIILL();
            for (int i6 = 0; i6 < size3; i6++) {
                c2347991Gos2.LJJLIIIJ.get(i6).LJIILL();
            }
            c2347991Gos2.LIZJ(c2347991Gos2.LJJZZIII);
            C2347991Gos c2347991Gos3 = this.mLayoutWidget;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = c2347991Gos3.LJJIIJ[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour != dimensionBehaviour2 && (c2348171GpA2 = c2347991Gos3.LIZJ) != null) {
                c2348171GpA2.LJI(iLJIIJ);
            }
            if (c2347991Gos3.LJJIIJ[1] != dimensionBehaviour2 && (c2348171GpA = c2347991Gos3.LIZLLL) != null) {
                c2348171GpA.LJI(iLJI);
            }
            internalMeasureDimensions(i, i2);
        } else {
            z3 = false;
            internalMeasureChildren(i, i2);
        }
        updatePostMeasures();
        if (getChildCount() > 0 && z2) {
            C2347991Gos c2347991Gos4 = this.mLayoutWidget;
            if ((c2347991Gos4.LJJZZIII & 32) != 32) {
                ((ArrayList) c2347991Gos4.LJJLIL).clear();
                ((ArrayList) c2347991Gos4.LJJLIL).add(0, new C2348031Gow(c2347991Gos4.LJJLIIIJ));
            } else {
                c2347991Gos4.LJL = true;
                c2347991Gos4.LJJLJ = false;
                c2347991Gos4.LJJLJLI = false;
                c2347991Gos4.LJJLL = false;
                ArrayList<ConstraintWidget> arrayList = c2347991Gos4.LJJLIIIJ;
                List<C2348031Gow> list = c2347991Gos4.LJJLIL;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = c2347991Gos4.LJJIIJ;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour3 == dimensionBehaviour4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (dimensionBehaviourArr[1] == dimensionBehaviour4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (!z7 && !z8) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                ArrayList arrayList2 = (ArrayList) list;
                arrayList2.clear();
                Iterator<ConstraintWidget> it = arrayList.iterator();
                while (it.hasNext()) {
                    ConstraintWidget next = it.next();
                    next.LJIILL = null;
                    next.LJJJLL = false;
                    next.LJIILL();
                }
                Iterator<ConstraintWidget> it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ConstraintWidget next2 = it2.next();
                        if (next2.LJIILL == null) {
                            C2348031Gow c2348031Gow = new C2348031Gow(new ArrayList(), 0);
                            arrayList2.add(c2348031Gow);
                            if (!C2348001Got.LJFF(next2, c2348031Gow, arrayList2, z9)) {
                                ((ArrayList) c2347991Gos4.LJJLIL).clear();
                                ((ArrayList) c2347991Gos4.LJJLIL).add(0, new C2348031Gow(c2347991Gos4.LJJLIIIJ));
                                c2347991Gos4.LJL = false;
                                break;
                            }
                        }
                    } else {
                        int i7 = 0;
                        Iterator it3 = arrayList2.iterator();
                        int iMax = 0;
                        int iMax2 = 0;
                        while (it3.hasNext()) {
                            C2348031Gow c2348031Gow2 = (C2348031Gow) it3.next();
                            iMax = Math.max(iMax, C2348001Got.LIZ(c2348031Gow2, i7));
                            iMax2 = Math.max(iMax2, C2348001Got.LIZ(c2348031Gow2, 1));
                            i7 = 0;
                        }
                        if (z7) {
                            c2347991Gos4.LJIJI(ConstraintWidget.DimensionBehaviour.FIXED);
                            c2347991Gos4.LJIL(iMax);
                            c2347991Gos4.LJJLJ = true;
                            c2347991Gos4.LJJLJLI = true;
                            c2347991Gos4.LJJZ = iMax;
                        }
                        if (z8) {
                            c2347991Gos4.LJIJJLI(ConstraintWidget.DimensionBehaviour.FIXED);
                            c2347991Gos4.LJIJ(iMax2);
                            c2347991Gos4.LJJLJ = true;
                            c2347991Gos4.LJJLL = true;
                            c2347991Gos4.LJJZZI = iMax2;
                        }
                        C2348001Got.LJ(i7, c2347991Gos4.LJIIJ(), arrayList2);
                        C2348001Got.LJ(1, c2347991Gos4.LJI(), arrayList2);
                    }
                }
            }
        }
        C2347991Gos c2347991Gos5 = this.mLayoutWidget;
        if (c2347991Gos5.LJJLJ) {
            if (c2347991Gos5.LJJLJLI && mode == Integer.MIN_VALUE) {
                int i8 = c2347991Gos5.LJJZ;
                if (i8 < size) {
                    c2347991Gos5.LJIL(i8);
                }
                this.mLayoutWidget.LJIJI(ConstraintWidget.DimensionBehaviour.FIXED);
            }
            C2347991Gos c2347991Gos6 = this.mLayoutWidget;
            if (c2347991Gos6.LJJLL && mode2 == Integer.MIN_VALUE) {
                int i9 = c2347991Gos6.LJJZZI;
                if (i9 < size2) {
                    c2347991Gos6.LJIJ(i9);
                }
                this.mLayoutWidget.LJIJJLI(ConstraintWidget.DimensionBehaviour.FIXED);
            }
        }
        int i10 = 1073741824;
        if ((this.mOptimizationLevel & 32) == 32) {
            int iLJIIJ2 = this.mLayoutWidget.LJIIJ();
            int iLJI2 = this.mLayoutWidget.LJI();
            if (this.mLastMeasureWidth != iLJIIJ2 && mode == 1073741824) {
                C2348001Got.LJ(0, iLJIIJ2, this.mLayoutWidget.LJJLIL);
            }
            if (this.mLastMeasureHeight != iLJI2 && mode2 == 1073741824) {
                C2348001Got.LJ(1, iLJI2, this.mLayoutWidget.LJJLIL);
            }
            C2347991Gos c2347991Gos7 = this.mLayoutWidget;
            if (c2347991Gos7.LJJLJLI && c2347991Gos7.LJJZ > size) {
                C2348001Got.LJ(0, size, c2347991Gos7.LJJLIL);
            }
            C2347991Gos c2347991Gos8 = this.mLayoutWidget;
            if (c2347991Gos8.LJJLL && c2347991Gos8.LJJZZI > size2) {
                C2348001Got.LJ(1, size2, c2347991Gos8.LJJLIL);
            }
        }
        if (getChildCount() > 0) {
            solveLinearSystem("First pass");
        }
        int size4 = this.mVariableDimensionsWidgets.size();
        int paddingBottom = paddingTop + getPaddingBottom();
        int paddingRight = paddingLeft + getPaddingRight();
        if (size4 > 0) {
            C2347991Gos c2347991Gos9 = this.mLayoutWidget;
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = c2347991Gos9.LJJIIJ;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr2[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour5 == dimensionBehaviour6) {
                c = 1;
                z4 = true;
            } else {
                z4 = false;
                c = 1;
            }
            if (dimensionBehaviourArr2[c] == dimensionBehaviour6) {
                z5 = true;
            } else {
                z5 = false;
            }
            int iMax3 = Math.max(c2347991Gos9.LJIIJ(), this.mMinWidth);
            int iMax4 = Math.max(this.mLayoutWidget.LJI(), this.mMinHeight);
            int i11 = 0;
            boolean z10 = false;
            iCombineMeasuredStates = 0;
            do {
                ConstraintWidget constraintWidget = this.mVariableDimensionsWidgets.get(i11);
                View view = (View) constraintWidget.LJJJJLI;
                if (view != null) {
                    LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                    if (!layoutParams.isHelper && !layoutParams.isGuideline && view.getVisibility() != 8 && (!z3 || !constraintWidget.LJIIIZ().LIZLLL() || !constraintWidget.LJIIIIZZ().LIZLLL())) {
                        int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                        if (i12 == -2 && layoutParams.horizontalDimensionFixed) {
                            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingRight, i12);
                        } else {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.LJIIJ(), i10);
                        }
                        int i13 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                        if (i13 == -2 && layoutParams.verticalDimensionFixed) {
                            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingBottom, i13);
                        } else {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.LJI(), 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth = view.getMeasuredWidth();
                        int measuredHeight = view.getMeasuredHeight();
                        if (measuredWidth != constraintWidget.LJIIJ()) {
                            constraintWidget.LJIL(measuredWidth);
                            if (z3) {
                                constraintWidget.LJIIIZ().LJI(measuredWidth);
                            }
                            if (z4 && (i4 = constraintWidget.LJJIJIIJIL + constraintWidget.LJJIIZ) > iMax3) {
                                iMax3 = Math.max(iMax3, i4 + constraintWidget.LJFF(ConstraintAnchor.Type.RIGHT).LIZIZ());
                            }
                            z10 = true;
                        }
                        if (measuredHeight != constraintWidget.LJI()) {
                            constraintWidget.LJIJ(measuredHeight);
                            if (z3) {
                                constraintWidget.LJIIIIZZ().LJI(measuredHeight);
                            }
                            if (z5 && (i3 = constraintWidget.LJJIJIL + constraintWidget.LJJIIZI) > iMax4) {
                                iMax4 = Math.max(iMax4, i3 + constraintWidget.LJFF(ConstraintAnchor.Type.BOTTOM).LIZIZ());
                            }
                            z10 = true;
                        }
                        if (layoutParams.needsBaseline && (baseline = view.getBaseline()) != -1 && baseline != constraintWidget.LJJJIL) {
                            constraintWidget.LJJJIL = baseline;
                            z10 = true;
                        }
                        iCombineMeasuredStates = ViewGroup.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    }
                }
                i11++;
                i10 = 1073741824;
            } while (i11 < size4);
            if (z10) {
                this.mLayoutWidget.LJIL(iLJIIJ);
                this.mLayoutWidget.LJIJ(iLJI);
                if (z3) {
                    this.mLayoutWidget.LJJIIJZLJL();
                }
                solveLinearSystem("2nd pass");
                if (this.mLayoutWidget.LJIIJ() < iMax3) {
                    this.mLayoutWidget.LJIL(iMax3);
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (this.mLayoutWidget.LJI() < iMax4) {
                    this.mLayoutWidget.LJIJ(iMax4);
                } else if (z6) {
                }
                solveLinearSystem("3rd pass");
            }
            int i14 = 0;
            do {
                ConstraintWidget constraintWidget2 = this.mVariableDimensionsWidgets.get(i14);
                View view2 = (View) constraintWidget2.LJJJJLI;
                if (view2 != null && ((view2.getMeasuredWidth() != constraintWidget2.LJIIJ() || view2.getMeasuredHeight() != constraintWidget2.LJI()) && constraintWidget2.LJJJJLL != 8)) {
                    view2.measure(View.MeasureSpec.makeMeasureSpec(constraintWidget2.LJIIJ(), 1073741824), View.MeasureSpec.makeMeasureSpec(constraintWidget2.LJI(), 1073741824));
                }
                i14++;
            } while (i14 < size4);
        } else {
            iCombineMeasuredStates = 0;
        }
        int iLJIIJ3 = this.mLayoutWidget.LJIIJ() + paddingRight;
        int iLJI3 = this.mLayoutWidget.LJI() + paddingBottom;
        int iResolveSizeAndState = ViewGroup.resolveSizeAndState(iLJIIJ3, i, iCombineMeasuredStates);
        int iResolveSizeAndState2 = ViewGroup.resolveSizeAndState(iLJI3, i2, iCombineMeasuredStates << 16);
        int i15 = iResolveSizeAndState & ViewCompat.MEASURED_SIZE_MASK;
        int i16 = iResolveSizeAndState2 & ViewCompat.MEASURED_SIZE_MASK;
        int iMin = Math.min(this.mMaxWidth, i15);
        int iMin2 = Math.min(this.mMaxHeight, i16);
        C2347991Gos c2347991Gos10 = this.mLayoutWidget;
        if (c2347991Gos10.LJLI) {
            iMin |= ViewCompat.MEASURED_STATE_TOO_SMALL;
        }
        if (c2347991Gos10.LJLIIIL) {
            iMin2 |= ViewCompat.MEASURED_STATE_TOO_SMALL;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
    }

    public void setDesignInformation(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.mDesignIds.put(strSubstring, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mVariableDimensionsWidgets = new ArrayList<>(100);
        this.mLayoutWidget = new C2347991Gos();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = UserPublishActiveness.INVALID_VALUE;
        this.mMaxHeight = UserPublishActiveness.INVALID_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 7;
        this.mConstraintSet = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        init(attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.widget;
            if ((childAt.getVisibility() != 8 || layoutParams.isGuideline || layoutParams.isHelper || zIsInEditMode) && !layoutParams.isInPlaceholder) {
                int i7 = constraintWidget.LJJIL + constraintWidget.LJJJ;
                int i8 = constraintWidget.LJJIZ + constraintWidget.LJJJI;
                int iLJIIJ = constraintWidget.LJIIJ() + i7;
                int iLJI = constraintWidget.LJI() + i8;
                childAt.layout(i7, i8, iLJIIJ, iLJI);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(i7, i8, iLJIIJ, iLJI);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            do {
                this.mConstraintHelpers.get(i5).LIZJ();
                i5++;
            } while (i5 < size);
        }
    }
}
