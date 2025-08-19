package com.bytedance.android.gamecp.common.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RoundRectLayoutForConstraint extends ConstraintLayout {
    public final Path a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundRectLayoutForConstraint(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Path();
        new Paint(1);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ui.RoundRectLayoutForConstraint", "com_bytedance_android_gamecp_common_ui_RoundRectLayoutForConstraint_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.b;
        float f2 = this.c;
        float f3 = this.e;
        float f4 = this.d;
        this.a.addRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CW);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundRectLayoutForConstraint(Context context, AttributeSet attributeSet) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04081c, R.attr.__res_0x7f040830, R.attr.__res_0x7f040af8, R.attr.__res_0x7f040b11, R.attr.__res_0x7f040b2d, R.attr.__res_0x7f040b2e});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(5, this.f);
        this.f = dimension;
        this.b = typedArrayObtainStyledAttributes.getDimension(1, this.b);
        this.c = typedArrayObtainStyledAttributes.getDimension(3, this.c);
        this.e = typedArrayObtainStyledAttributes.getDimension(2, this.e);
        this.d = typedArrayObtainStyledAttributes.getDimension(0, this.d);
        if (dimension != 0.0f) {
            this.b = dimension;
            this.c = dimension;
            this.e = dimension;
            this.d = dimension;
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
