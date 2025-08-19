package com.bytedance.android.live.ktv.common.view;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public final class CommomKtvButton extends TextView {
    public final int a;

    public final int getBASE_PADDING() {
        return this.a;
    }

    public final void setCorner(float f) {
        GradientDrawable gradientDrawable;
        Drawable background = getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setCornerRadius(f);
        }
    }

    public final void setBgColor(int i) {
        GradientDrawable gradientDrawable;
        Drawable background = getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setColor(i);
        }
    }

    @Override // android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.v.CommomKtvButton", "com_bytedance_android_live_ktv_common_view_CommomKtvButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CommomKtvButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int iLIZJ = C1621630sBy.LIZJ(5.0f);
        this.a = iLIZJ;
        setBackgroundResource(R.drawable.__res_0x7f086284);
        setPadding(iLIZJ * 3, iLIZJ, iLIZJ * 3, iLIZJ);
        setGravity(17);
        setTextColor(-1);
    }
}
