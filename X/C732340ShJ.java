package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ShJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732340ShJ extends FrameLayout {
    public static final int G = (int) UIUtils.dip2Px(1.5f);
    public static final int H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF20D5EC");
    public static final int I = (int) UIUtils.dip2Px(12.0f);
    public long A;
    public long B;
    public boolean C;
    public float D;
    public long E;
    public long F;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Lazy d;
    public final Lazy e;
    public final float f;
    public final Matrix g;
    public final Lazy h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f2224m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public float f2225t;
    public long u;
    public boolean v;
    public float w;
    public long x;
    public boolean y;
    public float z;

    private final float getMagnetZoomIntensity() {
        return 0.1f;
    }

    public final View getContentView() {
        return this;
    }

    private final float getMagnetRotationIntensity() {
        return this.f * 2.0f;
    }

    private final float getMagnetTransIntensity() {
        return getTouchSlop() * 2.0f;
    }

    private final int getPagingTouchSlop() {
        return ((Number) this.h.getValue()).intValue();
    }

    private final int getTouchSlop() {
        return ((Number) this.e.getValue()).intValue();
    }

    private final Vibrator getVibrator() {
        return (Vibrator) this.d.getValue();
    }

    public final void LIZJ() {
        try {
            getVibrator().vibrate(30L);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ges4.inf111", "vib", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LIZ() {
        if (this.v) {
            this.v = false;
            this.x = System.currentTimeMillis();
            invalidate();
        }
        if (this.s) {
            this.s = false;
            this.u = System.currentTimeMillis();
            invalidate();
        }
        if (this.y) {
            this.y = false;
            this.A = System.currentTimeMillis();
            invalidate();
        }
        if (this.C) {
            this.C = false;
            this.E = System.currentTimeMillis();
            invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ges4.inf111", "com_ss_android_ugc_aweme_tools_infini_gestures_InfiniBorderLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C732340ShJ(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        setWillNotDraw(false);
        Paint paint = new Paint();
        int i = H;
        paint.setColor(i);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        float f = G;
        paint.setStrokeWidth(f);
        this.a = paint;
        Paint paint2 = new Paint();
        paint2.setColor(-1);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f);
        this.b = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(i);
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(f);
        paint3.setPathEffect(new DashPathEffect(new float[]{UIUtils.dip2Px(context, 2.0f), UIUtils.dip2Px(context, 1.0f)}, 0.0f));
        this.c = paint3;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(context, 589));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 696));
        this.f = 5.0f;
        this.g = new Matrix();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 695));
        this.z = 1.0f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int iSave;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.p;
        float f2 = 0.0f;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z && f != 1.0f) {
            this.b.setAlpha((int) (f * 255));
            canvas.drawLine(getWidth() / 2.0f, 0.0f, getWidth() / 2.0f, getHeight(), this.b);
        }
        if (this.s) {
            canvas.drawLine(getWidth() / 2.0f, 0.0f, getWidth() / 2.0f, getHeight(), this.a);
        }
        float f3 = this.q;
        if (f3 != 0.0f && f3 != 1.0f) {
            this.b.setAlpha((int) (f3 * 255));
            f2 = 0.0f;
            canvas.drawLine(0.0f, getHeight() / 2.0f, getWidth(), getHeight() / 2.0f, this.b);
        }
        if (this.v) {
            f2 = f2;
            canvas.drawLine(f2, getHeight() / 2.0f, getWidth(), getHeight() / 2.0f, this.a);
        }
        if (this.y && System.currentTimeMillis() - this.B < 1000) {
            f2 = f2;
            canvas.drawLine(f2, getHeight() * this.j, getWidth(), getHeight() * this.j, this.c);
        }
        float f4 = this.r;
        if (f4 == f2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && f4 != 1.0f) {
            this.b.setAlpha((int) (f4 * 255));
            this.g.reset();
            this.g.postRotate(-this.k);
            this.g.postTranslate(this.i * getWidth(), this.j * getHeight());
            Matrix matrix = this.g;
            iSave = canvas.save();
            canvas.concat(matrix);
            try {
                float f5 = this.n;
                float f6 = 2;
                float f7 = this.o;
                canvas.drawRect((-f5) / f6, (-f7) / f6, f5 / f6, f7 / f6, this.b);
            } finally {
            }
        }
        if (this.C && System.currentTimeMillis() - this.F < 1000) {
            this.g.reset();
            this.g.postRotate(-this.k);
            this.g.postTranslate(this.i * getWidth(), this.j * getHeight());
            Matrix matrix2 = this.g;
            iSave = canvas.save();
            canvas.concat(matrix2);
            try {
                float f8 = this.l;
                float f9 = 2;
                float f10 = this.f2224m;
                canvas.drawRect((-f8) / f9, (-f10) / f9, f8 / f9, f10 / f9, this.a);
            } finally {
            }
        }
    }

    public final C732350ShK LIZIZ(Pair<Integer, Integer> resourceSize, ClipTransformDecoration decoration, float f, float f2, float f3, float f4, float f5) {
        boolean z;
        float scale;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        float f6;
        float f7;
        Intrinsics.checkNotNullParameter(resourceSize, "resourceSize");
        Intrinsics.checkNotNullParameter(decoration, "decoration");
        float width = getWidth() * f;
        float height = getHeight() * f2;
        if (Math.abs(width) < getTouchSlop() && Math.abs(height) < getTouchSlop() && Math.abs(f5) < this.f) {
            float transX = decoration.getTransX();
            float f8 = f + transX;
            if (System.currentTimeMillis() - this.u >= 300) {
                if (!this.s) {
                    if (transX < 0.0f && f8 > 0.0f) {
                        this.s = true;
                        this.f2225t = 0.0f;
                        LIZJ();
                        invalidate();
                        f7 = 0.0f;
                    } else {
                        f7 = f8;
                    }
                    if (transX > 0.0f && f8 < 0.0f) {
                        this.s = true;
                        this.f2225t = 0.0f;
                        LIZJ();
                        invalidate();
                        f8 = 0.0f;
                    } else {
                        f8 = f7;
                    }
                } else {
                    float f9 = this.f2225t + width;
                    this.f2225t = f9;
                    if (Math.abs(f9) < getMagnetTransIntensity()) {
                        f8 = 0.0f;
                    } else {
                        this.s = false;
                        this.u = System.currentTimeMillis();
                        invalidate();
                    }
                }
            }
            float transY = decoration.getTransY();
            float f10 = f2 + transY;
            if (System.currentTimeMillis() - this.x >= 300) {
                if (!this.v) {
                    if (transY < 0.0f && f10 > 0.0f) {
                        this.v = true;
                        this.w = 0.0f;
                        LIZJ();
                        invalidate();
                        f6 = 0.0f;
                    } else {
                        f6 = f10;
                    }
                    if (transY > 0.0f && f10 < 0.0f) {
                        this.v = true;
                        this.w = 0.0f;
                        LIZJ();
                        invalidate();
                        f10 = 0.0f;
                    } else {
                        f10 = f6;
                    }
                } else {
                    float f11 = this.w + height;
                    this.w = f11;
                    if (Math.abs(f11) < getMagnetTransIntensity()) {
                        f10 = 0.0f;
                    } else {
                        this.v = false;
                        this.x = System.currentTimeMillis();
                        invalidate();
                    }
                }
            }
            float rotation = decoration.getRotation();
            float f12 = (360 + rotation) % 360.0f;
            float f13 = f12 - f5;
            if (System.currentTimeMillis() - this.A >= 300) {
                if (!this.y) {
                    if (f12 > 0.0f && f13 < 0.0f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (f12 < 360.0f && f13 > 360.0f) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    rotation = 90.0f;
                    if (f12 > 90.0f && f13 < 90.0f) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (f12 < 90.0f && f13 > 90.0f) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (f12 > 180.0f && f13 < 180.0f) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (f12 < 180.0f && f13 > 180.0f) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (f12 > 270.0f && f13 < 270.0f) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (f12 < 270.0f && f13 > 270.0f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z4 || z5) {
                        this.y = true;
                        this.z = 0.0f;
                        this.B = System.currentTimeMillis();
                        LIZJ();
                        invalidate();
                        f13 = 0.0f;
                    }
                    if (!z6 && !z7) {
                        rotation = f13;
                    } else {
                        this.y = true;
                        this.z = 0.0f;
                        this.B = System.currentTimeMillis();
                        LIZJ();
                        invalidate();
                    }
                    if (z8 || z9) {
                        this.y = true;
                        this.z = 0.0f;
                        this.B = System.currentTimeMillis();
                        LIZJ();
                        invalidate();
                        rotation = 180.0f;
                    }
                    if (z10 || z11) {
                        this.y = true;
                        this.z = 0.0f;
                        this.B = System.currentTimeMillis();
                        LIZJ();
                        invalidate();
                        rotation = 270.0f;
                    }
                } else {
                    float f14 = this.z + f5;
                    this.z = f14;
                    if (Math.abs(f14) < getMagnetRotationIntensity()) {
                        invalidate();
                    } else {
                        this.y = false;
                        this.A = System.currentTimeMillis();
                        invalidate();
                        rotation = f13;
                    }
                }
                f13 = rotation;
            }
            if (f13 == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                scale = decoration.getScale() * (f4 / f3);
            } else {
                float scale2 = decoration.getScale();
                float f15 = f4 / f3;
                scale = scale2 * f15;
                if (System.currentTimeMillis() - this.E >= 300) {
                    if (!this.C) {
                        if (scale2 < 1.0f && scale > 1.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (scale2 > 1.0f && scale < 1.0f) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z2 || z3) {
                            this.C = true;
                            this.D = 1.0f;
                            this.F = System.currentTimeMillis();
                            LIZJ();
                            invalidate();
                            scale = 1.0f;
                        }
                    } else {
                        float f16 = this.D * f15;
                        this.D = f16;
                        if (Math.abs(f16 - 1.0f) < getMagnetZoomIntensity()) {
                            invalidate();
                            scale = 1.0f;
                        } else {
                            this.C = false;
                            this.E = System.currentTimeMillis();
                            invalidate();
                        }
                    }
                }
            }
            this.i = f8 + 0.5f;
            this.j = f10 + 0.5f;
            this.k = f13;
            if (resourceSize.getFirst().intValue() / resourceSize.getSecond().floatValue() == 0.5625f) {
                float height2 = getHeight() * scale;
                this.f2224m = height2;
                this.l = (height2 / resourceSize.getSecond().floatValue()) * resourceSize.getFirst().floatValue();
                float height3 = getHeight();
                this.o = height3;
                this.n = (height3 / resourceSize.getSecond().floatValue()) * resourceSize.getFirst().floatValue();
            } else {
                float width2 = getWidth() * scale;
                this.l = width2;
                this.f2224m = (width2 / resourceSize.getFirst().floatValue()) * resourceSize.getSecond().floatValue();
                float width3 = getWidth();
                this.n = width3;
                this.o = (width3 / resourceSize.getFirst().floatValue()) * resourceSize.getSecond().floatValue();
            }
            float fAbs = Math.abs(this.j - 0.5f) * getHeight();
            float f17 = I;
            float fMax = Math.max(1.0f - (fAbs / f17), 0.0f);
            if (fMax != this.q) {
                this.q = fMax;
                invalidate();
            }
            float fMax2 = Math.max(1.0f - ((Math.abs(this.i - 0.5f) * getWidth()) / f17), 0.0f);
            if (fMax2 != this.p) {
                this.p = fMax2;
                invalidate();
            }
            float fMax3 = Math.max(1.0f - (Math.abs(this.l - this.n) / f17), 0.0f);
            if (this.k != 0.0f) {
                fMax3 = 0.0f;
            }
            if (fMax3 != this.r) {
                this.r = fMax3;
                invalidate();
            }
            return new C732350ShK(f8, f10, scale, f13);
        }
        LIZ();
        return new C732350ShK(decoration.getTransX() + f, decoration.getTransY() + f2, (decoration.getScale() * f4) / f3, decoration.getRotation() - f5);
    }
}
