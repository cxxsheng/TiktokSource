package com.bytedance.android.ec.store.view;

import X.C0O24;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECStoreVerticalDashLine extends View {
    public final Paint a;
    public final Path b;
    public C0O24 c;
    public int d;
    public float e;
    public final float f;
    public DashPathEffect g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECStoreVerticalDashLine(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.a.setPathEffect(this.g);
        this.a.setStrokeWidth(this.e);
        this.a.setColor(this.d);
        float f = this.e / 2;
        int height = getHeight();
        this.b.reset();
        this.b.moveTo(f, 0.0f);
        this.b.lineTo(f, height);
        canvas.drawPath(this.b, this.a);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECStoreVerticalDashLine", "com_bytedance_android_ec_store_view_ECStoreVerticalDashLine_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ECStoreVerticalDashLine(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        Paint paint = new Paint();
        this.a = paint;
        this.b = new Path();
        this.c = new C0O24();
        this.d = -2130756782;
        this.e = DimensUtilKt.getDpFloat(1);
        float dpFloat = DimensUtilKt.getDpFloat(1);
        this.f = dpFloat;
        this.g = new DashPathEffect(new float[]{dpFloat, dpFloat}, 0.0f);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(this.e);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04050d});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        paint.setColor(typedArrayObtainStyledAttributes.getColor(0, -2130756782));
        typedArrayObtainStyledAttributes.recycle();
        paint.setStyle(Paint.Style.STROKE);
    }
}
