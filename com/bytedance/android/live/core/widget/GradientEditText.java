package com.bytedance.android.live.core.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes22.dex */
public class GradientEditText extends LiveEditText {
    private float getMaxLineRight() {
        Layout layout = getLayout();
        float fMax = 0.0f;
        if (layout == null) {
            return 0.0f;
        }
        for (int i = 0; i < layout.getLineCount(); i++) {
            fMax = Math.max(fMax, layout.getLineRight(i));
        }
        return fMax;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public GradientEditText(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        getPaint().setShader(null);
        super.setTextColor(i);
    }

    @Override // com.bytedance.android.live.core.widget.LiveEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.w.GradientEditText", "com_bytedance_android_live_core_widget_GradientEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public GradientEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new Matrix();
        LIZ(attributeSet);
    }

    public GradientEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        new Matrix();
    }
}
