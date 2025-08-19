package com.bytedance.android.ec.yata.view.render.screenmanager.popup.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MaxHeightFrameLayout extends FrameLayout {
    public Integer a;

    public final void setMaxHeight(int i) {
        this.a = Integer.valueOf(i);
        requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.screenmanager.po.v.MaxHeightFrameLayout", "com_bytedance_android_ec_yata_view_render_screenmanager_popup_view_MaxHeightFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MaxHeightFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer num = this.a;
        if (num == null) {
            super.onMeasure(i, i2);
        } else if (Intrinsics.compare(View.MeasureSpec.getSize(i2), num.intValue()) > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(num.intValue(), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }
}
