package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Random;

/* renamed from: X.048U, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C048U extends View {
    public static int[] l;
    public int a;
    public float b;
    public float c;
    public int d;
    public float e;
    public final int f;
    public float g;
    public final RectF h;
    public final Paint i;
    public int[] j;
    public boolean k;

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k = false;
    }

    public void setWaveLineRadius(float f) {
        this.c = f;
    }

    public void setWavePerLineWidth(float f) {
        this.b = f;
    }

    public void setWaveLineColor(int i) {
        this.d = i;
        this.i.setColor(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECLiveExplainWaveView", "com_bytedance_android_ec_core_widget_ECLiveExplainWaveView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C048U(Context context) {
        super(context);
        this.a = 4;
        this.b = 10.0f;
        this.c = 5.0f;
        this.d = -65536;
        this.f = 20;
        this.h = new RectF();
        Paint paint = new Paint();
        this.i = paint;
        this.j = null;
        this.k = false;
        this.a = 4;
        this.b = UIUtils.dip2Px(context, 2.0f);
        this.c = UIUtils.dip2Px(context, 2.0f);
        this.d = -65536;
        this.j = new int[this.a];
        paint.setAntiAlias(true);
        paint.setColor(this.d);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        super.onDraw(canvas);
        if (this.a > 0 && this.b > 0.0f && this.e > 0.0f) {
            int measuredHeight = getMeasuredHeight();
            for (int i2 = 0; i2 < this.a; i2++) {
                if (i2 > 0) {
                    f = this.e * i2;
                } else {
                    f = 0.0f;
                }
                float f2 = (i2 * this.b) + f;
                int i3 = this.j[i2];
                this.h.set(f2, measuredHeight - Math.abs(i3), this.b + f2, measuredHeight);
                RectF rectF = this.h;
                float f3 = this.c;
                canvas.drawRoundRect(rectF, f3, f3, this.i);
                if (i3 >= 0) {
                    i = (int) (i3 + this.g);
                    if (i >= measuredHeight) {
                        i = -measuredHeight;
                    }
                } else {
                    i = (int) (i3 + this.g);
                    if (i >= 0) {
                        i = 0;
                    }
                }
                this.j[i2] = i;
            }
            if (this.k) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i3 = this.a;
        if (i3 > 0) {
            float f = this.b;
            if (f > 0.0f) {
                this.e = ((measuredWidth - (i3 * f)) * 1.0f) / (i3 - 1);
                int[] iArr = l;
                if (iArr == null) {
                    if (i3 == 4) {
                        float f2 = measuredHeight;
                        l = new int[]{(int) (0.8f * f2), (int) (0.3f * f2), (int) (0.6f * f2), (int) (f2 * 0.4f)};
                    } else {
                        l = new int[i3];
                        Random random = new Random();
                        int i4 = 0;
                        do {
                            l[i4] = random.nextInt(measuredHeight);
                            i4++;
                        } while (i4 < i3);
                    }
                    iArr = l;
                }
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    this.j[i5] = iArr[i5];
                }
                this.g = (measuredHeight * 1.0f) / this.f;
            }
        }
    }
}
