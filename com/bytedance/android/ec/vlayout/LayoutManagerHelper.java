package com.bytedance.android.ec.vlayout;

import X.AbstractC619430OBe;
import X.C619560OBr;
import android.view.View;

/* loaded from: classes7.dex */
public interface LayoutManagerHelper {
    void LJIILIIL(C619560OBr c619560OBr, View view);

    void addChildView(View view, int i);

    void addFixedView(View view);

    void addOffFlowView(View view, boolean z);

    int findFirstVisibleItemPosition();

    int findLastVisibleItemPosition();

    LayoutHelper findLayoutHelperByPosition(int i);

    View findViewByPosition(int i);

    View generateLayoutView();

    View getChildAt(int i);

    int getChildCount();

    int getChildMeasureSpec(int i, int i2, boolean z);

    int getContentHeight();

    int getContentWidth();

    AbstractC619430OBe getMainOrientationHelper();

    int getOrientation();

    int getPaddingBottom();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingTop();

    int getPosition(View view);

    boolean getReverseLayout();

    AbstractC619430OBe getSecondaryOrientationHelper();

    boolean isDoLayoutRTL();

    boolean isEnableMarginOverLap();

    boolean isViewHolderUpdated(View view);

    void layoutChildWithMargins(View view, int i, int i2, int i3, int i4);

    void measureChild(View view, int i, int i2);

    void measureChildWithMargins(View view, int i, int i2);

    void recycleView(View view);

    void removeChildView(View view);

    void showView(View view);
}
