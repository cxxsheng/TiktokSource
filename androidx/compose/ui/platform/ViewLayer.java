package androidx.compose.ui.platform;

import X.C0EUY;
import X.C0EYM;
import X.C0F40;
import X.C0F47;
import X.C0F73;
import X.C0F8N;
import X.C0F8Q;
import X.C0FB9;
import X.C0FM1;
import X.C0FMA;
import X.C0FMB;
import X.C0FMN;
import X.C0FMV;
import X.C0FN2;
import X.C0FN3;
import X.C0FNA;
import X.C0XNL;
import X.C369590EUg;
import X.C386410Eyi;
import X.C387000Ezf;
import X.C387380F0r;
import X.C392330FJs;
import X.C392700FLd;
import X.C393060FMn;
import X.InterfaceC371120Ea3;
import X.InterfaceC372460EcD;
import X.InterfaceC392340FJt;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.ui.platform.ViewLayer;
import androidx.compose.ui.unit.LayoutDirection;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ViewLayer extends View implements InterfaceC392340FJt {
    public static final Function2<View, Matrix, Unit> p = AFLambdaS421S0000000_8.get$arr$(39);
    public static final C0FMV q = new ViewOutlineProvider() { // from class: X.0FMV
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            Outline outlineLIZIZ = ((ViewLayer) view).e.LIZIZ();
            Intrinsics.checkNotNull(outlineLIZIZ);
            outline.set(outlineLIZIZ);
        }
    };
    public static Method r;
    public static Field s;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f5086t;
    public static boolean u;
    public final AndroidComposeView a;
    public final C0FM1 b;
    public Function1<? super InterfaceC372460EcD, Unit> c;
    public Function0<Unit> d;
    public final C0F8N e;
    public boolean f;
    public Rect g;
    public boolean h;
    public boolean i;
    public final C0FN2 j;
    public final C0FMA<View> k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5087m;
    public final long n;
    public int o;

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final C0FM1 getContainer() {
        return this.b;
    }

    public long getLayerId() {
        return this.n;
    }

    public final AndroidComposeView getOwnerView() {
        return this.a;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f5087m;
    }

    @Override // X.InterfaceC392340FJt
    public final void LIZJ() {
        if (this.h && !u) {
            C0FMB.LIZ(this);
            setInvalidated(false);
        }
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return C0FN3.LIZ(this.a);
        }
        return -1L;
    }

    private final C0F8Q getManualClipPath() {
        if (getClipToOutline()) {
            C0F8N c0f8n = this.e;
            if (!(!c0f8n.LJIIIIZZ)) {
                c0f8n.LJ();
                return c0f8n.LJI;
            }
            return null;
        }
        return null;
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    @Override // android.view.View, X.InterfaceC392340FJt
    public final void invalidate() {
        if (!this.h) {
            setInvalidated(true);
            super.invalidate();
            this.a.invalidate();
        }
    }

    public final void LJIIIZ() {
        Rect rect;
        if (this.f) {
            Rect rect2 = this.g;
            if (rect2 == null) {
                this.g = new Rect(0, 0, getWidth(), getHeight());
            } else {
                Intrinsics.checkNotNull(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.g;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC392340FJt
    public final void destroy() {
        setInvalidated(false);
        AndroidComposeView androidComposeView = this.a;
        androidComposeView.x = true;
        this.c = null;
        this.d = null;
        C0FMN<InterfaceC392340FJt> c0fmn = androidComposeView.L1;
        while (true) {
            Reference<? extends InterfaceC392340FJt> referencePoll = c0fmn.LIZIZ.poll();
            if (referencePoll != null) {
                c0fmn.LIZ.LJIIJJI(referencePoll);
            } else {
                c0fmn.LIZ.LIZIZ(new WeakReference(this, c0fmn.LIZIZ));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this.b, this);
                return;
            }
        }
    }

    private final void setInvalidated(boolean z) {
        if (z != this.h) {
            this.h = z;
            this.a.LJJII(this, z);
        }
    }

    public final void setCameraDistancePx(float f) {
        setCameraDistance(f * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // X.InterfaceC392340FJt
    public final void LIZLLL(InterfaceC372460EcD interfaceC372460EcD) {
        boolean z;
        if (getElevation() > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        if (z) {
            interfaceC372460EcD.LJIILJJIL();
        }
        this.b.LIZ(interfaceC372460EcD, this, getDrawingTime());
        if (this.i) {
            interfaceC372460EcD.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC392340FJt
    public final void LJ(long j) {
        int i = (int) (j >> 32);
        if (i != getLeft()) {
            offsetLeftAndRight(i - getLeft());
            this.k.LIZJ();
        }
        int iLIZJ = C387380F0r.LIZJ(j);
        if (iLIZJ != getTop()) {
            offsetTopAndBottom(iLIZJ - getTop());
            this.k.LIZJ();
        }
    }

    @Override // X.InterfaceC392340FJt
    public final boolean LJIIIIZZ(long j) {
        float fLIZLLL = C0EYM.LIZLLL(j);
        float fLJ = C0EYM.LJ(j);
        if (this.f) {
            if (0.0f <= fLIZLLL && fLIZLLL < getWidth() && 0.0f <= fLJ && fLJ < getHeight()) {
                return true;
            }
            return false;
        }
        if (!getClipToOutline()) {
            return true;
        }
        return this.e.LIZJ(j);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        C0FN2 c0fn2 = this.j;
        C392700FLd c392700FLd = c0fn2.LIZ;
        Canvas canvas2 = c392700FLd.LIZ;
        c392700FLd.LIZ = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z = false;
        } else {
            c392700FLd.save();
            this.e.LIZ(c392700FLd);
            z = true;
        }
        Function1<? super InterfaceC372460EcD, Unit> function1 = this.c;
        if (function1 != null) {
            function1.invoke(c392700FLd);
        }
        if (z) {
            c392700FLd.restore();
        }
        c0fn2.LIZ.LIZ = canvas2;
        setInvalidated(false);
    }

    @Override // android.view.View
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

    @Override // X.InterfaceC392340FJt
    public final void LJII(long j) {
        C0FMV c0fmv;
        int i = (int) (j >> 32);
        int iLIZIZ = C0F47.LIZIZ(j);
        if (i != getWidth() || iLIZIZ != getHeight()) {
            float f = i;
            setPivotX(C0F73.LIZ(this.l) * f);
            float f2 = iLIZIZ;
            setPivotY(C0F73.LIZIZ(this.l) * f2);
            C0F8N c0f8n = this.e;
            long jLIZ = C386410Eyi.LIZ(f, f2);
            if (!C387000Ezf.LIZ(c0f8n.LIZLLL, jLIZ)) {
                c0f8n.LIZLLL = jLIZ;
                c0f8n.LJII = true;
            }
            if (this.e.LIZIZ() != null) {
                c0fmv = q;
            } else {
                c0fmv = null;
            }
            setOutlineProvider(c0fmv);
            layout(getLeft(), getTop(), getLeft() + i, getTop() + iLIZIZ);
            LJIIIZ();
            this.k.LIZJ();
        }
    }

    @Override // X.InterfaceC392340FJt
    public final void LIZ(Function0 function0, Function1 function1) {
        this.b.addView(this);
        this.f = false;
        this.i = false;
        int i = C0F73.LIZJ;
        this.l = C0F73.LIZIZ;
        this.c = function1;
        this.d = function0;
    }

    @Override // X.InterfaceC392340FJt
    public final long LIZIZ(long j, boolean z) {
        if (z) {
            float[] fArrLIZ = this.k.LIZ(this);
            if (fArrLIZ != null) {
                return C0EUY.LIZJ(j, fArrLIZ);
            }
            int i = C0EYM.LJ;
            return C0EYM.LIZJ;
        }
        return C0EUY.LIZJ(j, this.k.LIZIZ(this));
    }

    @Override // X.InterfaceC392340FJt
    public final void LJI(C369590EUg c369590EUg, boolean z) {
        if (z) {
            float[] fArrLIZ = this.k.LIZ(this);
            if (fArrLIZ != null) {
                C0EUY.LIZLLL(fArrLIZ, c369590EUg);
                return;
            } else {
                c369590EUg.LIZJ(0.0f, 0.0f, 0.0f, 0.0f);
                return;
            }
        }
        C0EUY.LIZLLL(this.k.LIZIZ(this), c369590EUg);
    }

    @Override // X.InterfaceC392340FJt
    public final void LJFF(C392330FJs c392330FJs, LayoutDirection layoutDirection, InterfaceC371120Ea3 interfaceC371120Ea3) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Function0<Unit> function0;
        C0FMV c0fmv;
        boolean z5;
        int i = c392330FJs.a | this.o;
        if ((i & 4096) != 0) {
            long j = c392330FJs.n;
            this.l = j;
            setPivotX(C0F73.LIZ(j) * getWidth());
            setPivotY(C0F73.LIZIZ(this.l) * getHeight());
        }
        if ((i & 1) != 0) {
            setScaleX(c392330FJs.b);
        }
        if ((i & 2) != 0) {
            setScaleY(c392330FJs.c);
        }
        if ((i & 4) != 0) {
            setAlpha(c392330FJs.d);
        }
        if ((i & 8) != 0) {
            setTranslationX(c392330FJs.e);
        }
        if ((i & 16) != 0) {
            setTranslationY(c392330FJs.f);
        }
        if ((i & 32) != 0) {
            setElevation(c392330FJs.g);
        }
        if ((i & 1024) != 0) {
            setRotation(c392330FJs.l);
        }
        if ((i & 256) != 0) {
            setRotationX(c392330FJs.j);
        }
        if ((i & 512) != 0) {
            setRotationY(c392330FJs.k);
        }
        if ((i & 2048) != 0) {
            setCameraDistancePx(c392330FJs.f1547m);
        }
        boolean z6 = true;
        if (getManualClipPath() != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z7 = c392330FJs.p;
        if (z7 && c392330FJs.o != C0F40.LIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 24576) != 0) {
            if (z7 && c392330FJs.o == C0F40.LIZ) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.f = z5;
            LJIIIZ();
            setClipToOutline(z2);
        }
        boolean zLIZLLL = this.e.LIZLLL(c392330FJs.o, c392330FJs.d, z2, c392330FJs.g, layoutDirection, interfaceC371120Ea3);
        C0F8N c0f8n = this.e;
        if (c0f8n.LJII) {
            if (c0f8n.LIZIZ() != null) {
                c0fmv = q;
            } else {
                c0fmv = null;
            }
            setOutlineProvider(c0fmv);
        }
        if (getManualClipPath() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3 || (z3 && zLIZLLL)) {
            invalidate();
        }
        if (!this.i && getElevation() > 0.0f && (function0 = this.d) != null) {
            function0.invoke();
        }
        if ((i & 7963) != 0) {
            this.k.LIZJ();
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            if ((i & 64) != 0) {
                C0FNA.LIZ.LIZ(this, C0FB9.LJII(c392330FJs.h));
            }
            if ((i & 128) != 0) {
                C0FNA.LIZ.LIZIZ(this, C0FB9.LJII(c392330FJs.i));
            }
            if (i2 >= 31 && (131072 & i) != 0) {
                C393060FMn.LIZ.LIZ(this, c392330FJs.s);
            }
        }
        if ((i & 32768) != 0) {
            int i3 = c392330FJs.q;
            if (i3 == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                setLayerType(2, null);
            } else if (i3 == 2) {
                setLayerType(0, null);
                z6 = false;
            } else {
                setLayerType(0, null);
            }
            this.f5087m = z6;
        }
        this.o = c392330FJs.a;
    }

    public ViewLayer(AndroidComposeView androidComposeView, C0FM1 c0fm1, Function1<? super InterfaceC372460EcD, Unit> function1, Function0<Unit> function0) {
        super(androidComposeView.getContext());
        this.a = androidComposeView;
        this.b = c0fm1;
        this.c = function1;
        this.d = function0;
        this.e = new C0F8N(androidComposeView.getDensity());
        this.j = new C0FN2();
        this.k = new C0FMA<>(p);
        this.l = C0F73.LIZIZ;
        this.f5087m = true;
        setWillNotDraw(false);
        c0fm1.addView(this);
        this.n = View.generateViewId();
    }
}
