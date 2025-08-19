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
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618970O9k extends LinearLayout {
    public static int D;
    public static int E;
    public static float F;
    public static float G;
    public static int H;
    public static int I;
    public boolean A;
    public int B;
    public final PorterDuffXfermode C;
    public float a;
    public boolean b;
    public float c;
    public Paint d;
    public Path e;
    public Path f;
    public Path g;
    public RectF h;
    public float i;
    public float j;
    public Path k;
    public RectF l;

    /* renamed from: m, reason: collision with root package name */
    public int f1911m;
    public Matrix n;
    public Bitmap o;
    public Canvas p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1912t;
    public float u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public final float getCornerRadius() {
        return this.a;
    }

    public final int getMAdjustHeight() {
        return this.B;
    }

    public final int getMBgColor() {
        return this.q;
    }

    public final int getMBorderColor() {
        return this.r;
    }

    public final int getMBorderWidth() {
        return this.f1911m;
    }

    public final float getMHeight() {
        return this.j;
    }

    public final boolean getMNeedAddColor() {
        return this.z;
    }

    public final boolean getMNeedArrow() {
        return this.y;
    }

    public final boolean getMNeedFillet() {
        return this.b;
    }

    public final boolean getMNeedPath() {
        return this.w;
    }

    public final boolean getMNeedPressFade() {
        return this.x;
    }

    public final boolean getMNeedShadow() {
        return this.f1912t;
    }

    public final float getMPadding() {
        return this.c;
    }

    public final int getMShadowColor() {
        return this.s;
    }

    public final float getMWidth() {
        return this.i;
    }

    public final boolean getUseDefaultView() {
        return this.A;
    }

    static {
        new Object() { // from class: X.0O9l
        };
    }

    public final int getPADDING() {
        return D / 2;
    }

    public final Path getMBorderBubbleArrowPath() {
        Path path = this.k;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBorderBubbleArrowPath");
        return null;
    }

    public final Matrix getMBorderMatrix() {
        Matrix matrix = this.n;
        if (matrix != null) {
            return matrix;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBorderMatrix");
        return null;
    }

    public final RectF getMBorderRoundRect() {
        RectF rectF = this.l;
        if (rectF != null) {
            return rectF;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBorderRoundRect");
        return null;
    }

    public final Path getMBubbleArrowPath() {
        Path path = this.f;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBubbleArrowPath");
        return null;
    }

    public final Path getMBubbleArrowPathFillet() {
        Path path = this.g;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBubbleArrowPathFillet");
        return null;
    }

    public final Paint getMFillPaint() {
        Paint paint = this.d;
        if (paint != null) {
            return paint;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
        return null;
    }

    public final Path getMPath() {
        Path path = this.e;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPath");
        return null;
    }

    public final float getBubbleOffset() {
        float fMax = Math.max(this.u, G);
        int i = this.v;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return 0.0f;
                    }
                    return Math.min(fMax, this.i - G);
                }
                return Math.min(fMax, this.j - G);
            }
            return Math.min(fMax, this.j - G);
        }
        return Math.min(fMax, this.i - G);
    }

    public final void setBubbleOrientation(int i) {
        this.v = i;
    }

    public final void setCornerRadius(float f) {
        this.a = f;
    }

    public final void setMAdjustHeight(int i) {
        this.B = i;
    }

    public final void setMBgColor(int i) {
        this.q = i;
    }

    public final void setMBorderColor(int i) {
        this.r = i;
    }

    public final void setMBorderWidth(int i) {
        this.f1911m = i;
    }

    public final void setMHeight(float f) {
        this.j = f;
    }

    public final void setMNeedAddColor(boolean z) {
        this.z = z;
    }

    public final void setMNeedArrow(boolean z) {
        this.y = z;
    }

    public final void setMNeedFillet(boolean z) {
        this.b = z;
    }

    public final void setMNeedPath(boolean z) {
        this.w = z;
    }

    public final void setMNeedPressFade(boolean z) {
        this.x = z;
    }

    public final void setMNeedShadow(boolean z) {
        this.f1912t = z;
    }

    public final void setMPadding(float f) {
        this.c = f;
    }

    public final void setMShadowColor(int i) {
        this.s = i;
    }

    public final void setMWidth(float f) {
        this.i = f;
    }

    public final void setNeedAddColor(boolean z) {
        this.z = z;
    }

    public final void setUseDefaultView(boolean z) {
        this.A = z;
    }

    public final void setMBorderBubbleArrowPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.k = path;
    }

    public final void setMBorderMatrix(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "<set-?>");
        this.n = matrix;
    }

    public final void setMBorderRoundRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.l = rectF;
    }

    public final void setMBubbleArrowPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.f = path;
    }

    public final void setMBubbleArrowPathFillet(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.g = path;
    }

    public final void setMFillPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.d = paint;
    }

    public final void setMPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.e = path;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.bub1.DmtBubbleLayout", "com_bytedance_ies_dmt_ui_bubbleview_DmtBubbleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C618970O9k(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 12.0f;
        this.s = ViewCompat.MEASURED_STATE_MASK;
        this.u = 0.75f;
        this.v = 1;
        this.w = true;
        this.y = true;
        this.z = true;
        this.A = true;
        this.C = new PorterDuffXfermode(PorterDuff.Mode.SRC);
        this.f1911m = (int) UIUtils.dip2Px(context, 0.7f);
        D = (int) UIUtils.dip2Px(context, 7.0f);
        F = 2.0f;
        this.a = UIUtils.dip2Px(context, 8.0f);
        G = UIUtils.dip2Px(context, 3.0f);
        H = (int) UIUtils.dip2Px(context, 40.0f);
        I = (int) UIUtils.dip2Px(context, 56.0f);
        setMFillPaint(new Paint());
        setMPath(new Path());
        setMBorderBubbleArrowPath(new Path());
        setMBubbleArrowPath(new Path());
        setMBubbleArrowPathFillet(new Path());
        getMFillPaint().setStyle(Paint.Style.FILL);
        getMFillPaint().setStrokeCap(Paint.Cap.BUTT);
        getMFillPaint().setAntiAlias(true);
        getMFillPaint().setStrokeWidth(F);
        getMFillPaint().setStrokeJoin(Paint.Join.MITER);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06241c);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.LineReverse2);
        getMFillPaint().setColor(this.q);
        setLayerType(1, getMFillPaint());
        if (this.f1912t) {
            getMFillPaint().setShadowLayer(2.0f, 2.0f, 5.0f, this.s);
        }
        getMBubbleArrowPath().moveTo(0.0f, 0.0f);
        getMBubbleArrowPath().lineTo(D, -r0);
        Path mBubbleArrowPath = getMBubbleArrowPath();
        float f = D;
        mBubbleArrowPath.lineTo(f, f);
        getMBubbleArrowPath().close();
        getMBorderBubbleArrowPath().moveTo(0.0f, 0.0f);
        getMBorderBubbleArrowPath().lineTo((float) (D + (this.f1911m * Math.sqrt(2.0d))), (float) ((-D) - (this.f1911m * Math.sqrt(2.0d))));
        getMBorderBubbleArrowPath().lineTo((float) (D + (this.f1911m * Math.sqrt(2.0d))), (float) (D + (this.f1911m * Math.sqrt(2.0d))));
        getMBorderBubbleArrowPath().close();
        getMBubbleArrowPathFillet().moveTo(0.0f, 0.0f);
        getMBubbleArrowPathFillet().cubicTo(0.0f, -UnitUtils.dp2px(2.0d), D, -UnitUtils.dp2px(3.0d), D, -UnitUtils.dp2px(10.0d));
        getMBubbleArrowPathFillet().lineTo(D, UnitUtils.dp2px(10.0d));
        getMBubbleArrowPathFillet().cubicTo(D, UnitUtils.dp2px(3.0d), 0.0f, UnitUtils.dp2px(2.0d), 0.0f, 0.0f);
        getMBubbleArrowPathFillet().close();
        setBackgroundColor(0);
        setClipChildren(false);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.o == null) {
            this.o = Bitmap.createBitmap(getContext().getResources().getDisplayMetrics(), getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = this.o;
            Intrinsics.checkNotNull(bitmap);
            this.p = new Canvas(bitmap);
        }
        float f = this.i;
        float f2 = this.j;
        float fMax = Math.max(this.u, G);
        Matrix matrix = new Matrix();
        setMBorderMatrix(new Matrix());
        int i = this.v;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        float fMin = Math.min(fMax, f - G);
                        matrix.postRotate(270.0f);
                        getMBorderMatrix().postRotate(270.0f);
                        Matrix mBorderMatrix = getMBorderMatrix();
                        int i2 = this.f1911m;
                        mBorderMatrix.postTranslate((((i2 * 3) / 2) + fMin) - ((D * 3) / 2), (i2 * 2) + f2);
                        setPadding(0, 0, 0, D);
                        setGravity(17);
                        this.h = new RectF(0.0f, 0.0f, this.i, this.j - D);
                        float f3 = (this.f1911m * 3) / 2;
                        matrix.postTranslate((fMin + f3) - ((D * 3) / 2), f2 + f3);
                    }
                } else {
                    float fMin2 = Math.min(fMax, f2 - G);
                    matrix.postRotate(180.0f);
                    getMBorderMatrix().postRotate(180.0f);
                    Matrix mBorderMatrix2 = getMBorderMatrix();
                    float f4 = this.f1911m * 2;
                    mBorderMatrix2.postTranslate(f4 + f, (f4 + fMin2) - ((D * 3) / 2));
                    setPadding(0, 0, D, 0);
                    setGravity(17);
                    this.h = new RectF(0.0f, 0.0f, this.i - D, this.j);
                    int i3 = this.f1911m;
                    matrix.postTranslate(f + ((i3 * 3) / 2), (fMin2 + (i3 * 2)) - ((D * 3) / 2));
                }
            } else {
                float fMin3 = Math.min(fMax, f2 - G);
                setPadding(D, 0, 0, 0);
                setGravity(17);
                getMBorderMatrix().postTranslate(this.f1911m + 0.0f, ((r0 * 2) + fMin3) - ((D * 3) / 2));
                this.h = new RectF(D, 0.0f, this.i, this.j);
                int i4 = this.f1911m;
                matrix.postTranslate(((i4 * 3) / 2) + 0.0f, (fMin3 + (i4 * 2)) - ((D * 3) / 2));
            }
        } else {
            float fMin4 = Math.min(fMax, f - G);
            matrix.postRotate(90.0f);
            getMBorderMatrix().postRotate(90.0f);
            getMBorderMatrix().postTranslate((((r2 * 3) / 2) + fMin4) - ((D * 3) / 2), this.f1911m + 0.0f);
            setPadding(0, D, 0, 0);
            setGravity(17);
            this.h = new RectF(0.0f, D, this.i, this.j);
            float f5 = (this.f1911m * 3) / 2;
            matrix.postTranslate((fMin4 + f5) - ((D * 3) / 2), f5 + 0.0f);
        }
        RectF rectF = this.h;
        if (rectF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF = null;
        }
        rectF.left += (this.f1911m * 3) / 2;
        RectF rectF2 = this.h;
        if (rectF2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF2 = null;
        }
        rectF2.top += (this.f1911m * 3) / 2;
        RectF rectF3 = this.h;
        if (rectF3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF3 = null;
        }
        rectF3.right += (this.f1911m * 3) / 2;
        RectF rectF4 = this.h;
        if (rectF4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF4 = null;
        }
        rectF4.bottom += (this.f1911m * 3) / 2;
        setMBorderRoundRect(new RectF());
        RectF mBorderRoundRect = getMBorderRoundRect();
        RectF rectF5 = this.h;
        if (rectF5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF5 = null;
        }
        mBorderRoundRect.left = rectF5.left - (this.f1911m / 2);
        RectF mBorderRoundRect2 = getMBorderRoundRect();
        RectF rectF6 = this.h;
        if (rectF6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF6 = null;
        }
        mBorderRoundRect2.top = rectF6.top - (this.f1911m / 2);
        RectF mBorderRoundRect3 = getMBorderRoundRect();
        RectF rectF7 = this.h;
        if (rectF7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF7 = null;
        }
        mBorderRoundRect3.right = rectF7.right + (this.f1911m / 2);
        RectF mBorderRoundRect4 = getMBorderRoundRect();
        RectF rectF8 = this.h;
        if (rectF8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF8 = null;
        }
        mBorderRoundRect4.bottom = rectF8.bottom + (this.f1911m / 2);
        if (this.f1912t) {
            getMFillPaint().setShadowLayer(2.0f, 2.0f, 5.0f, this.s);
        }
        if (this.w && !this.b) {
            getMFillPaint().setColor(this.r);
            getMFillPaint().setStyle(Paint.Style.STROKE);
            getMFillPaint().setStrokeWidth(this.f1911m);
            getMPath().reset();
            Path mPath = getMPath();
            RectF mBorderRoundRect5 = getMBorderRoundRect();
            float f6 = this.a;
            int i5 = this.f1911m;
            mPath.addRoundRect(mBorderRoundRect5, (i5 / 2) + f6, f6 + (i5 / 2), Path.Direction.CW);
            if (this.y) {
                getMPath().addPath(getMBorderBubbleArrowPath(), getMBorderMatrix());
            }
            Canvas canvas2 = this.p;
            if (canvas2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                canvas2 = null;
            }
            canvas2.drawPath(getMPath(), getMFillPaint());
            if (this.z) {
                getMFillPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062421));
                getMFillPaint().setStyle(Paint.Style.STROKE);
                getMPath().reset();
                if (this.y) {
                    getMPath().addPath(getMBorderBubbleArrowPath(), getMBorderMatrix());
                }
                Path mPath2 = getMPath();
                RectF mBorderRoundRect6 = getMBorderRoundRect();
                float f7 = this.a;
                int i6 = this.f1911m;
                mPath2.addRoundRect(mBorderRoundRect6, (i6 / 2) + f7, f7 + (i6 / 2), Path.Direction.CW);
                Canvas canvas3 = this.p;
                if (canvas3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                    canvas3 = null;
                }
                canvas3.drawPath(getMPath(), getMFillPaint());
            }
        }
        getMPath().reset();
        Path mPath3 = getMPath();
        RectF rectF9 = this.h;
        if (rectF9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF9 = null;
        }
        float f8 = this.a;
        mPath3.addRoundRect(rectF9, f8, f8, Path.Direction.CW);
        if (this.y) {
            if (this.b) {
                getMPath().addPath(getMBubbleArrowPathFillet(), matrix);
            } else {
                getMPath().addPath(getMBubbleArrowPath(), matrix);
            }
        }
        if (this.b && this.w) {
            getMFillPaint().setStrokeWidth(this.f1911m);
            getMFillPaint().setXfermode(this.C);
            getMFillPaint().setColor(this.r);
            getMFillPaint().setStyle(Paint.Style.FILL_AND_STROKE);
            Canvas canvas4 = this.p;
            if (canvas4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                canvas4 = null;
            }
            canvas4.drawPath(getMPath(), getMFillPaint());
        }
        getMFillPaint().setXfermode(this.C);
        getMFillPaint().setColor(this.q);
        getMFillPaint().setStyle(Paint.Style.FILL);
        Canvas canvas5 = this.p;
        if (canvas5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
            canvas5 = null;
        }
        canvas5.drawPath(getMPath(), getMFillPaint());
        getMFillPaint().setXfermode(null);
        Bitmap bitmap2 = this.o;
        Intrinsics.checkNotNull(bitmap2);
        canvas.drawBitmap(bitmap2, D - UIUtils.dip2Px(getContext(), 1.4f), D - UIUtils.dip2Px(getContext(), 1.3f), (Paint) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r12, int r13) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C618970O9k.onMeasure(int, int):void");
    }
}
