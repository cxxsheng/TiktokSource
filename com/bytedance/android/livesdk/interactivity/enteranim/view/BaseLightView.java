package com.bytedance.android.livesdk.interactivity.enteranim.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes14.dex */
public class BaseLightView extends View {
    public boolean a;
    public Matrix b;
    public float c;
    public Shader d;
    public Shader e;
    public ComposeShader f;
    public Matrix g;
    public Paint h;
    public Paint i;
    public Canvas j;
    public RectF k;
    public Bitmap l;

    /* renamed from: m, reason: collision with root package name */
    public float f6615m;
    public float n;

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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.v.BaseLightView", "com_bytedance_android_livesdk_interactivity_enteranim_view_BaseLightView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.a) {
            this.j.drawPaint(this.i);
            float f = this.c - 30.0f;
            this.c = f;
            this.b.setTranslate(f, 0.0f);
            this.e.setLocalMatrix(this.b);
            ComposeShader composeShader = new ComposeShader(this.d, this.e, PorterDuff.Mode.DST_ATOP);
            this.f = composeShader;
            composeShader.setLocalMatrix(this.g);
            this.h.setShader(this.f);
            this.j.drawRoundRect(this.k, 10.0f, 10.0f, this.h);
            this.h.setAlpha(128);
            canvas.drawBitmap(this.l, 0.0f, 0.0f, this.h);
            float f2 = this.c;
            float f3 = (-this.f6615m) / 2.0f;
            if (f2 <= f3) {
                this.a = false;
            }
            if (f2 > f3) {
                postInvalidateDelayed(20L);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f6615m = View.MeasureSpec.getSize(i);
        this.n = View.MeasureSpec.getSize(i2);
    }

    public BaseLightView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint();
        this.h = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.i = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.b = new Matrix();
        Matrix matrix = new Matrix();
        this.g = matrix;
        matrix.setTranslate(1.0f, 0.0f);
        this.f6615m = getWidth();
        this.n = getHeight();
        this.k = new RectF(0.0f, 0.0f, this.f6615m, this.n);
    }
}
