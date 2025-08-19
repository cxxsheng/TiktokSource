package X;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.graphics.ColorUtils;
import com.bytedance.android.replay.ReplayContext;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.0O8B, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O8B extends AbstractC2287641EZj implements InterfaceC2287851Ea4 {
    public boolean d;
    public boolean e;
    public final Paint f;
    public int g;
    public int h;
    public final float i;
    public long j;
    public boolean k;
    public final TimeInterpolator l;

    @Override // X.AbstractC2287641EZj, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public void setPrimaryColors(int... iArr) {
        if (!this.e && iArr.length > 1) {
            int i = iArr[0];
            this.h = i;
            this.e = true;
            if (this.k) {
                this.f.setColor(i);
            }
            this.e = false;
        }
        if (!this.d) {
            if (iArr.length > 1) {
                int i2 = iArr[1];
                this.g = i2;
                this.d = true;
                if (!this.k) {
                    this.f.setColor(i2);
                }
            } else if (iArr.length > 0) {
                int iCompositeColors = ColorUtils.compositeColors(-1711276033, iArr[0]);
                this.g = iCompositeColors;
                this.d = true;
                if (!this.k) {
                    this.f.setColor(iCompositeColors);
                }
            }
            this.d = false;
        }
    }

    public C0O8B(Context context) {
        super(context, null, 0);
        this.g = -1118482;
        this.h = -1615546;
        this.l = new AccelerateDecelerateInterpolator();
        setMinimumHeight(InterpolatorC2287511EYw.LIZJ(60.0f));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f040c95, R.attr.__res_0x7f040c96, R.attr.__res_0x7f040cc5});
        Paint paint = new Paint();
        this.f = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.b = C2287831Ea2.LIZJ;
        this.b = C2287831Ea2.LJI[typedArrayObtainStyledAttributes.getInt(1, 0)];
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            this.g = color;
            this.d = true;
            if (!this.k) {
                paint.setColor(color);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            int color2 = typedArrayObtainStyledAttributes.getColor(0, 0);
            this.h = color2;
            this.e = true;
            if (this.k) {
                paint.setColor(color2);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        this.i = InterpolatorC2287511EYw.LIZJ(4.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int width = getWidth();
        int height = getHeight();
        float fMin = Math.min(width, height);
        float f2 = this.i;
        float f3 = (fMin - (f2 * 2.0f)) / 6.0f;
        float f4 = f3 * 2.0f;
        float f5 = (width / 2.0f) - (f2 + f4);
        float f6 = height / 2.0f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        do {
            int i2 = i + 1;
            if ((jCurrentTimeMillis - this.j) - (i2 * 120) > 0) {
                f = (r2 % 750) / 750.0f;
            } else {
                f = 0.0f;
            }
            float interpolation = ((AccelerateDecelerateInterpolator) this.l).getInterpolation(f);
            canvas.save();
            float f7 = i;
            canvas.translate((f4 * f7) + f5 + (this.i * f7), f6);
            if (interpolation < 0.5d) {
                float f8 = 1.0f - ((interpolation * 2.0f) * 0.7f);
                canvas.scale(f8, f8);
            } else {
                float f9 = ((interpolation * 2.0f) * 0.7f) - 0.4f;
                canvas.scale(f9, f9);
            }
            canvas.drawCircle(0.0f, 0.0f, f3, this.f);
            canvas.restore();
            i = i2;
        } while (i < 3);
        super.dispatchDraw(canvas);
        if (this.k) {
            invalidate();
        }
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final int LJIILL(SmartRefreshLayout smartRefreshLayout, boolean z) {
        this.k = false;
        this.j = 0L;
        this.f.setColor(this.g);
        return 0;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIILIIL(RefreshLayout refreshLayout, int i, int i2) {
        if (this.k) {
            return;
        }
        invalidate();
        this.k = true;
        this.j = System.currentTimeMillis();
        this.f.setColor(this.h);
    }
}
