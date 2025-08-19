package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.TextViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AutoSizeTextView extends AppCompatTextView {
    public float a;
    public int b;

    public final void setBaseTextSize(float f) {
        this.a = f;
    }

    public final void setViewMaxWidth(int i) {
        this.b = i;
    }

    public /* synthetic */ AutoSizeTextView(Context context) {
        this(context, null, 0);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.AutoSizeTextView", "com_bytedance_android_ec_core_widget_AutoSizeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        if (this.b > 0 && TextViewCompat.getAutoSizeTextType(this) != 1) {
            int mode = View.MeasureSpec.getMode(i);
            int i3 = this.b;
            int size2 = UserPublishActiveness.INVALID_VALUE;
            if (mode == 0) {
                size = UserPublishActiveness.INVALID_VALUE;
            } else {
                size = View.MeasureSpec.getSize(i);
            }
            int iMin = Math.min(i3, size);
            if (View.MeasureSpec.getMode(i2) != 0) {
                size2 = View.MeasureSpec.getSize(i2);
            }
            float dp = this.a;
            setTextSize(0, dp);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), i2);
            while (true) {
                if ((getMeasuredHeight() > size2 || getMeasuredWidth() > iMin) && dp > 0.0f) {
                    dp -= DimensUtilKt.getDp(1);
                    setTextSize(0, dp);
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), i2);
                } else {
                    return;
                }
            }
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoSizeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
