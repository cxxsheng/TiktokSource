package com.bytedance.android.live.ktv.common.adjust.view;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ToneProcessView extends View {
    public final Paint a;
    public final Paint b;
    public final float c;
    public final int d;
    public int e;
    public final int f;
    public final float g;
    public final float h;
    public final RectF i;
    public int j;

    public final void setHighLightColor(int i) {
        this.a.setColor(i);
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.adj1.v.ToneProcessView", "com_bytedance_android_live_ktv_common_adjust_view_ToneProcessView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int width = getWidth();
        int i = this.f;
        this.e = (width - (this.d * i)) / (i - 1);
        int i2 = 1;
        if (1 > i) {
            return;
        }
        while (true) {
            float f = i2 - 1;
            int i3 = this.d;
            float f2 = (this.e + i3) * f;
            RectF rectF = this.i;
            rectF.left = f2;
            rectF.right = f2 + i3;
            rectF.top = (getHeight() - this.c) - (f * this.h);
            this.i.bottom = getHeight();
            if (i2 == this.j) {
                RectF rectF2 = this.i;
                float f3 = this.g;
                canvas.drawRoundRect(rectF2, f3, f3, this.a);
            } else {
                RectF rectF3 = this.i;
                float f4 = this.g;
                canvas.drawRoundRect(rectF3, f4, f4, this.b);
            }
            if (i2 != i) {
                i2++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToneProcessView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setDither(true);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.a = paint;
        Paint paint2 = new Paint();
        paint2.setDither(true);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        this.b = paint2;
        this.i = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0401a4, R.attr.__res_0x7f04064b, R.attr.__res_0x7f0408e7, R.attr.__res_0x7f040914, R.attr.__res_0x7f04095b, R.attr.__res_0x7f040d16, R.attr.__res_0x7f040dfc, R.attr.__res_0x7f040dfd});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        paint.setColor(typedArrayObtainStyledAttributes.getColor(1, C1621630sBy.LJ(R.color.__res_0x7f062049)));
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#898A8F")));
        int integer = typedArrayObtainStyledAttributes.getInteger(7, 9);
        this.f = integer;
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, C1621630sBy.LIZJ(3.0f));
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, C1621630sBy.LIZJ(22.0f));
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, C1621630sBy.LIZJ(3.0f));
        this.c = dimensionPixelSize;
        float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, C1621630sBy.LIZJ(18.0f));
        typedArrayObtainStyledAttributes.recycle();
        this.j = (integer / 2) + 1;
        this.h = (dimensionPixelSize2 - dimensionPixelSize) / (integer - 1);
    }
}
