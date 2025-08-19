package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.1HWV, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HWV extends AppCompatImageView {
    public int A;
    public float B;
    public float C;
    public final RectF D;
    public final RectF E;
    public final RectF F;
    public final RectF G;
    public final RectF H;
    public final PointF I;

    /* renamed from: J, reason: collision with root package name */
    public final PointF f4983J;
    public final PointF K;
    public final C1HWZ L;
    public RectF M;
    public C2363221HWb N;

    /* renamed from: O, reason: collision with root package name */
    public long f4984O;
    public View.OnLongClickListener P;
    public final C1H24 Q;
    public int a;
    public float b;
    public int c;
    public int d;
    public int e;
    public final Matrix f;
    public final Matrix g;
    public final Matrix h;
    public final Matrix i;
    public GestureDetector j;
    public ScaleGestureDetector k;
    public View.OnClickListener l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView.ScaleType f4985m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4986t;
    public boolean u;
    public boolean v;
    public boolean w;
    public float x;
    public float y;
    public int z;

    public int getDefaultAnimaDuring() {
        return 340;
    }

    public int getAnimaDuring() {
        return this.a;
    }

    public float getMaxScale() {
        return this.b;
    }

    public final void LJIIIIZZ() {
        if (!this.q) {
            RectF rectF = this.D;
            RectF rectF2 = this.F;
            RectF rectF3 = this.H;
            float f = rectF.left;
            float f2 = rectF2.left;
            if (f <= f2) {
                f = f2;
            }
            float f3 = rectF.right;
            float f4 = rectF2.right;
            if (f3 >= f4) {
                f3 = f4;
            }
            if (f > f3) {
                rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                return;
            }
            float f5 = rectF.top;
            float f6 = rectF2.top;
            if (f5 <= f6) {
                f5 = f6;
            }
            float f7 = rectF.bottom;
            float f8 = rectF2.bottom;
            if (f7 >= f8) {
                f7 = f8;
            }
            if (f5 > f7) {
                rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
            } else {
                rectF3.set(f, f5, f3, f7);
            }
        }
    }

    public final void LJIIJJI() {
        boolean z;
        this.h.set(this.f);
        this.h.postConcat(this.g);
        setImageMatrix(this.h);
        this.g.mapRect(this.F, this.E);
        boolean z2 = true;
        if (this.F.width() > this.D.width()) {
            z = true;
        } else {
            z = false;
        }
        this.v = z;
        if (this.F.height() <= this.D.height()) {
            z2 = false;
        }
        this.w = z2;
    }

    public final void LJIIZILJ() {
        if (!C0WPS.LIZ()) {
            if (this.F.width() < this.D.width()) {
                float fWidth = this.D.width() / this.F.width();
                this.y = fWidth;
                Matrix matrix = this.g;
                PointF pointF = this.I;
                matrix.postScale(fWidth, fWidth, pointF.x, pointF.y);
                LJIIJJI();
                LJIJ();
                return;
            }
            return;
        }
        if (this.F.height() >= this.D.height()) {
            return;
        }
        float fHeight = this.D.height() / this.F.height();
        this.y = fHeight;
        Matrix matrix2 = this.g;
        PointF pointF2 = this.I;
        matrix2.postScale(fHeight, fHeight, pointF2.x, pointF2.y);
        LJIIJJI();
        LJIJ();
    }

    public final void LJIJ() {
        Drawable drawable = getDrawable();
        this.E.set(0.0f, 0.0f, LJIILIIL(drawable), LJIIL(drawable));
        this.f.set(this.h);
        this.f.mapRect(this.E);
        this.B = this.E.width() / 2.0f;
        this.C = this.E.height() / 2.0f;
        this.y = 1.0f;
        this.z = 0;
        this.A = 0;
        this.g.reset();
    }

    public C2363221HWb getInfo() {
        RectF rectF = new RectF();
        int[] iArr = new int[2];
        iArr[0] = iArr[0] + getLeft();
        iArr[1] = iArr[1] + getTop();
        Object parent = getParent();
        while (true) {
            if (parent instanceof View) {
                View view = (View) parent;
                if (view.getId() == 16908290) {
                    break;
                }
                iArr[0] = iArr[0] - view.getScrollX();
                iArr[1] = iArr[1] - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
                iArr[0] = iArr[0] + view.getLeft();
                iArr[1] = iArr[1] + view.getTop();
                parent = view.getParent();
            } else {
                iArr[0] = (int) (iArr[0] + 0.5f);
                iArr[1] = (int) (iArr[1] + 0.5f);
                break;
            }
        }
        float f = iArr[0];
        RectF rectF2 = this.F;
        float f2 = rectF2.left + f;
        float f3 = iArr[1];
        rectF.set(f2, rectF2.top + f3, f + rectF2.right, f3 + rectF2.bottom);
        return new C2363221HWb(rectF, this.F, this.D, this.E, this.I, this.x, this.f4985m);
    }

    public final void LJIILLIIL() {
        float f;
        float f2;
        InterfaceC2363321HWl interfaceC2363321HWl;
        if (!this.o || !this.p) {
            return;
        }
        this.f.reset();
        this.g.reset();
        this.u = false;
        Drawable drawable = getDrawable();
        int width = getWidth();
        int height = getHeight();
        int iLJIILIIL = LJIILIIL(drawable);
        int iLJIIL = LJIIL(drawable);
        float f3 = iLJIILIIL;
        float f4 = iLJIIL;
        this.E.set(0.0f, 0.0f, f3, f4);
        int i = (width - iLJIILIIL) / 2;
        int i2 = (height - iLJIIL) / 2;
        if (iLJIILIIL > width) {
            f = width / f3;
        } else {
            f = 1.0f;
        }
        if (iLJIIL > height) {
            f2 = height / f4;
        } else {
            f2 = 1.0f;
        }
        if (f >= f2) {
            f = f2;
        }
        this.f.reset();
        this.f.postTranslate(i, i2);
        Matrix matrix = this.f;
        PointF pointF = this.I;
        matrix.postScale(f, f, pointF.x, pointF.y);
        this.f.mapRect(this.E);
        this.B = this.E.width() / 2.0f;
        this.C = this.E.height() / 2.0f;
        this.f4983J.set(this.I);
        this.K.set(this.f4983J);
        LJIIJJI();
        switch (C0X10.LIZ[this.f4985m.ordinal()]) {
            case 1:
                if (this.o && this.p) {
                    Drawable drawable2 = getDrawable();
                    int iLJIILIIL2 = LJIILIIL(drawable2);
                    int iLJIIL2 = LJIIL(drawable2);
                    float f5 = iLJIILIIL2;
                    if (f5 > this.D.width() || iLJIIL2 > this.D.height()) {
                        float fWidth = f5 / this.F.width();
                        float fHeight = iLJIIL2 / this.F.height();
                        if (fWidth <= fHeight) {
                            fWidth = fHeight;
                        }
                        this.y = fWidth;
                        Matrix matrix2 = this.g;
                        PointF pointF2 = this.I;
                        matrix2.postScale(fWidth, fWidth, pointF2.x, pointF2.y);
                        LJIIJJI();
                        LJIJ();
                        break;
                    }
                }
                break;
            case 2:
                if (this.F.width() < this.D.width() || this.F.height() < this.D.height()) {
                    float fWidth2 = this.D.width() / this.F.width();
                    float fHeight2 = this.D.height() / this.F.height();
                    if (fWidth2 <= fHeight2) {
                        fWidth2 = fHeight2;
                    }
                    this.y = fWidth2;
                    Matrix matrix3 = this.g;
                    PointF pointF3 = this.I;
                    matrix3.postScale(fWidth2, fWidth2, pointF3.x, pointF3.y);
                    LJIIJJI();
                    LJIJ();
                    break;
                }
                break;
            case 3:
                if (this.F.width() > this.D.width() || this.F.height() > this.D.height()) {
                    float fWidth3 = this.D.width() / this.F.width();
                    float fHeight3 = this.D.height() / this.F.height();
                    if (fWidth3 >= fHeight3) {
                        fWidth3 = fHeight3;
                    }
                    this.y = fWidth3;
                    Matrix matrix4 = this.g;
                    PointF pointF4 = this.I;
                    matrix4.postScale(fWidth3, fWidth3, pointF4.x, pointF4.y);
                    LJIIJJI();
                    LJIJ();
                    break;
                }
                break;
            case 4:
                LJIIZILJ();
                break;
            case 5:
                LJIIZILJ();
                float f6 = -this.F.top;
                this.A = (int) (this.A + f6);
                this.g.postTranslate(0.0f, f6);
                LJIIJJI();
                LJIJ();
                break;
            case 6:
                LJIIZILJ();
                float f7 = this.D.bottom - this.F.bottom;
                this.A = (int) (this.A + f7);
                this.g.postTranslate(0.0f, f7);
                LJIIJJI();
                LJIJ();
                break;
            case 7:
                float fWidth4 = this.D.width() / this.F.width();
                float fHeight4 = this.D.height() / this.F.height();
                Matrix matrix5 = this.g;
                PointF pointF5 = this.I;
                matrix5.postScale(fWidth4, fHeight4, pointF5.x, pointF5.y);
                LJIIJJI();
                LJIJ();
                break;
        }
        this.s = true;
        if (this.N != null && System.currentTimeMillis() - this.f4984O < this.e) {
            C2363221HWb c2363221HWb = this.N;
            if (this.s) {
                this.g.reset();
                LJIIJJI();
                this.y = 1.0f;
                this.z = 0;
                this.A = 0;
                C2363221HWb info = getInfo();
                float fWidth5 = c2363221HWb.LIZIZ.width() / info.LIZIZ.width();
                float fHeight5 = c2363221HWb.LIZIZ.height() / info.LIZIZ.height();
                if (fWidth5 >= fHeight5) {
                    fWidth5 = fHeight5;
                }
                RectF rectF = c2363221HWb.LIZ;
                float fWidth6 = rectF.left + (rectF.width() / 2.0f);
                RectF rectF2 = c2363221HWb.LIZ;
                float fHeight6 = rectF2.top + (rectF2.height() / 2.0f);
                this.g.reset();
                Matrix matrix6 = this.g;
                RectF rectF3 = this.E;
                matrix6.postTranslate(-rectF3.left, -rectF3.top);
                this.g.postTranslate(fWidth6 - (this.E.width() / 2.0f), fHeight6 - (this.E.height() / 2.0f));
                this.g.postScale(fWidth5, fWidth5, fWidth6, fHeight6);
                this.g.postRotate(c2363221HWb.LIZLLL, fWidth6, fHeight6);
                LJIIJJI();
                this.f4983J.set(fWidth6, fHeight6);
                this.K.set(fWidth6, fHeight6);
                C1HWZ c1hwz = this.L;
                PointF pointF6 = this.I;
                int i3 = (int) (pointF6.x - fWidth6);
                int i4 = (int) (pointF6.y - fHeight6);
                c1hwz.j = 0;
                c1hwz.k = 0;
                c1hwz.b.startScroll(0, 0, i3, i4, c1hwz.n.a);
                this.L.LIZJ(fWidth5, 1.0f);
                C1HWZ c1hwz2 = this.L;
                int i5 = (int) c2363221HWb.LIZLLL;
                c1hwz2.f.startScroll(i5, 0, -i5, 0, c1hwz2.n.a);
                if (c2363221HWb.LIZJ.width() < c2363221HWb.LIZIZ.width() || c2363221HWb.LIZJ.height() < c2363221HWb.LIZIZ.height()) {
                    float fWidth7 = c2363221HWb.LIZJ.width() / c2363221HWb.LIZIZ.width();
                    float fHeight7 = c2363221HWb.LIZJ.height() / c2363221HWb.LIZIZ.height();
                    if (fWidth7 > 1.0f) {
                        fWidth7 = 1.0f;
                    }
                    if (fHeight7 > 1.0f) {
                        fHeight7 = 1.0f;
                    }
                    ImageView.ScaleType scaleType = c2363221HWb.LJ;
                    if (scaleType == ImageView.ScaleType.FIT_START) {
                        interfaceC2363321HWl = new InterfaceC2363321HWl() { // from class: X.1HWi
                            @Override // X.InterfaceC2363321HWl
                            public final float LIZ() {
                                return this.LIZ.F.top;
                            }
                        };
                    } else if (scaleType == ImageView.ScaleType.FIT_END) {
                        interfaceC2363321HWl = new InterfaceC2363321HWl() { // from class: X.1HWh
                            @Override // X.InterfaceC2363321HWl
                            public final float LIZ() {
                                return this.LIZ.F.bottom;
                            }
                        };
                    } else {
                        interfaceC2363321HWl = new InterfaceC2363321HWl() { // from class: X.1HWd
                            @Override // X.InterfaceC2363321HWl
                            public final float LIZ() {
                                RectF rectF4 = this.LIZ.F;
                                return (rectF4.top + rectF4.bottom) / 2.0f;
                            }
                        };
                    }
                    C1HWZ c1hwz3 = this.L;
                    c1hwz3.e.startScroll((int) (fWidth7 * 10000.0f), (int) (fHeight7 * 10000.0f), (int) ((1.0f - fWidth7) * 10000.0f), (int) ((1.0f - fHeight7) * 10000.0f), this.a / 3);
                    c1hwz3.g = interfaceC2363321HWl;
                    Matrix matrix7 = this.i;
                    RectF rectF4 = this.F;
                    matrix7.setScale(fWidth7, fHeight7, (rectF4.left + rectF4.right) / 2.0f, interfaceC2363321HWl.LIZ());
                    this.i.mapRect(this.L.l, this.F);
                    this.M = this.L.l;
                }
                C1HWZ c1hwz4 = this.L;
                c1hwz4.a = true;
                TimonTransmit.android_view_View_post(c1hwz4.n, c1hwz4);
            } else {
                this.N = c2363221HWb;
                this.f4984O = System.currentTimeMillis();
            }
        }
        this.N = null;
        if (iLJIIL > iLJIILIIL * 3) {
            this.g.postTranslate(0.0f, -this.F.top);
            this.A = (int) (this.A - this.F.top);
            LJIIJJI();
        }
    }

    public void setAnimaDuring(int i) {
        this.a = i;
    }

    public void setMaxAnimFromWaiteTime(int i) {
        this.e = i;
    }

    public void setMaxScale(float f) {
        this.b = f;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.P = onLongClickListener;
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        super.setAdjustViewBounds(z);
        this.f4986t = z;
    }

    public void setInterpolator(Interpolator interpolator) {
        this.L.f4991m.LIZ = interpolator;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.n) {
            return true;
        }
        return LIZJ(i);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.n) {
            return true;
        }
        return LJ(i);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        RectF rectF = this.M;
        if (rectF != null) {
            canvas.clipRect(rectF);
            this.M = null;
        }
        super.draw(canvas);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ImageView.ScaleType scaleType2 = this.f4985m;
        this.f4985m = scaleType;
        if (scaleType2 != scaleType) {
            LJIILLIIL();
        }
    }

    public static int LJIIL(Drawable drawable) {
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicHeight <= 0) {
            int minimumHeight = drawable.getMinimumHeight();
            if (minimumHeight <= 0) {
                return drawable.getBounds().height();
            }
            return minimumHeight;
        }
        return intrinsicHeight;
    }

    public static int LJIILIIL(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            int minimumWidth = drawable.getMinimumWidth();
            if (minimumWidth <= 0) {
                return drawable.getBounds().width();
            }
            return minimumWidth;
        }
        return intrinsicWidth;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) throws Resources.NotFoundException {
        Drawable drawable;
        try {
            drawable = getResources().getDrawable(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.v.ima.pho36", "seimres2", "java/lang/Exception", ProfileManager.VERSION);
            drawable = null;
        }
        setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.v.ima.pho36", "com_bytedance_android_gamecp_business_gallery_view_image_PhotoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LIZJ(float f) {
        if (this.F.width() <= this.D.width()) {
            return false;
        }
        if (f < 0.0f && Math.round(this.F.left) - f >= this.D.left) {
            return false;
        }
        if (f > 0.0f && Math.round(this.F.right) - f <= this.D.right) {
            return false;
        }
        return true;
    }

    public final boolean LJ(float f) {
        if (this.F.height() <= this.D.height()) {
            return false;
        }
        if (f < 0.0f && Math.round(this.F.top) - f >= this.D.top) {
            return false;
        }
        if (f > 0.0f && Math.round(this.F.bottom) - f <= this.D.bottom) {
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        if (drawable == null) {
            this.o = false;
            return;
        }
        if ((drawable.getIntrinsicHeight() <= 0 || drawable.getIntrinsicWidth() <= 0) && ((drawable.getMinimumWidth() <= 0 || drawable.getMinimumHeight() <= 0) && (drawable.getBounds().width() <= 0 || drawable.getBounds().height() <= 0))) {
            return;
        }
        if (!this.o) {
            this.o = true;
        }
        LJIILLIIL();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener viewOnClickListenerC303160Bnj;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            viewOnClickListenerC303160Bnj = new C0E4J(this, onClickListener);
        } else {
            viewOnClickListenerC303160Bnj = onClickListener;
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            viewOnClickListenerC303160Bnj = new OnClickListenerDelegate(this, viewOnClickListenerC303160Bnj);
        }
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC303160Bnj = new AdViewOnClickDelegate(viewOnClickListenerC303160Bnj);
        } else {
            if (viewOnClickListenerC303160Bnj != null) {
            }
            super.setOnClickListener(viewOnClickListenerC303160Bnj);
            this.l = onClickListener;
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC303160Bnj = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC303160Bnj);
        }
        super.setOnClickListener(viewOnClickListenerC303160Bnj);
        this.l = onClickListener;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.1H24] */
    public C1HWV(Context context) {
        super(context, null, 0);
        this.e = LivePhotoEditExperiments.DEFAULT;
        this.f = new Matrix();
        this.g = new Matrix();
        this.h = new Matrix();
        this.i = new Matrix();
        this.r = false;
        this.y = 1.0f;
        this.D = new RectF();
        this.E = new RectF();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new PointF();
        this.f4983J = new PointF();
        this.K = new PointF();
        this.L = new C1HWZ(this);
        ScaleGestureDetector.OnScaleGestureListener onScaleGestureListener = new ScaleGestureDetector.OnScaleGestureListener() { // from class: X.1H22
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                C1HWV c1hwv = this.a;
                float f = c1hwv.y * scaleFactor;
                c1hwv.y = f;
                if (f > 1.0f) {
                    c1hwv.u = true;
                } else {
                    c1hwv.u = false;
                }
                c1hwv.g.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                this.a.LJIIJJI();
                return true;
            }
        };
        this.Q = new Runnable() { // from class: X.1H24
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1HWV c1hwv = this.a;
                View.OnClickListener onClickListener = c1hwv.l;
                if (onClickListener != null) {
                    onClickListener.onClick(c1hwv);
                }
            }
        };
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.1HWX
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                C1HWV c1hwv = this.a;
                c1hwv.q = false;
                c1hwv.n = false;
                TimonTransmit.android_view_View_removeCallbacks(c1hwv, c1hwv.Q);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                C1HWV c1hwv = this.a;
                View.OnLongClickListener onLongClickListener = c1hwv.P;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(c1hwv);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                C1HWV c1hwv = this.a;
                TimonTransmit.android_view_View_postDelayed(c1hwv, c1hwv.Q, 250L);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                float f;
                float f2;
                this.a.L.LIZIZ();
                RectF rectF = this.a.F;
                float fWidth = rectF.left + (rectF.width() / 2.0f);
                RectF rectF2 = this.a.F;
                float fHeight = rectF2.top + (rectF2.height() / 2.0f);
                this.a.f4983J.set(fWidth, fHeight);
                this.a.K.set(fWidth, fHeight);
                C1HWV c1hwv = this.a;
                c1hwv.z = 0;
                c1hwv.A = 0;
                if (c1hwv.u) {
                    f = c1hwv.y;
                    f2 = 1.0f;
                } else {
                    f = c1hwv.y;
                    f2 = c1hwv.b;
                    c1hwv.f4983J.set(motionEvent.getX(), motionEvent.getY());
                }
                this.a.i.reset();
                C1HWV c1hwv2 = this.a;
                Matrix matrix = c1hwv2.i;
                RectF rectF3 = c1hwv2.E;
                matrix.postTranslate(-rectF3.left, -rectF3.top);
                C1HWV c1hwv3 = this.a;
                Matrix matrix2 = c1hwv3.i;
                PointF pointF = c1hwv3.K;
                matrix2.postTranslate(pointF.x, pointF.y);
                C1HWV c1hwv4 = this.a;
                c1hwv4.i.postTranslate(-c1hwv4.B, -c1hwv4.C);
                C1HWV c1hwv5 = this.a;
                Matrix matrix3 = c1hwv5.i;
                float f3 = c1hwv5.x;
                PointF pointF2 = c1hwv5.K;
                matrix3.postRotate(f3, pointF2.x, pointF2.y);
                C1HWV c1hwv6 = this.a;
                Matrix matrix4 = c1hwv6.i;
                PointF pointF3 = c1hwv6.f4983J;
                matrix4.postScale(f2, f2, pointF3.x, pointF3.y);
                this.a.i.postTranslate(r6.z, r6.A);
                C1HWV c1hwv7 = this.a;
                c1hwv7.i.mapRect(c1hwv7.G, c1hwv7.E);
                C1HWV c1hwv8 = this.a;
                c1hwv8.LJIIJ(c1hwv8.G);
                C1HWV c1hwv9 = this.a;
                c1hwv9.u = !c1hwv9.u;
                c1hwv9.L.LIZJ(f, f2);
                C1HWZ c1hwz = this.a.L;
                c1hwz.a = true;
                TimonTransmit.android_view_View_post(c1hwz.n, c1hwz);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                float f3;
                float f4;
                int i;
                float fAbs;
                int i2;
                int i3;
                int i4;
                float fAbs2;
                int i5;
                int i6;
                C1HWV c1hwv = this.a;
                if (c1hwv.n) {
                    return false;
                }
                if ((!c1hwv.v && !c1hwv.w) || c1hwv.L.a) {
                    return false;
                }
                if (Math.round(c1hwv.F.left) < this.a.D.left && Math.round(r1.F.right) > this.a.D.right) {
                    f3 = f;
                } else {
                    f3 = 0.0f;
                }
                if (Math.round(this.a.F.top) < this.a.D.top && Math.round(r1.F.bottom) > this.a.D.bottom) {
                    f4 = f2;
                } else {
                    f4 = 0.0f;
                }
                this.a.getClass();
                C1HWV c1hwv2 = this.a;
                float f5 = c1hwv2.x;
                float f6 = f5 % 90.0f;
                if (f6 != 0.0f) {
                    float f7 = ((int) (f5 / 90.0f)) * 90;
                    if (f6 > 45.0f) {
                        f7 += 90.0f;
                    } else if (f6 < -45.0f) {
                        f7 -= 90.0f;
                    }
                    C1HWZ c1hwz = c1hwv2.L;
                    int i7 = (int) f5;
                    c1hwz.f.startScroll(i7, 0, ((int) f7) - i7, 0, c1hwz.n.a);
                    this.a.x = f7;
                }
                C1HWV c1hwv3 = this.a;
                c1hwv3.LJIIJ(c1hwv3.F);
                C1HWZ c1hwz2 = this.a.L;
                c1hwz2.getClass();
                if (f3 < 0.0f) {
                    i = UserPublishActiveness.INVALID_VALUE;
                } else {
                    i = 0;
                }
                c1hwz2.h = i;
                C1HWV c1hwv4 = c1hwz2.n;
                if (f3 > 0.0f) {
                    fAbs = Math.abs(c1hwv4.F.left);
                } else {
                    fAbs = c1hwv4.F.right - c1hwv4.D.right;
                }
                int i8 = (int) fAbs;
                if (f3 < 0.0f) {
                    i2 = UserPublishActiveness.INVALID_VALUE - i8;
                    i3 = UserPublishActiveness.INVALID_VALUE;
                    i8 = UserPublishActiveness.INVALID_VALUE - i2;
                } else {
                    i2 = 0;
                    i3 = i8;
                }
                if (f4 < 0.0f) {
                    i4 = UserPublishActiveness.INVALID_VALUE;
                } else {
                    i4 = 0;
                }
                c1hwz2.i = i4;
                C1HWV c1hwv5 = c1hwz2.n;
                if (f4 > 0.0f) {
                    fAbs2 = Math.abs(c1hwv5.F.top);
                } else {
                    fAbs2 = c1hwv5.F.bottom - c1hwv5.D.bottom;
                }
                int i9 = (int) fAbs2;
                if (f4 < 0.0f) {
                    i5 = UserPublishActiveness.INVALID_VALUE - i9;
                    i6 = UserPublishActiveness.INVALID_VALUE;
                    i9 = UserPublishActiveness.INVALID_VALUE - i5;
                } else {
                    i5 = 0;
                    i6 = i9;
                }
                if (f3 == 0.0f) {
                    i2 = 0;
                    i3 = 0;
                }
                if (f4 == 0.0f) {
                    i5 = 0;
                    i6 = 0;
                }
                OverScroller overScroller = c1hwz2.c;
                int i10 = c1hwz2.h;
                int i11 = c1hwz2.i;
                int i12 = (int) f3;
                int i13 = (int) f4;
                int iAbs = Math.abs(i8);
                int i14 = c1hwz2.n.c;
                if (iAbs < i14 * 2) {
                    i14 = 0;
                }
                int iAbs2 = Math.abs(i9);
                int i15 = c1hwz2.n.c;
                if (iAbs2 < i15 * 2) {
                    i15 = 0;
                }
                overScroller.fling(i10, i11, i12, i13, i2, i3, i5, i6, i14, i15);
                C1HWZ c1hwz3 = this.a.L;
                c1hwz3.a = true;
                TimonTransmit.android_view_View_post(c1hwz3.n, c1hwz3);
                return super.onFling(motionEvent, motionEvent2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                C1HWZ c1hwz = this.a.L;
                if (c1hwz.a) {
                    c1hwz.LIZIZ();
                }
                if (this.a.LIZJ(f)) {
                    if (f < 0.0f) {
                        C1HWV c1hwv = this.a;
                        float f3 = c1hwv.F.left;
                        if (f3 - f > c1hwv.D.left) {
                            f = f3;
                        }
                    }
                    if (f > 0.0f) {
                        C1HWV c1hwv2 = this.a;
                        float f4 = c1hwv2.F.right;
                        float f5 = f4 - f;
                        float f6 = c1hwv2.D.right;
                        if (f5 < f6) {
                            f = f4 - f6;
                        }
                    }
                    this.a.g.postTranslate(-f, 0.0f);
                    this.a.z = (int) (r1.z - f);
                } else {
                    C1HWV c1hwv3 = this.a;
                    if (c1hwv3.v || c1hwv3.n || c1hwv3.q) {
                        c1hwv3.LJIIIIZZ();
                        C1HWV c1hwv4 = this.a;
                        if (!c1hwv4.n) {
                            if (f < 0.0f) {
                                float f7 = c1hwv4.F.left;
                                float f8 = f7 - f;
                                float f9 = c1hwv4.H.left;
                                if (f8 > f9) {
                                    f *= Math.abs(Math.abs(f7 - f9) - c1hwv4.d) / c1hwv4.d;
                                }
                            }
                            if (f > 0.0f) {
                                C1HWV c1hwv5 = this.a;
                                float f10 = c1hwv5.F.right;
                                float f11 = f10 - f;
                                float f12 = c1hwv5.H.right;
                                if (f11 < f12) {
                                    f *= Math.abs(Math.abs(f10 - f12) - c1hwv5.d) / c1hwv5.d;
                                }
                            }
                        }
                        C1HWV c1hwv6 = this.a;
                        c1hwv6.z = (int) (c1hwv6.z - f);
                        c1hwv6.g.postTranslate(-f, 0.0f);
                        this.a.q = true;
                    }
                }
                if (this.a.LJ(f2)) {
                    if (f2 < 0.0f) {
                        C1HWV c1hwv7 = this.a;
                        float f13 = c1hwv7.F.top;
                        if (f13 - f2 > c1hwv7.D.top) {
                            f2 = f13;
                        }
                    }
                    if (f2 > 0.0f) {
                        C1HWV c1hwv8 = this.a;
                        float f14 = c1hwv8.F.bottom;
                        float f15 = f14 - f2;
                        float f16 = c1hwv8.D.bottom;
                        if (f15 < f16) {
                            f2 = f14 - f16;
                        }
                    }
                    this.a.g.postTranslate(0.0f, -f2);
                    this.a.A = (int) (r1.A - f2);
                } else {
                    C1HWV c1hwv9 = this.a;
                    if (c1hwv9.w || c1hwv9.q || c1hwv9.n) {
                        c1hwv9.LJIIIIZZ();
                        C1HWV c1hwv10 = this.a;
                        if (!c1hwv10.n) {
                            if (f2 < 0.0f) {
                                float f17 = c1hwv10.F.top;
                                float f18 = f17 - f2;
                                float f19 = c1hwv10.H.top;
                                if (f18 > f19) {
                                    f2 *= Math.abs(Math.abs(f17 - f19) - c1hwv10.d) / c1hwv10.d;
                                }
                            }
                            if (f2 > 0.0f) {
                                C1HWV c1hwv11 = this.a;
                                float f20 = c1hwv11.F.bottom;
                                float f21 = f20 - f2;
                                float f22 = c1hwv11.H.bottom;
                                if (f21 < f22) {
                                    f2 *= Math.abs(Math.abs(f20 - f22) - c1hwv11.d) / c1hwv11.d;
                                }
                            }
                        }
                        this.a.g.postTranslate(0.0f, -f2);
                        C1HWV c1hwv12 = this.a;
                        c1hwv12.A = (int) (c1hwv12.A - f2);
                        c1hwv12.q = true;
                    }
                }
                this.a.LJIIJJI();
                return true;
            }
        };
        super.setScaleType(ImageView.ScaleType.MATRIX);
        if (this.f4985m == null) {
            this.f4985m = ImageView.ScaleType.CENTER_INSIDE;
        }
        this.j = new GestureDetector(getContext(), simpleOnGestureListener);
        this.k = new ScaleGestureDetector(getContext(), onScaleGestureListener);
        float f = getResources().getDisplayMetrics().density;
        this.c = (int) (30.0f * f);
        this.d = (int) (f * 140.0f);
        this.a = 340;
        this.b = 2.5f;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(android.graphics.RectF r13) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HWV.LJIIJ(android.graphics.RectF):void");
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.r) {
            int actionMasked = motionEvent.getActionMasked();
            if (motionEvent.getPointerCount() >= 2) {
                this.n = true;
            }
            GestureDetector gestureDetector = this.j;
            if (gestureDetector != null) {
                gestureDetector.onTouchEvent(motionEvent);
            }
            ScaleGestureDetector scaleGestureDetector = this.k;
            if (scaleGestureDetector != null) {
                scaleGestureDetector.onTouchEvent(motionEvent);
            }
            if (actionMasked == 1 || actionMasked == 3) {
                C1HWZ c1hwz = this.L;
                if (!c1hwz.a) {
                    float f = this.x;
                    float f2 = f % 90.0f;
                    if (f2 != 0.0f) {
                        float f3 = ((int) (f / 90.0f)) * 90;
                        if (f2 > 45.0f) {
                            f3 += 90.0f;
                        } else if (f2 < -45.0f) {
                            f3 -= 90.0f;
                        }
                        int i = (int) f;
                        c1hwz.f.startScroll(i, 0, ((int) f3) - i, 0, c1hwz.n.a);
                        this.x = f3;
                    }
                    float f4 = this.y;
                    float f5 = 1.0f;
                    if (f4 < 1.0f) {
                        this.L.LIZJ(f4, 1.0f);
                    } else {
                        f5 = this.b;
                        if (f4 > f5) {
                            this.L.LIZJ(f4, f5);
                        }
                        RectF rectF = this.F;
                        float fWidth = rectF.left + (rectF.width() / 2.0f);
                        RectF rectF2 = this.F;
                        float fHeight = rectF2.top + (rectF2.height() / 2.0f);
                        this.f4983J.set(fWidth, fHeight);
                        this.K.set(fWidth, fHeight);
                        this.z = 0;
                        this.A = 0;
                        this.i.reset();
                        Matrix matrix = this.i;
                        RectF rectF3 = this.E;
                        matrix.postTranslate(-rectF3.left, -rectF3.top);
                        this.i.postTranslate(fWidth - this.B, fHeight - this.C);
                        this.i.postScale(f4, f4, fWidth, fHeight);
                        this.i.postRotate(this.x, fWidth, fHeight);
                        this.i.mapRect(this.G, this.E);
                        LJIIJ(this.G);
                        C1HWZ c1hwz2 = this.L;
                        c1hwz2.a = true;
                        TimonTransmit.android_view_View_post(c1hwz2.n, c1hwz2);
                    }
                    f4 = f5;
                    RectF rectF4 = this.F;
                    float fWidth2 = rectF4.left + (rectF4.width() / 2.0f);
                    RectF rectF22 = this.F;
                    float fHeight2 = rectF22.top + (rectF22.height() / 2.0f);
                    this.f4983J.set(fWidth2, fHeight2);
                    this.K.set(fWidth2, fHeight2);
                    this.z = 0;
                    this.A = 0;
                    this.i.reset();
                    Matrix matrix2 = this.i;
                    RectF rectF32 = this.E;
                    matrix2.postTranslate(-rectF32.left, -rectF32.top);
                    this.i.postTranslate(fWidth2 - this.B, fHeight2 - this.C);
                    this.i.postScale(f4, f4, fWidth2, fHeight2);
                    this.i.postRotate(this.x, fWidth2, fHeight2);
                    this.i.mapRect(this.G, this.E);
                    LJIIJ(this.G);
                    C1HWZ c1hwz22 = this.L;
                    c1hwz22.a = true;
                    TimonTransmit.android_view_View_post(c1hwz22.n, c1hwz22);
                }
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.o) {
            super.onMeasure(i, i2);
            return;
        }
        Drawable drawable = getDrawable();
        int iLJIILIIL = LJIILIIL(drawable);
        int iLJIIL = LJIIL(drawable);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        int i3 = layoutParams.width;
        if (i3 != -1 ? !(mode == 1073741824 || (mode == Integer.MIN_VALUE && iLJIILIIL > size)) : mode == 0) {
            size = iLJIILIIL;
        }
        int i4 = layoutParams.height;
        if (i4 != -1 ? !(mode2 == 1073741824 || (mode2 == Integer.MIN_VALUE && iLJIIL > size2)) : mode2 == 0) {
            size2 = iLJIIL;
        }
        if (this.f4986t) {
            float f = iLJIILIIL;
            float f2 = iLJIIL;
            float f3 = size;
            float f4 = size2;
            if (f / f2 != f3 / f4) {
                float f5 = f4 / f2;
                float f6 = f3 / f;
                if (f5 >= f6) {
                    f5 = f6;
                }
                if (i3 != -1) {
                    size = (int) (f * f5);
                }
                if (i4 != -1) {
                    size2 = (int) (f2 * f5);
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.D.set(0.0f, 0.0f, i, i2);
        this.I.set(i / 2, i2 / 2);
        if (!this.p) {
            this.p = true;
            LJIILLIIL();
        }
    }
}
