package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0Sav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C728380Sav extends FrameLayout implements C0SXG {
    public int A;
    public int B;
    public C728730SbU C;
    public boolean D;
    public final int a;
    public RectF b;
    public int c;
    public int d;
    public final Paint e;
    public final DashPathEffect f;
    public final float g;
    public final float h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2211m;
    public boolean n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2212t;
    public boolean u;
    public RectF v;
    public final Vibrator w;
    public int x;
    public int y;
    public int z;

    @Override // X.C0SXG
    public View getContentView() {
        return this;
    }

    public RectF getBorderRect() {
        return this.b;
    }

    public int getDeltaX() {
        return this.i;
    }

    public boolean getEnableFakeFeedView() {
        return this.D;
    }

    public final void LJJIJIIJIL() {
        Vibrator vibrator = this.w;
        if (vibrator != null) {
            try {
                vibrator.vibrate(30L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.v.dmt8", "vir1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public float getLeftViewXMargin() {
        int i;
        if (C0RKJ.LIZ(getContext())) {
            i = this.c;
        } else {
            i = this.d;
        }
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZIZ();
        if (!C709150Rl0.LIZ) {
            LJIL(getContext());
        }
        LJIILL(getContext());
    }

    public float getRightViewXMargin() {
        int iLJIIIZ;
        int i;
        if (C0RKJ.LIZ(getContext())) {
            iLJIIIZ = C706770RhA.LJIIIZ(getContext());
            i = this.d;
        } else {
            iLJIIIZ = C706770RhA.LJIIIZ(getContext());
            i = this.c;
        }
        return iLJIIIZ - i;
    }

    @Override // X.C0SXG
    public final void LIZIZ() {
        LJJIII(false, false);
        LJJI(false, false);
        LJJIIZI(false, false);
        LJJIIJZLJL(false, false);
        LJJII(false);
        LJJIJIIJI(false);
        LJJIFFI(false);
        LJJIJ(false);
        LJJIIJ(false);
        LJJIIZ(false);
        C728730SbU c728730SbU = this.C;
        if (c728730SbU != null && this.D) {
            c728730SbU.LIZ(false);
            this.C.LIZIZ(false);
        }
        this.j = false;
        this.k = false;
        this.l = false;
        this.f2211m = false;
        this.n = false;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
    }

    @Override // android.view.View
    public final void onDrawForeground(Canvas canvas) {
        super.onDrawForeground(canvas);
    }

    public void setDeltaX(int i) {
        this.i = i;
    }

    @Override // X.C0SXG
    public void setEnableFakeFeedView(boolean z) {
        this.D = z;
    }

    public static int LJIJJ(float f) {
        return Color.argb((int) (255.0f - (((f - 5.0f) * 255.0f) / 55.0f)), 255, 255, 255);
    }

    public static int LJIJJLI(Context context) {
        InterfaceC726820SWf interfaceC726820SWf = C0T31.LIZJ;
        if (interfaceC726820SWf != null) {
            return interfaceC726820SWf.LIZ() + C0T31.LIZJ.LIZLLL();
        }
        return C706770RhA.LJI(context);
    }

    private void LJJIIJ(boolean z) {
        if (z) {
            if ((this.x & 2) != 2) {
                LJJIJIIJIL();
            }
            this.x |= 2;
        } else {
            this.x &= -3;
        }
        postInvalidate();
    }

    private void LJJIIZ(boolean z) {
        if (z) {
            if ((this.x & 1) != 1) {
                LJJIJIIJIL();
            }
            this.x |= 1;
        } else {
            this.x &= -2;
        }
        postInvalidate();
    }

    public final void LJJIFFI(boolean z) {
        if (z) {
            if ((this.x & 8) != 8) {
                LJJIJIIJIL();
            }
            this.x |= 8;
        } else {
            this.x &= -9;
        }
        postInvalidate();
    }

    public final void LJJII(boolean z) {
        if (z) {
            if ((this.x & 32) != 32) {
                LJJIJIIJIL();
            }
            this.x |= 32;
        } else {
            this.x &= -33;
        }
        postInvalidate();
    }

    public final void LJJIJ(boolean z) {
        if (z) {
            if ((this.x & 4) != 4) {
                LJJIJIIJIL();
            }
            this.x |= 4;
        } else {
            this.x &= -5;
        }
        postInvalidate();
    }

    public final void LJJIJIIJI(boolean z) {
        if (z) {
            if ((this.x & 16) != 16) {
                LJJIJIIJIL();
            }
            this.x |= 16;
        } else {
            this.x &= -17;
        }
        postInvalidate();
    }

    @Override // X.C0SXG
    public final float LIZ(float f) {
        if (Math.abs(f - 0.0f) < 1.0f) {
            return 0.0f;
        }
        if (Math.abs(f - 90.0f) < 1.0f) {
            return 90.0f;
        }
        if (Math.abs(f - 45.0f) < 1.0f) {
            return 45.0f;
        }
        if (Math.abs(f - (-45.0f)) < 1.0f) {
            return -45.0f;
        }
        return f;
    }

    public final void LJIL(Context context) {
        if (this.C == null && this.D) {
            this.C = new C728730SbU(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C706770RhA.LJIIIZ(getContext()), LJIJJLI(context));
            layoutParams.gravity = 1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.C, layoutParams);
            addView(this.C);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.dmt8", "com_ss_android_ugc_aweme_sticker_view_DMTBorderLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LJIILL(Context context) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C706770RhA.LJIIIZ(getContext()), LJIJJLI(getContext()));
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        if (!C709150Rl0.LIZ) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C706770RhA.LJIIIZ(getContext()), LJIJJLI(getContext()));
            layoutParams2.gravity = 1;
            C728730SbU c728730SbU = this.C;
            if (c728730SbU != null && this.D) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c728730SbU, layoutParams2);
            }
        }
        if (this.b == null) {
            this.b = new RectF(getLeftViewXMargin(), this.h, getRightViewXMargin(), LJIJJLI(context) - this.g);
        }
    }

    public C728380Sav(Context context) {
        super(context, null);
        this.a = -16717825;
        Paint paint = new Paint();
        this.e = paint;
        this.j = false;
        this.k = false;
        this.l = false;
        this.f2211m = false;
        this.n = false;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.f2212t = false;
        this.u = false;
        this.v = new RectF();
        this.x = 0;
        this.y = -16717825;
        this.z = -16717825;
        this.A = -16717825;
        this.B = -16717825;
        this.D = true;
        int iDip2Px = (int) UIUtils.dip2Px(context, 1.5f);
        this.c = (int) UIUtils.dip2Px(context, 56.0f);
        this.d = (int) UIUtils.dip2Px(getContext(), 8.0f);
        paint.setColor(-16717825);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(iDip2Px);
        setWillNotDraw(false);
        this.g = (int) UIUtils.dip2Px(context, 201.0f);
        this.h = (int) UIUtils.dip2Px(context, 86.0f);
        this.f = new DashPathEffect(new float[]{UIUtils.dip2Px(context, 2.0f), UIUtils.dip2Px(context, 1.0f)}, 0.0f);
        this.w = (Vibrator) context.getSystemService("vibrator");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        RectF rectF;
        RectF rectF2;
        super.onDraw(canvas);
        this.e.setPathEffect(null);
        if ((this.x & 256) == 256) {
            this.e.setColor(this.y);
            canvas.drawLine(getLeftViewXMargin(), 0.0f, getLeftViewXMargin(), getHeight(), this.e);
        }
        if ((this.x & 128) == 128) {
            this.e.setColor(this.A);
            canvas.drawLine(getRightViewXMargin(), 0.0f, getRightViewXMargin(), getHeight(), this.e);
        }
        if ((this.x & 64) == 64) {
            this.e.setColor(this.B);
            if (this.f2212t) {
                canvas.drawLine(0.0f, this.b.bottom, getWidth(), this.b.bottom, this.e);
            } else {
                canvas.drawLine(0.0f, getHeight() - this.g, getWidth(), getHeight() - this.g, this.e);
            }
        }
        if ((this.x & 512) == 512) {
            this.e.setColor(this.z);
            if (this.f2212t) {
                canvas.drawLine(0.0f, this.b.top, getWidth(), this.b.top, this.e);
            } else {
                canvas.drawLine(0.0f, this.h, getWidth(), this.h, this.e);
            }
        }
        this.e.setColor(this.a);
        if ((this.x & 32) == 32) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.drawLine(0.0f, getHeight() / 2.0f, getWidth(), getHeight() / 2.0f, this.e);
        }
        if ((this.x & 16) == 16) {
            canvas.drawLine(getWidth() / 2.0f, 0.0f, getWidth() / 2.0f, getHeight(), this.e);
        }
        this.e.setPathEffect(this.f);
        if ((this.x & 8) == 8 && (rectF2 = this.v) != null) {
            canvas.drawLine(0.0f, rectF2.centerY(), getWidth(), this.v.centerY(), this.e);
        }
        if ((this.x & 4) == 4 && (rectF = this.v) != null) {
            canvas.drawLine(rectF.centerX(), 0.0f, this.v.centerX(), getHeight(), this.e);
        }
        if ((this.x & 2) == 2 && this.v != null) {
            canvas.drawLine(0.0f, getHeight() - ((getHeight() - this.v.centerY()) + this.v.centerX()), this.v.centerX() + (getHeight() - this.v.centerY()), getHeight(), this.e);
        }
        if ((this.x & 1) == 1 && this.v != null) {
            canvas.drawLine(getWidth(), getHeight() - ((getWidth() - this.v.centerX()) + (getHeight() - this.v.centerY())), getWidth() - ((getWidth() - this.v.centerX()) + (getHeight() - this.v.centerY())), getHeight(), this.e);
        }
    }

    public final void LJJI(boolean z, boolean z2) {
        if (z) {
            if ((this.x & 64) != 64 && z2) {
                LJJIJIIJIL();
            }
            this.x |= 64;
        } else {
            this.x &= -65;
        }
        postInvalidate();
    }

    public final void LJJIII(boolean z, boolean z2) {
        if (z) {
            if ((this.x & 256) != 256 && z2) {
                LJJIJIIJIL();
            }
            this.x |= 256;
        } else {
            this.x &= -257;
        }
        postInvalidate();
    }

    public final void LJJIIJZLJL(boolean z, boolean z2) {
        if (z) {
            if ((this.x & 128) != 128 && z2) {
                LJJIJIIJIL();
            }
            this.x |= 128;
        } else {
            this.x &= -129;
        }
        postInvalidate();
    }

    public final void LJJIIZI(boolean z, boolean z2) {
        if (z) {
            if ((this.x & 512) != 512 && z2) {
                LJJIJIIJIL();
            }
            this.x |= 512;
        } else {
            this.x &= -513;
        }
        postInvalidate();
    }

    public final boolean LJIILLIIL(PointF[] pointFArr, float f) {
        if (pointFArr == null) {
            return true;
        }
        RectF rectFLIZJ = C726660SVp.LIZJ(pointFArr);
        if (rectFLIZJ.isEmpty()) {
            return true;
        }
        rectFLIZJ.offset(this.i, 0.0f);
        if (this.b == null) {
            return true;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(f, rectFLIZJ.centerX(), rectFLIZJ.centerY());
        matrix.mapRect(rectFLIZJ);
        return this.b.contains(rectFLIZJ);
    }

    public final boolean LJIJI(PointF[] pointFArr, float f) {
        if (pointFArr == null) {
            return true;
        }
        RectF rectFLIZJ = C726660SVp.LIZJ(pointFArr);
        if (rectFLIZJ.isEmpty()) {
            return true;
        }
        rectFLIZJ.offset(this.i, 0.0f);
        if (this.b == null || f < 1.0f) {
            return true;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f, f, rectFLIZJ.centerX(), rectFLIZJ.centerY());
        matrix.mapRect(rectFLIZJ);
        return this.b.contains(rectFLIZJ);
    }

    public final boolean LJJ(PointF[] pointFArr, float f, float f2) {
        if (pointFArr == null) {
            return true;
        }
        RectF rectFLIZJ = C726660SVp.LIZJ(pointFArr);
        if (rectFLIZJ.isEmpty()) {
            return true;
        }
        rectFLIZJ.offset(this.i + f, f2);
        RectF rectF = this.b;
        if (rectF == null) {
            return true;
        }
        return rectF.contains(rectFLIZJ);
    }

    public PointF LJIILIIL(PointF[] pointFArr, float f, float f2) {
        RectF rectFLIZJ = C726660SVp.LIZJ(pointFArr);
        rectFLIZJ.offset(this.i, 0.0f);
        PointF pointF = new PointF();
        pointF.x = 0.0f;
        pointF.y = 0.0f;
        float f3 = rectFLIZJ.right;
        RectF rectF = this.b;
        float f4 = rectF.right;
        if (f3 - f4 > 0.0f) {
            pointF.x = f4 - f3;
        }
        float f5 = rectFLIZJ.left;
        float f6 = rectF.left;
        if (f5 - f6 < 0.0f) {
            pointF.x = f6 - f5;
        }
        float f7 = rectFLIZJ.bottom;
        float f8 = rectF.bottom;
        if (f7 - f8 > 0.0f) {
            pointF.y = f8 - f7;
        }
        return pointF;
    }

    @Override // X.C0SXG
    public final PointF LJIIJ(PointF[] pointFArr, float f, float f2, boolean z) {
        float f3;
        float f4;
        float f5 = 0.0f;
        if (pointFArr == null) {
            return new PointF(0.0f, 0.0f);
        }
        RectF rectFLIZJ = C726660SVp.LIZJ(pointFArr);
        rectFLIZJ.offset(this.i, 0.0f);
        PointF pointF = new PointF();
        pointF.x = f;
        pointF.y = f2;
        if (z) {
            float f6 = rectFLIZJ.top - this.b.top;
            if (this.n) {
                float f7 = this.s + f2;
                this.s = f7;
                if (f7 <= -60.0f) {
                    this.s = 0.0f;
                    this.n = false;
                    f3 = -35.0f;
                } else if (f7 >= 60.0f) {
                    this.s = 0.0f;
                    this.n = false;
                    f3 = 35.0f;
                } else {
                    f3 = 0.0f;
                }
            } else if (Math.abs(f6) < 5.0f) {
                f3 = -f6;
                this.n = true;
            } else {
                this.s = 0.0f;
                f3 = f2;
            }
        } else {
            f3 = f2;
        }
        float height = ((rectFLIZJ.bottom + rectFLIZJ.top) / 2.0f) - (getHeight() / 2.0f);
        if (this.j) {
            float f8 = this.p + f2;
            this.p = f8;
            if (f8 <= -35.0f) {
                this.p = 0.0f;
                this.j = false;
                f3 = -35.0f;
            } else if (f8 >= 35.0f) {
                this.p = 0.0f;
                this.j = false;
                f3 = 35.0f;
            } else {
                f3 = 0.0f;
            }
        } else if (Math.abs(height) < 5.0f) {
            f3 = -height;
            this.j = true;
        } else {
            this.p = 0.0f;
        }
        pointF.y = f3;
        if (z) {
            float f9 = rectFLIZJ.left - this.b.left;
            if (this.l) {
                float f10 = this.q + f;
                this.q = f10;
                if (f10 <= -60.0f) {
                    this.q = 0.0f;
                    this.l = false;
                    f4 = -35.0f;
                } else if (f10 >= 60.0f) {
                    this.q = 0.0f;
                    this.l = false;
                    f4 = 35.0f;
                } else {
                    f4 = 0.0f;
                }
            } else if (Math.abs(f9) < 5.0f) {
                f4 = -f9;
                this.l = true;
            } else {
                this.q = 0.0f;
                f4 = f;
            }
            float f11 = rectFLIZJ.right - this.b.right;
            if (this.f2211m) {
                float f12 = this.r + f;
                this.r = f12;
                if (f12 <= -60.0f) {
                    this.r = 0.0f;
                    this.f2211m = false;
                    f4 = -35.0f;
                } else if (f12 >= 60.0f) {
                    this.r = 0.0f;
                    this.f2211m = false;
                    f4 = 35.0f;
                } else {
                    f4 = 0.0f;
                }
            } else if (Math.abs(f11) < 5.0f) {
                f4 = -f11;
                this.f2211m = true;
            } else {
                this.r = 0.0f;
            }
        } else {
            f4 = f;
        }
        float width = ((rectFLIZJ.right + rectFLIZJ.left) / 2.0f) - (getWidth() / 2.0f);
        if (this.k) {
            float f13 = this.o + f;
            this.o = f13;
            if (f13 <= -35.0f) {
                this.o = 0.0f;
                this.k = false;
                f5 = -35.0f;
            } else if (f13 >= 35.0f) {
                this.o = 0.0f;
                this.k = false;
                f5 = 35.0f;
            }
        } else if (Math.abs(width) < 5.0f) {
            f5 = -width;
            this.k = true;
        } else {
            this.o = 0.0f;
            f5 = f4;
        }
        pointF.x = f5;
        return pointF;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019c  */
    @Override // X.C0SXG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJII(android.graphics.PointF[] r13, boolean r14, boolean r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C728380Sav.LJII(android.graphics.PointF[], boolean, boolean, boolean):int");
    }
}
