package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes30.dex */
public final class LandscapeBatteryView extends View {
    public static final float q = (float) Math.sqrt(2.0f);
    public float a;
    public float b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public float j;
    public float k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public float f6414m;
    public final Lazy n;
    public float o;
    public float p;

    private final RectF getBorderRectF() {
        return (RectF) this.i.getValue();
    }

    private final RectF getCapRectF() {
        return (RectF) this.l.getValue();
    }

    private final Bitmap getChargingBitmap() {
        return (Bitmap) this.g.getValue();
    }

    private final Matrix getChargingMatrix() {
        return (Matrix) this.h.getValue();
    }

    private final Paint getContentPaint() {
        return (Paint) this.f.getValue();
    }

    private final RectF getContentRectF() {
        return (RectF) this.n.getValue();
    }

    public final Paint getBorderPaint() {
        return (Paint) this.d.getValue();
    }

    public final Paint getCapPaint() {
        return (Paint) this.e.getValue();
    }

    public final void LIZJ() {
        int i;
        getBorderPaint().setStrokeWidth(LIZ(1.0f) * this.a);
        Paint contentPaint = getContentPaint();
        if (this.c) {
            i = -16711936;
        } else {
            i = -1;
        }
        contentPaint.setColor(i);
        contentPaint.setAlpha(255);
        Matrix chargingMatrix = getChargingMatrix();
        float fLIZ = (LIZ(12.0f) * this.a) - (LIZ(2.0f) * this.a);
        int height = getChargingBitmap().getHeight();
        float f = 2;
        chargingMatrix.setTranslate(((LIZ(20.0f) * this.a) / f) - (LIZ(3.0f) * this.a), LIZ(1.0f) * this.a);
        float f2 = fLIZ / height;
        chargingMatrix.preScale(f2, f2);
        float fLIZ2 = (LIZ(12.0f) * this.a) - (LIZ(2.0f) * this.a);
        float fLIZ3 = (LIZ(20.0f) * this.a) - (LIZ(3.0f) * this.a);
        float fLIZ4 = LIZ(0.77f) * this.a;
        float fLIZ5 = LIZ(1.0f) * this.a;
        float f3 = fLIZ4 + fLIZ3;
        getBorderRectF().set((getBorderPaint().getStrokeWidth() / f) + fLIZ4, (getBorderPaint().getStrokeWidth() / f) + fLIZ5, f3 - (getBorderPaint().getStrokeWidth() / f), (fLIZ5 + fLIZ2) - (getBorderPaint().getStrokeWidth() / f));
        float fLIZ6 = LIZ(2.5f) * this.a;
        float f4 = q;
        this.j = fLIZ6 / f4;
        this.k = (LIZ(2.5f) * this.a) / f4;
        float fLIZ7 = (LIZ(0.5f) * this.a) + f3;
        float fLIZ8 = LIZ(0.96f) * this.a;
        float fLIZ9 = LIZ(2.89f) * this.a;
        float fLIZ10 = ((LIZ(12.0f) * this.a) / f) - (fLIZ9 / f);
        this.f6414m = (((float) Math.atan((r1 / LIZ(0.5f)) / this.a)) * 180) / 3.1415927f;
        getCapRectF().set((f3 - (LIZ(0.5f) * this.a)) - fLIZ8, fLIZ10, fLIZ7 + fLIZ8, fLIZ9 + fLIZ10);
        float fLIZ11 = LIZ(2.5f) * this.a;
        float fLIZ12 = LIZ(2.27f) * this.a;
        getContentRectF().set(fLIZ12, fLIZ11, (((LIZ(17.0f) * this.a) - (LIZ(3.0f) * this.a)) * this.b) + fLIZ12, (fLIZ2 - (LIZ(3.0f) * this.a)) + fLIZ11);
        this.o = (LIZ(1.0f) * this.a) / f4;
        this.p = (LIZ(1.0f) * this.a) / f4;
    }

    public static float LIZ(float f) {
        return f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
    }

    public static int LIZIZ(int i) {
        return (int) ((i * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.lan.LandscapeBatteryView", "com_bytedance_android_livesdk_chatroom_widget_landscape_LandscapeBatteryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawRoundRect(getBorderRectF(), this.j, this.k, getBorderPaint());
        RectF capRectF = getCapRectF();
        float f = this.f6414m;
        canvas.drawArc(capRectF, -f, f * 2, false, getCapPaint());
        canvas.drawRoundRect(getContentRectF(), this.o, this.p, getContentPaint());
        if (this.c) {
            canvas.drawBitmap(getChargingBitmap(), getChargingMatrix(), null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeBatteryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1.0f;
        this.b = 1.0f;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(40));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 80));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 81));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 369));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(37));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(35));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(36));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(38));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iLIZIZ = LIZIZ(25);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 1073741824) {
                iLIZIZ = size;
            }
        } else {
            iLIZIZ = Math.min(size, iLIZIZ);
        }
        int iLIZIZ2 = LIZIZ(12);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 1073741824) {
                iLIZIZ2 = size2;
            }
        } else {
            iLIZIZ2 = Math.min(size2, iLIZIZ2);
        }
        float f = iLIZIZ;
        float f2 = iLIZIZ2;
        if (f / 20.0f < f2 / 12) {
            this.a = f / LIZ(20.0f);
            setMeasuredDimension(iLIZIZ, MathKt__MathJVMKt.roundToInt(LIZIZ(12) * this.a));
        } else {
            this.a = f2 / LIZ(12.0f);
            setMeasuredDimension(MathKt__MathJVMKt.roundToInt(LIZIZ(20) * this.a), iLIZIZ2);
        }
        LIZJ();
    }
}
