package com.bytedance.android.ec.window.base.widget;

import X.C0XNL;
import X.C346310Db8;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewOutlineProvider;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class ECWindowRoundedLinearLayout extends LinearLayout {
    public float a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECWindowRoundedLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = (this.a > 0.0f ? 1 : (this.a == 0.0f ? 0 : -1));
        super.dispatchDraw(canvas);
    }

    public final void setRadius(float f) {
        C346310Db8 c346310Db8;
        this.a = f;
        if (f > 0.0f) {
            ViewOutlineProvider outlineProvider = getOutlineProvider();
            if ((outlineProvider instanceof C346310Db8) && (c346310Db8 = (C346310Db8) outlineProvider) != null) {
                c346310Db8.LIZ = f;
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.w.ECWindowRoundedLinearLayout", "com_bytedance_android_ec_window_base_widget_ECWindowRoundedLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ECWindowRoundedLinearLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040837, R.attr.rounded_radius}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = this.a;
        int i5 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (f > 0.0f) {
            setClipToOutline(true);
            setOutlineProvider(new C346310Db8(this.a, i, i2));
        }
    }
}
