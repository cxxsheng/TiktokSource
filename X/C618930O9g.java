package X;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0O9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618930O9g extends LinearLayout {
    public static float A;
    public static float B;
    public static float C;
    public static int D;
    public static int E;
    public static int y;
    public static int z;
    public float a;
    public Paint b;
    public Path c;
    public Path d;
    public RectF e;
    public float f;
    public float g;
    public Path h;
    public RectF i;
    public int j;
    public Matrix k;
    public Bitmap l;

    /* renamed from: m, reason: collision with root package name */
    public Canvas f1907m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public float r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1908t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;

    public final int getMBgColor() {
        return this.n;
    }

    public final int getMBorderColor() {
        return this.o;
    }

    public final int getMBorderWidth() {
        return this.j;
    }

    public final float getMHeight() {
        return this.g;
    }

    public final boolean getMNeedAddColor() {
        return this.w;
    }

    public final boolean getMNeedArrow() {
        return this.v;
    }

    public final boolean getMNeedPath() {
        return this.f1908t;
    }

    public final boolean getMNeedPressFade() {
        return this.u;
    }

    public final boolean getMNeedShadow() {
        return this.q;
    }

    public final float getMPadding() {
        return this.a;
    }

    public final int getMShadowColor() {
        return this.p;
    }

    public final float getMWidth() {
        return this.f;
    }

    public final boolean getUseDefaultView() {
        return this.x;
    }

    public final int getPADDING() {
        return y / 2;
    }

    public final Path getMBorderBubbleArrowPath() {
        Path path = this.h;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBorderBubbleArrowPath");
        return null;
    }

    public final Matrix getMBorderMatrix() {
        Matrix matrix = this.k;
        if (matrix != null) {
            return matrix;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBorderMatrix");
        return null;
    }

    public final RectF getMBorderRoundRect() {
        RectF rectF = this.i;
        if (rectF != null) {
            return rectF;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBorderRoundRect");
        return null;
    }

    public final Path getMBubbleArrowPath() {
        Path path = this.d;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBubbleArrowPath");
        return null;
    }

    public final Paint getMFillPaint() {
        Paint paint = this.b;
        if (paint != null) {
            return paint;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
        return null;
    }

    public final Path getMPath() {
        Path path = this.c;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPath");
        return null;
    }

    public final float getBubbleOffset() {
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.r, C);
        int i = this.s;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return 0.0f;
                    }
                    return RangesKt___RangesKt.coerceAtMost(fCoerceAtLeast, this.f - C);
                }
                return RangesKt___RangesKt.coerceAtMost(fCoerceAtLeast, this.g - C);
            }
            return RangesKt___RangesKt.coerceAtMost(fCoerceAtLeast, this.g - C);
        }
        return RangesKt___RangesKt.coerceAtMost(fCoerceAtLeast, this.f - C);
    }

    public final void setBubbleOrientation(int i) {
        this.s = i;
    }

    public final void setMBgColor(int i) {
        this.n = i;
    }

    public final void setMBorderColor(int i) {
        this.o = i;
    }

    public final void setMBorderWidth(int i) {
        this.j = i;
    }

    public final void setMHeight(float f) {
        this.g = f;
    }

    public final void setMNeedAddColor(boolean z2) {
        this.w = z2;
    }

    public final void setMNeedArrow(boolean z2) {
        this.v = z2;
    }

    public final void setMNeedPath(boolean z2) {
        this.f1908t = z2;
    }

    public final void setMNeedPressFade(boolean z2) {
        this.u = z2;
    }

    public final void setMNeedShadow(boolean z2) {
        this.q = z2;
    }

    public final void setMPadding(float f) {
        this.a = f;
    }

    public final void setMShadowColor(int i) {
        this.p = i;
    }

    public final void setMWidth(float f) {
        this.f = f;
    }

    public final void setNeedAddColor(boolean z2) {
        this.w = z2;
    }

    public final void setUseDefaultView(boolean z2) {
        this.x = z2;
    }

    public final void setMBorderBubbleArrowPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.h = path;
    }

    public final void setMBorderMatrix(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "<set-?>");
        this.k = matrix;
    }

    public final void setMBorderRoundRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.i = rectF;
    }

    public final void setMBubbleArrowPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.d = path;
    }

    public final void setMFillPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.b = paint;
    }

    public final void setMPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.c = path;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.sty.StyleBubbleLayout", "com_ss_android_ugc_tools_view_style_StyleBubbleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C618930O9g(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 12.0f;
        this.p = ViewCompat.MEASURED_STATE_MASK;
        this.r = 0.75f;
        this.s = 1;
        this.f1908t = true;
        this.v = true;
        this.w = true;
        this.x = true;
        this.j = (int) UIUtils.dip2Px(context, 0.7f);
        y = (int) UIUtils.dip2Px(context, 7.0f);
        A = 2.0f;
        B = UIUtils.dip2Px(context, 8.0f);
        C = UIUtils.dip2Px(context, 3.0f);
        D = (int) UIUtils.dip2Px(context, 50.0f);
        E = (int) UIUtils.dip2Px(context, 56.0f);
        setMFillPaint(new Paint());
        setMPath(new Path());
        setMBorderBubbleArrowPath(new Path());
        setMBubbleArrowPath(new Path());
        getMFillPaint().setStyle(Paint.Style.FILL);
        getMFillPaint().setStrokeCap(Paint.Cap.BUTT);
        getMFillPaint().setAntiAlias(true);
        getMFillPaint().setStrokeWidth(A);
        getMFillPaint().setStrokeJoin(Paint.Join.MITER);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c05);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0616e0);
        getMFillPaint().setColor(this.n);
        setLayerType(1, getMFillPaint());
        if (this.q) {
            getMFillPaint().setShadowLayer(2.0f, 2.0f, 5.0f, this.p);
        }
        getMBubbleArrowPath().moveTo(0.0f, 0.0f);
        getMBubbleArrowPath().lineTo(y, -r0);
        Path mBubbleArrowPath = getMBubbleArrowPath();
        float f = y;
        mBubbleArrowPath.lineTo(f, f);
        getMBubbleArrowPath().close();
        getMBorderBubbleArrowPath().moveTo(0.0f, 0.0f);
        getMBorderBubbleArrowPath().lineTo((float) (y + (this.j * Math.sqrt(2.0d))), (float) ((-y) - (this.j * Math.sqrt(2.0d))));
        getMBorderBubbleArrowPath().lineTo((float) (y + (this.j * Math.sqrt(2.0d))), (float) (y + (this.j * Math.sqrt(2.0d))));
        getMBorderBubbleArrowPath().close();
        setBackgroundColor(0);
        setClipChildren(false);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = this.l;
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            this.l = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            this.f1907m = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "also(...)");
        }
        float f = this.f;
        float f2 = this.g;
        float fMax = Math.max(this.r, C);
        Matrix matrix = new Matrix();
        setMBorderMatrix(new Matrix());
        int i = this.s;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        float fMin = Math.min(fMax, f - C);
                        matrix.postRotate(270.0f);
                        getMBorderMatrix().postRotate(270.0f);
                        Matrix mBorderMatrix = getMBorderMatrix();
                        int i2 = this.j;
                        mBorderMatrix.postTranslate((((i2 * 3) / 2) + fMin) - ((y * 3) / 2), (i2 * 2) + f2);
                        setPadding(0, 0, 0, y);
                        setGravity(17);
                        this.e = new RectF(0.0f, 0.0f, this.f, this.g - y);
                        float f3 = (this.j * 3) / 2;
                        matrix.postTranslate((fMin + f3) - ((y * 3) / 2), f2 + f3);
                    }
                } else {
                    float fMin2 = Math.min(fMax, f2 - C);
                    matrix.postRotate(180.0f);
                    getMBorderMatrix().postRotate(180.0f);
                    Matrix mBorderMatrix2 = getMBorderMatrix();
                    float f4 = this.j * 2;
                    mBorderMatrix2.postTranslate(f4 + f, (f4 + fMin2) - ((y * 3) / 2));
                    setPadding(0, 0, y, 0);
                    setGravity(17);
                    this.e = new RectF(0.0f, 0.0f, this.f - y, this.g);
                    int i3 = this.j;
                    matrix.postTranslate(f + ((i3 * 3) / 2), (fMin2 + (i3 * 2)) - ((y * 3) / 2));
                }
            } else {
                float fMin3 = Math.min(fMax, f2 - C);
                setPadding(y, 0, 0, 0);
                setGravity(17);
                getMBorderMatrix().postTranslate(this.j + 0.0f, ((r0 * 2) + fMin3) - ((y * 3) / 2));
                this.e = new RectF(y, 0.0f, this.f, this.g);
                int i4 = this.j;
                matrix.postTranslate(((i4 * 3) / 2) + 0.0f, (fMin3 + (i4 * 2)) - ((y * 3) / 2));
            }
        } else {
            float fMin4 = Math.min(fMax, f - C);
            matrix.postRotate(90.0f);
            getMBorderMatrix().postRotate(90.0f);
            getMBorderMatrix().postTranslate((((r10 * 3) / 2) + fMin4) - ((y * 3) / 2), this.j + 0.0f);
            setPadding(0, y, 0, 0);
            setGravity(17);
            this.e = new RectF(0.0f, y, this.f, this.g);
            float f5 = (this.j * 3) / 2;
            matrix.postTranslate((fMin4 + f5) - ((y * 3) / 2), f5 + 0.0f);
        }
        RectF rectF = this.e;
        if (rectF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF = null;
        }
        rectF.left += (this.j * 3) / 2;
        RectF rectF2 = this.e;
        if (rectF2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF2 = null;
        }
        rectF2.top += (this.j * 3) / 2;
        RectF rectF3 = this.e;
        if (rectF3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF3 = null;
        }
        rectF3.right += (this.j * 3) / 2;
        RectF rectF4 = this.e;
        if (rectF4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF4 = null;
        }
        rectF4.bottom += (this.j * 3) / 2;
        setMBorderRoundRect(new RectF());
        RectF mBorderRoundRect = getMBorderRoundRect();
        RectF rectF5 = this.e;
        if (rectF5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF5 = null;
        }
        mBorderRoundRect.left = rectF5.left - (this.j / 2);
        RectF mBorderRoundRect2 = getMBorderRoundRect();
        RectF rectF6 = this.e;
        if (rectF6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF6 = null;
        }
        mBorderRoundRect2.top = rectF6.top - (this.j / 2);
        RectF mBorderRoundRect3 = getMBorderRoundRect();
        RectF rectF7 = this.e;
        if (rectF7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF7 = null;
        }
        mBorderRoundRect3.right = rectF7.right + (this.j / 2);
        RectF mBorderRoundRect4 = getMBorderRoundRect();
        RectF rectF8 = this.e;
        if (rectF8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF8 = null;
        }
        mBorderRoundRect4.bottom = rectF8.bottom + (this.j / 2);
        if (this.q) {
            getMFillPaint().setShadowLayer(2.0f, 2.0f, 5.0f, this.p);
        }
        if (this.f1908t) {
            getMFillPaint().setColor(this.o);
            getMFillPaint().setStyle(Paint.Style.STROKE);
            getMFillPaint().setStrokeWidth(this.j);
            getMPath().reset();
            Path mPath = getMPath();
            RectF mBorderRoundRect5 = getMBorderRoundRect();
            float f6 = B;
            int i5 = this.j;
            mPath.addRoundRect(mBorderRoundRect5, (i5 / 2) + f6, f6 + (i5 / 2), Path.Direction.CW);
            if (this.v) {
                getMPath().addPath(getMBorderBubbleArrowPath(), getMBorderMatrix());
            }
            Canvas canvas2 = this.f1907m;
            if (canvas2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                canvas2 = null;
            }
            canvas2.drawPath(getMPath(), getMFillPaint());
            if (this.w) {
                getMFillPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061b75));
                getMFillPaint().setStyle(Paint.Style.STROKE);
                getMPath().reset();
                if (this.v) {
                    getMPath().addPath(getMBorderBubbleArrowPath(), getMBorderMatrix());
                }
                Path mPath2 = getMPath();
                RectF mBorderRoundRect6 = getMBorderRoundRect();
                float f7 = B;
                int i6 = this.j;
                mPath2.addRoundRect(mBorderRoundRect6, (i6 / 2) + f7, f7 + (i6 / 2), Path.Direction.CW);
                Canvas canvas3 = this.f1907m;
                if (canvas3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                    canvas3 = null;
                }
                canvas3.drawPath(getMPath(), getMFillPaint());
            }
        }
        getMFillPaint().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        getMFillPaint().setColor(this.n);
        getMFillPaint().setStyle(Paint.Style.FILL);
        getMPath().reset();
        Path mPath3 = getMPath();
        RectF rectF9 = this.e;
        if (rectF9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF9 = null;
        }
        float f8 = B;
        mPath3.addRoundRect(rectF9, f8, f8, Path.Direction.CW);
        if (this.v) {
            getMPath().addPath(getMBubbleArrowPath(), matrix);
        }
        Canvas canvas4 = this.f1907m;
        if (canvas4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
            canvas4 = null;
        }
        canvas4.drawPath(getMPath(), getMFillPaint());
        getMFillPaint().setXfermode(null);
        float f9 = y;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fDip2Px = f9 - UIUtils.dip2Px(context, 1.4f);
        float f10 = y;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, fDip2Px, f10 - UIUtils.dip2Px(context2, 1.3f), (Paint) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C618930O9g.onMeasure(int, int):void");
    }
}
