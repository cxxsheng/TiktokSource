package com.bytedance.android.live.soloktv.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SoloKtvAlignVoiceView extends View {
    public int a;
    public final int b;
    public final int c;
    public final int d;
    public float e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public float j;
    public float k;
    public Function2<? super Integer, ? super Boolean, Unit> l;

    public final void setAlignChangedCallback(Function2<? super Integer, ? super Boolean, Unit> function2) {
        this.l = function2;
    }

    public final void setCurrentAlign(int i) {
        this.a = i;
        invalidate();
    }

    public final void LIZ(MotionEvent motionEvent) {
        int x = (int) ((motionEvent.getX() - (getWidth() / 2.0f)) / this.j);
        int i = this.b;
        int i2 = -i;
        if (x >= i2 && x <= i) {
            this.a = x;
        } else if (x < i2) {
            this.a = i2;
        } else if (x > i) {
            this.a = i;
        }
        Function2<? super Integer, ? super Boolean, Unit> function2 = this.l;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(this.a), Boolean.FALSE);
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r12) {
        /*
            r11 = this;
            java.lang.String r0 = "canvas"
            r5 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.onDraw(r5)
            int r0 = r11.getMeasuredHeight()
            float r7 = (float) r0
            r4 = 1073741824(0x40000000, float:2.0)
            float r7 = r7 / r4
            r6 = 0
            int r0 = r11.getMeasuredWidth()
            float r8 = (float) r0
            android.graphics.Paint r10 = r11.f
            r9 = r7
            r5.drawLine(r6, r7, r8, r9, r10)
            int r0 = r11.a
            if (r0 <= 0) goto L7b
            int r0 = r11.getMeasuredWidth()
            float r6 = (float) r0
            float r6 = r6 / r4
            int r0 = r11.getMeasuredWidth()
            float r8 = (float) r0
            float r8 = r8 / r4
            float r1 = r11.e
            int r0 = r11.a
            float r0 = (float) r0
            float r1 = r1 * r0
            float r8 = r8 + r1
        L34:
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 <= 0) goto L3e
            android.graphics.Paint r10 = r11.g
            r9 = r7
            r5.drawLine(r6, r7, r8, r9, r10)
        L3e:
            int r0 = r11.getMeasuredWidth()
            float r3 = (float) r0
            float r3 = r3 / r4
            int r0 = r11.getMeasuredHeight()
            float r2 = (float) r0
            float r2 = r2 / r4
            int r0 = r11.c
            float r1 = (float) r0
            float r1 = r1 / r4
            android.graphics.Paint r0 = r11.h
            r5.drawCircle(r3, r2, r1, r0)
            int r0 = r11.a
            if (r0 != 0) goto L6d
            int r0 = r11.getMeasuredWidth()
            float r2 = (float) r0
            float r2 = r2 / r4
        L5d:
            int r0 = r11.getMeasuredHeight()
            float r3 = (float) r0
            float r3 = r3 / r4
            int r0 = r11.d
            float r1 = (float) r0
            float r1 = r1 / r4
            android.graphics.Paint r0 = r11.i
            r5.drawCircle(r2, r3, r1, r0)
            return
        L6d:
            int r0 = r11.getMeasuredWidth()
            float r2 = (float) r0
            float r2 = r2 / r4
            int r0 = r11.a
            float r1 = (float) r0
            float r0 = r11.j
            float r1 = r1 * r0
            float r2 = r2 + r1
            goto L5d
        L7b:
            if (r0 >= 0) goto L3e
            int r0 = r11.getMeasuredWidth()
            float r6 = (float) r0
            float r6 = r6 / r4
            float r1 = r11.e
            int r0 = r11.a
            float r0 = (float) r0
            float r1 = r1 * r0
            float r6 = r6 + r1
            int r0 = r11.getMeasuredWidth()
            float r8 = (float) r0
            float r8 = r8 / r4
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.view.SoloKtvAlignVoiceView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        Function2<? super Integer, ? super Boolean, Unit> function2;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getActionMasked());
        } else {
            numValueOf = null;
        }
        boolean z = true;
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                motionEvent.getX();
                getWidth();
                this.k = motionEvent.getX();
                LIZ(motionEvent);
            } else if (numValueOf.intValue() == 2) {
                LIZ(motionEvent);
                if (((this.a > 0 && this.k > motionEvent.getX()) || (this.a < 0 && this.k < motionEvent.getX())) && Math.abs(this.a) <= 10) {
                    z = false;
                    this.a = 0;
                    Function2<? super Integer, ? super Boolean, Unit> function22 = this.l;
                    if (function22 != null) {
                        function22.invoke(0, Boolean.TRUE);
                    }
                    invalidate();
                } else {
                    this.k = motionEvent.getX();
                    System.currentTimeMillis();
                }
            } else if ((numValueOf.intValue() == 1 || numValueOf.intValue() == 3) && (function2 = this.l) != null) {
                function2.invoke(Integer.valueOf(this.a), Boolean.TRUE);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.SoloKtvAlignVoiceView", "com_bytedance_android_live_soloktv_view_SoloKtvAlignVoiceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e = getMeasuredWidth() / (this.b * 2.0f);
        this.j = (getMeasuredWidth() - this.d) / (this.b * 2.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoloKtvAlignVoiceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 300;
        Paint paint = new Paint();
        this.f = paint;
        Paint paint2 = new Paint();
        this.g = paint2;
        Paint paint3 = new Paint();
        this.h = paint3;
        Paint paint4 = new Paint();
        this.i = paint4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040118, R.attr.__res_0x7f04011b, R.attr.__res_0x7f0401f0, R.attr.__res_0x7f0401f6, R.attr.__res_0x7f04090d, R.attr.__res_0x7f0409ff});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, (int) UtilityKotlinExtentionsKt.LJIIIZ(6));
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, (int) UtilityKotlinExtentionsKt.LJIIIZ(21));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, (int) UtilityKotlinExtentionsKt.LJIIIZ(3));
        int color = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FFFFFF"));
        int color2 = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        int color3 = typedArrayObtainStyledAttributes.getColor(5, -1);
        typedArrayObtainStyledAttributes.recycle();
        float f = dimensionPixelSize;
        paint.setStrokeWidth(f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        paint.setColor(color);
        paint2.setStrokeWidth(f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
        paint2.setColor(color2);
        paint3.setColor(color3);
        paint3.setAntiAlias(true);
        paint4.setColor(color3);
        paint4.setAntiAlias(true);
    }
}
