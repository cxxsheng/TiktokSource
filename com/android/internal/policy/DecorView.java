package com.android.internal.policy;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* loaded from: classes52.dex */
public class DecorView extends FrameLayout {
    public boolean com_android_internal_policy_DecorView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_android_internal_policy_DecorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public DecorView(Context context) {
        super(context);
    }

    public DecorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_android_internal_policy_DecorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DecorView decorView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(decorView.com_android_internal_policy_DecorView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, decorView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DecorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public DecorView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
