package com.bytedance.alligator.tools.now.camera.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class ScrollableLinearLayout extends LinearLayout {
    public int a;
    public Boolean b;

    public int getCanMeasureExtra() {
        return this.a;
    }

    public void setCanMeasureExtra(int i) {
        this.a = i;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ui.ScrollableLinearLayout", "com_bytedance_alligator_tools_now_camera_ui_ScrollableLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ScrollableLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = Boolean.FALSE;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        int canMeasureExtra = 0;
        int iMax = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
            canMeasureExtra += childAt.getMeasuredWidth();
            iMax = Math.max(iMax, childAt.getMeasuredHeight());
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if ((mode == Integer.MIN_VALUE || mode == 1073741824) && canMeasureExtra < getCanMeasureExtra() + size) {
            canMeasureExtra = getCanMeasureExtra() + size;
        }
        setMeasuredDimension(canMeasureExtra, LinearLayout.resolveSize(iMax, i2));
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (this.b.booleanValue()) {
            int left = ((getChildAt(getChildCount() - 1).getLeft() + getChildAt(getChildCount() - 1).getRight()) / 2) - ((getChildAt(0).getLeft() + getChildAt(0).getRight()) / 2);
            int left2 = ((getLeft() + getRight()) / 2) - ((getChildAt(0).getLeft() + getChildAt(0).getRight()) / 2);
            if (i <= left2) {
                i = left2;
            } else if (i >= left) {
                i = left;
            }
        }
        super.scrollTo(i, i2);
    }
}
