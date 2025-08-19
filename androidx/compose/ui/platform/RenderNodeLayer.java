package androidx.compose.ui.platform;

import X.C0EUY;
import X.C0EYM;
import X.C0F40;
import X.C0F47;
import X.C0F73;
import X.C0F8N;
import X.C0FB8;
import X.C0FB9;
import X.C0FEF;
import X.C0FJN;
import X.C0FMA;
import X.C0FMN;
import X.C0FN2;
import X.C369590EUg;
import X.C386410Eyi;
import X.C387000Ezf;
import X.C387380F0r;
import X.C392330FJs;
import X.C393100FMr;
import X.InterfaceC371120Ea3;
import X.InterfaceC372460EcD;
import X.InterfaceC392340FJt;
import X.InterfaceC392920FLz;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.View;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class RenderNodeLayer implements InterfaceC392340FJt {
    public static final Function2<InterfaceC392920FLz, Matrix, Unit> n = AFLambdaS421S0000000_8.get$arr$(38);
    public final AndroidComposeView a;
    public Function1<? super InterfaceC372460EcD, Unit> b;
    public Function0<Unit> c;
    public boolean d;
    public final C0F8N e;
    public boolean f;
    public boolean g;
    public C0FJN h;
    public final C0FMA<InterfaceC392920FLz> i = new C0FMA<>(n);
    public final C0FN2 j = new C0FN2();
    public long k = C0F73.LIZIZ;
    public final InterfaceC392920FLz l;

    /* renamed from: m, reason: collision with root package name */
    public int f5085m;

    @Override // X.InterfaceC392340FJt
    public final void invalidate() {
        if (!this.d && !this.f) {
            this.a.invalidate();
            LJIIIZ(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    @Override // X.InterfaceC392340FJt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r4 = this;
            boolean r0 = r4.d
            if (r0 != 0) goto Lc
            X.0FLz r0 = r4.l
            boolean r0 = r0.LJIILLIIL()
            if (r0 != 0) goto L30
        Lc:
            X.0FLz r0 = r4.l
            boolean r0 = r0.LJIILL()
            if (r0 == 0) goto L31
            X.0F8N r1 = r4.e
            boolean r0 = r1.LJIIIIZZ
            r0 = r0 ^ 1
            if (r0 != 0) goto L31
            r1.LJ()
            X.0F8Q r3 = r1.LJI
        L21:
            kotlin.jvm.functions.Function1<? super X.0EcD, kotlin.Unit> r2 = r4.b
            if (r2 == 0) goto L2c
            X.0FLz r1 = r4.l
            X.0FN2 r0 = r4.j
            r1.LJIILIIL(r0, r3, r2)
        L2c:
            r0 = 0
            r4.LJIIIZ(r0)
        L30:
            return
        L31:
            r3 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.RenderNodeLayer.LIZJ():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC392340FJt
    public final void destroy() {
        if (this.l.LJIILLIIL()) {
            this.l.LJIIZILJ();
        }
        this.b = null;
        this.c = null;
        this.f = true;
        LJIIIZ(false);
        AndroidComposeView androidComposeView = this.a;
        androidComposeView.x = true;
        if (androidComposeView.D != null) {
            Function2<View, Matrix, Unit> function2 = ViewLayer.p;
        }
        C0FMN<InterfaceC392340FJt> c0fmn = androidComposeView.L1;
        while (true) {
            Reference<? extends InterfaceC392340FJt> referencePoll = c0fmn.LIZIZ.poll();
            if (referencePoll != null) {
                c0fmn.LIZ.LJIIJJI(referencePoll);
            } else {
                c0fmn.LIZ.LIZIZ(new WeakReference(this, c0fmn.LIZIZ));
                return;
            }
        }
    }

    public final void LJIIIZ(boolean z) {
        if (z != this.d) {
            this.d = z;
            this.a.LJJII(this, z);
        }
    }

    @Override // X.InterfaceC392340FJt
    public final void LJ(long j) {
        int left = this.l.getLeft();
        int top = this.l.getTop();
        int i = (int) (j >> 32);
        int iLIZJ = C387380F0r.LIZJ(j);
        if (left != i || top != iLIZJ) {
            if (left != i) {
                this.l.LJ(i - left);
            }
            if (top != iLIZJ) {
                this.l.LJJ(iLIZJ - top);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                C393100FMr.LIZ.LIZ(this.a);
            } else {
                this.a.invalidate();
            }
            this.i.LIZJ();
        }
    }

    @Override // X.InterfaceC392340FJt
    public final void LJII(long j) {
        int i = (int) (j >> 32);
        int iLIZIZ = C0F47.LIZIZ(j);
        float f = i;
        this.l.LIZ(C0F73.LIZ(this.k) * f);
        float f2 = iLIZIZ;
        this.l.LIZIZ(C0F73.LIZIZ(this.k) * f2);
        InterfaceC392920FLz interfaceC392920FLz = this.l;
        if (interfaceC392920FLz.LJJI(interfaceC392920FLz.getLeft(), this.l.getTop(), this.l.getLeft() + i, this.l.getTop() + iLIZIZ)) {
            C0F8N c0f8n = this.e;
            long jLIZ = C386410Eyi.LIZ(f, f2);
            if (!C387000Ezf.LIZ(c0f8n.LIZLLL, jLIZ)) {
                c0f8n.LIZLLL = jLIZ;
                c0f8n.LJII = true;
            }
            this.l.LJIJJLI(this.e.LIZIZ());
            if (!this.d && !this.f) {
                this.a.invalidate();
                LJIIIZ(true);
            }
            this.i.LIZJ();
        }
    }

    @Override // X.InterfaceC392340FJt
    public final boolean LJIIIIZZ(long j) {
        float fLIZLLL = C0EYM.LIZLLL(j);
        float fLJ = C0EYM.LJ(j);
        if (this.l.LJJIFFI()) {
            if (0.0f <= fLIZLLL && fLIZLLL < this.l.getWidth() && 0.0f <= fLJ && fLJ < this.l.getHeight()) {
                return true;
            }
            return false;
        }
        if (!this.l.LJIILL()) {
            return true;
        }
        return this.e.LIZJ(j);
    }

    @Override // X.InterfaceC392340FJt
    public final void LIZLLL(InterfaceC372460EcD interfaceC372460EcD) {
        Canvas canvasLIZ = C0FB8.LIZ(interfaceC372460EcD);
        boolean z = false;
        if (canvasLIZ.isHardwareAccelerated()) {
            LIZJ();
            if (this.l.LJIIIIZZ() > 0.0f) {
                z = true;
            }
            this.g = z;
            if (z) {
                interfaceC372460EcD.LJIILJJIL();
            }
            this.l.LJIIJJI(canvasLIZ);
            if (this.g) {
                interfaceC372460EcD.LJIIIIZZ();
                return;
            }
            return;
        }
        float left = this.l.getLeft();
        float top = this.l.getTop();
        float right = this.l.getRight();
        float bottom = this.l.getBottom();
        if (this.l.getAlpha() < 1.0f) {
            C0FJN c0fjnLIZ = this.h;
            if (c0fjnLIZ == null) {
                c0fjnLIZ = C0FEF.LIZ();
                this.h = c0fjnLIZ;
            }
            c0fjnLIZ.setAlpha(this.l.getAlpha());
            canvasLIZ.saveLayer(left, top, right, bottom, c0fjnLIZ.LIZ);
        } else {
            interfaceC372460EcD.save();
        }
        interfaceC372460EcD.LJII(left, top);
        interfaceC372460EcD.LJIIIZ(this.i.LIZIZ(this.l));
        if (this.l.LJIILL() || this.l.LJJIFFI()) {
            this.e.LIZ(interfaceC372460EcD);
        }
        Function1<? super InterfaceC372460EcD, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(interfaceC372460EcD);
        }
        interfaceC372460EcD.restore();
        LJIIIZ(false);
    }

    @Override // X.InterfaceC392340FJt
    public final void LIZ(Function0 function0, Function1 function1) {
        LJIIIZ(false);
        this.f = false;
        this.g = false;
        this.k = C0F73.LIZIZ;
        this.b = function1;
        this.c = function0;
    }

    @Override // X.InterfaceC392340FJt
    public final long LIZIZ(long j, boolean z) {
        if (z) {
            float[] fArrLIZ = this.i.LIZ(this.l);
            if (fArrLIZ != null) {
                return C0EUY.LIZJ(j, fArrLIZ);
            }
            int i = C0EYM.LJ;
            return C0EYM.LIZJ;
        }
        return C0EUY.LIZJ(j, this.i.LIZIZ(this.l));
    }

    @Override // X.InterfaceC392340FJt
    public final void LJI(C369590EUg c369590EUg, boolean z) {
        if (z) {
            float[] fArrLIZ = this.i.LIZ(this.l);
            if (fArrLIZ == null) {
                c369590EUg.LIZJ(0.0f, 0.0f, 0.0f, 0.0f);
                return;
            } else {
                C0EUY.LIZLLL(fArrLIZ, c369590EUg);
                return;
            }
        }
        C0EUY.LIZLLL(this.i.LIZIZ(this.l), c369590EUg);
    }

    public RenderNodeLayer(final AndroidComposeView androidComposeView, Function1<? super InterfaceC372460EcD, Unit> function1, Function0<Unit> function0) {
        InterfaceC392920FLz interfaceC392920FLz;
        this.a = androidComposeView;
        this.b = function1;
        this.c = function0;
        this.e = new C0F8N(androidComposeView.getDensity());
        if (Build.VERSION.SDK_INT >= 29) {
            interfaceC392920FLz = new InterfaceC392920FLz() { // from class: X.0FNb
                public final RenderNode LIZ = new RenderNode("Compose");

                @Override // X.InterfaceC392920FLz
                public final float LJIIIIZZ() {
                    return this.LIZ.getElevation();
                }

                @Override // X.InterfaceC392920FLz
                public final boolean LJIILL() {
                    return this.LIZ.getClipToOutline();
                }

                @Override // X.InterfaceC392920FLz
                public final boolean LJIILLIIL() {
                    return this.LIZ.hasDisplayList();
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIIZILJ() {
                    this.LIZ.discardDisplayList();
                }

                @Override // X.InterfaceC392920FLz
                public final boolean LJIJJ() {
                    return this.LIZ.setHasOverlappingRendering(true);
                }

                @Override // X.InterfaceC392920FLz
                public final boolean LJJIFFI() {
                    return this.LIZ.getClipToBounds();
                }

                @Override // X.InterfaceC392920FLz
                public final float getAlpha() {
                    return this.LIZ.getAlpha();
                }

                @Override // X.InterfaceC392920FLz
                public final int getBottom() {
                    return this.LIZ.getBottom();
                }

                @Override // X.InterfaceC392920FLz
                public final int getHeight() {
                    return this.LIZ.getHeight();
                }

                @Override // X.InterfaceC392920FLz
                public final int getLeft() {
                    return this.LIZ.getLeft();
                }

                @Override // X.InterfaceC392920FLz
                public final int getRight() {
                    return this.LIZ.getRight();
                }

                @Override // X.InterfaceC392920FLz
                public final int getTop() {
                    return this.LIZ.getTop();
                }

                @Override // X.InterfaceC392920FLz
                public final int getWidth() {
                    return this.LIZ.getWidth();
                }

                @Override // X.InterfaceC392920FLz
                public final void LIZ(float f) {
                    this.LIZ.setPivotX(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LIZIZ(float f) {
                    this.LIZ.setPivotY(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LIZLLL(Matrix matrix) {
                    this.LIZ.getMatrix(matrix);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJ(int i) {
                    this.LIZ.offsetLeftAndRight(i);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJFF(float f) {
                    this.LIZ.setRotationX(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJI(float f) {
                    this.LIZ.setRotationY(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJII(float f) {
                    this.LIZ.setRotationZ(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIIJ(float f) {
                    this.LIZ.setCameraDistance(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIIJJI(Canvas canvas) {
                    canvas.drawRenderNode(this.LIZ);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIIL(boolean z) {
                    this.LIZ.setClipToBounds(z);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIILJJIL(int i) {
                    this.LIZ.setSpotShadowColor(i);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIJ(int i) {
                    this.LIZ.setAmbientShadowColor(i);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIJI(float f) {
                    this.LIZ.setElevation(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIJJLI(Outline outline) {
                    this.LIZ.setOutline(outline);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIL(boolean z) {
                    this.LIZ.setClipToOutline(z);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJJ(int i) {
                    this.LIZ.offsetTopAndBottom(i);
                }

                @Override // X.InterfaceC392920FLz
                public final void setAlpha(float f) {
                    this.LIZ.setAlpha(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void setScaleX(float f) {
                    this.LIZ.setScaleX(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void setScaleY(float f) {
                    this.LIZ.setScaleY(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void setTranslationX(float f) {
                    this.LIZ.setTranslationX(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void setTranslationY(float f) {
                    this.LIZ.setTranslationY(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIIIZ(AbstractC389370F8i abstractC389370F8i) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        C393220FNd.LIZ.LIZ(this.LIZ, abstractC389370F8i);
                    }
                }

                @Override // X.InterfaceC392920FLz
                public final void LIZJ(int i) {
                    boolean z;
                    RenderNode renderNode = this.LIZ;
                    if (i == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        renderNode.setUseCompositingLayer(true, null);
                        renderNode.setHasOverlappingRendering(true);
                    } else if (i == 2) {
                        renderNode.setUseCompositingLayer(false, null);
                        renderNode.setHasOverlappingRendering(false);
                    } else {
                        renderNode.setUseCompositingLayer(false, null);
                        renderNode.setHasOverlappingRendering(true);
                    }
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIILIIL(C0FN2 c0fn2, C0F8Q c0f8q, Function1<? super InterfaceC372460EcD, Unit> function12) {
                    RecordingCanvas recordingCanvasBeginRecording = this.LIZ.beginRecording();
                    C392700FLd c392700FLd = c0fn2.LIZ;
                    Canvas canvas = c392700FLd.LIZ;
                    c392700FLd.LIZ = recordingCanvasBeginRecording;
                    if (c0f8q != null) {
                        c392700FLd.save();
                        C0F8X.LIZ(c392700FLd, c0f8q);
                    }
                    function12.invoke(c392700FLd);
                    if (c0f8q != null) {
                        c392700FLd.restore();
                    }
                    c0fn2.LIZ.LIZ = canvas;
                    this.LIZ.endRecording();
                }

                @Override // X.InterfaceC392920FLz
                public final boolean LJJI(int i, int i2, int i3, int i4) {
                    return this.LIZ.setPosition(i, i2, i3, i4);
                }
            };
        } else {
            interfaceC392920FLz = new InterfaceC392920FLz(androidComposeView) { // from class: X.0FNc
                public static boolean LJI = true;
                public final android.view.RenderNode LIZ;
                public int LIZIZ;
                public int LIZJ;
                public int LIZLLL;
                public int LJ;
                public boolean LJFF;

                @Override // X.InterfaceC392920FLz
                public final void LJIIIZ(AbstractC389370F8i abstractC389370F8i) {
                }

                @Override // X.InterfaceC392920FLz
                public final boolean LJJIFFI() {
                    return this.LJFF;
                }

                @Override // X.InterfaceC392920FLz
                public final int getBottom() {
                    return this.LJ;
                }

                @Override // X.InterfaceC392920FLz
                public final int getLeft() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC392920FLz
                public final int getRight() {
                    return this.LIZLLL;
                }

                @Override // X.InterfaceC392920FLz
                public final int getTop() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC392920FLz
                public final float LJIIIIZZ() {
                    return this.LIZ.getElevation();
                }

                @Override // X.InterfaceC392920FLz
                public final boolean LJIILL() {
                    return this.LIZ.getClipToOutline();
                }

                @Override // X.InterfaceC392920FLz
                public final boolean LJIILLIIL() {
                    return this.LIZ.isValid();
                }

                @Override // X.InterfaceC392920FLz
                public final boolean LJIJJ() {
                    return this.LIZ.setHasOverlappingRendering(true);
                }

                @Override // X.InterfaceC392920FLz
                public final float getAlpha() {
                    return this.LIZ.getAlpha();
                }

                @Override // X.InterfaceC392920FLz
                public final int getHeight() {
                    return this.LJ - this.LIZJ;
                }

                @Override // X.InterfaceC392920FLz
                public final int getWidth() {
                    return this.LIZLLL - this.LIZIZ;
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIIZILJ() {
                    if (Build.VERSION.SDK_INT >= 24) {
                        C393250FNg.LIZ.LIZ(this.LIZ);
                    } else {
                        C393240FNf.LIZ.LIZ(this.LIZ);
                    }
                }

                @Override // X.InterfaceC392920FLz
                public final void LIZ(float f) {
                    this.LIZ.setPivotX(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LIZIZ(float f) {
                    this.LIZ.setPivotY(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LIZLLL(Matrix matrix) {
                    this.LIZ.getMatrix(matrix);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJFF(float f) {
                    this.LIZ.setRotationX(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJI(float f) {
                    this.LIZ.setRotationY(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJII(float f) {
                    this.LIZ.setRotation(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIIJ(float f) {
                    this.LIZ.setCameraDistance(-f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIIL(boolean z) {
                    this.LJFF = z;
                    this.LIZ.setClipToBounds(z);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIJI(float f) {
                    this.LIZ.setElevation(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIJJLI(Outline outline) {
                    this.LIZ.setOutline(outline);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIL(boolean z) {
                    this.LIZ.setClipToOutline(z);
                }

                @Override // X.InterfaceC392920FLz
                public final void setAlpha(float f) {
                    this.LIZ.setAlpha(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void setScaleX(float f) {
                    this.LIZ.setScaleX(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void setScaleY(float f) {
                    this.LIZ.setScaleY(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void setTranslationX(float f) {
                    this.LIZ.setTranslationX(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void setTranslationY(float f) {
                    this.LIZ.setTranslationY(f);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJ(int i) {
                    this.LIZIZ += i;
                    this.LIZLLL += i;
                    this.LIZ.offsetLeftAndRight(i);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIIJJI(Canvas canvas) {
                    Intrinsics.checkNotNull(canvas, "null cannot be cast to non-null type android.view.DisplayListCanvas");
                    ((DisplayListCanvas) canvas).drawRenderNode(this.LIZ);
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIILJJIL(int i) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        C393230FNe.LIZ.LIZLLL(this.LIZ, i);
                    }
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIJ(int i) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        C393230FNe.LIZ.LIZJ(this.LIZ, i);
                    }
                }

                @Override // X.InterfaceC392920FLz
                public final void LJJ(int i) {
                    this.LIZJ += i;
                    this.LJ += i;
                    this.LIZ.offsetTopAndBottom(i);
                }

                @Override // X.InterfaceC392920FLz
                public final void LIZJ(int i) {
                    boolean z;
                    if (i == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        this.LIZ.setLayerType(2);
                        this.LIZ.setHasOverlappingRendering(true);
                    } else if (i == 2) {
                        this.LIZ.setLayerType(0);
                        this.LIZ.setHasOverlappingRendering(false);
                    } else {
                        this.LIZ.setLayerType(0);
                        this.LIZ.setHasOverlappingRendering(true);
                    }
                }

                {
                    android.view.RenderNode renderNodeCreate = android.view.RenderNode.create("Compose", androidComposeView);
                    this.LIZ = renderNodeCreate;
                    if (LJI) {
                        renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
                        renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
                        renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
                        renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
                        renderNodeCreate.setElevation(renderNodeCreate.getElevation());
                        renderNodeCreate.setRotation(renderNodeCreate.getRotation());
                        renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
                        renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
                        renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
                        renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
                        renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
                        renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
                        renderNodeCreate.setClipToBounds(false);
                        renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
                        renderNodeCreate.isValid();
                        renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
                        renderNodeCreate.offsetLeftAndRight(0);
                        renderNodeCreate.offsetTopAndBottom(0);
                        int i = Build.VERSION.SDK_INT;
                        if (i >= 28) {
                            C393230FNe c393230FNe = C393230FNe.LIZ;
                            c393230FNe.LIZJ(renderNodeCreate, c393230FNe.LIZ(renderNodeCreate));
                            c393230FNe.LIZLLL(renderNodeCreate, c393230FNe.LIZIZ(renderNodeCreate));
                        } else {
                            if (i < 24) {
                                C393240FNf.LIZ.LIZ(renderNodeCreate);
                            }
                            renderNodeCreate.setLayerType(0);
                            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
                            LJI = false;
                        }
                        C393250FNg.LIZ.LIZ(renderNodeCreate);
                        renderNodeCreate.setLayerType(0);
                        renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
                        LJI = false;
                    }
                }

                @Override // X.InterfaceC392920FLz
                public final void LJIILIIL(C0FN2 c0fn2, C0F8Q c0f8q, Function1<? super InterfaceC372460EcD, Unit> function12) {
                    Canvas canvasStart = this.LIZ.start(this.LIZLLL - this.LIZIZ, this.LJ - this.LIZJ);
                    C392700FLd c392700FLd = c0fn2.LIZ;
                    Canvas canvas = c392700FLd.LIZ;
                    c392700FLd.LIZ = canvasStart;
                    if (c0f8q != null) {
                        c392700FLd.save();
                        C0F8X.LIZ(c392700FLd, c0f8q);
                    }
                    function12.invoke(c392700FLd);
                    if (c0f8q != null) {
                        c392700FLd.restore();
                    }
                    c0fn2.LIZ.LIZ = canvas;
                    this.LIZ.end(canvasStart);
                }

                @Override // X.InterfaceC392920FLz
                public final boolean LJJI(int i, int i2, int i3, int i4) {
                    this.LIZIZ = i;
                    this.LIZJ = i2;
                    this.LIZLLL = i3;
                    this.LJ = i4;
                    return this.LIZ.setLeftTopRightBottom(i, i2, i3, i4);
                }
            };
        }
        interfaceC392920FLz.LJIJJ();
        interfaceC392920FLz.LJIIL(false);
        this.l = interfaceC392920FLz;
    }

    @Override // X.InterfaceC392340FJt
    public final void LJFF(C392330FJs c392330FJs, LayoutDirection layoutDirection, InterfaceC371120Ea3 interfaceC371120Ea3) {
        boolean z;
        boolean z2;
        Function0<Unit> function0;
        boolean z3;
        int i = c392330FJs.a | this.f5085m;
        int i2 = i & 4096;
        if (i2 != 0) {
            this.k = c392330FJs.n;
        }
        boolean z4 = false;
        if (this.l.LJIILL() && !(!this.e.LJIIIIZZ)) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 1) != 0) {
            this.l.setScaleX(c392330FJs.b);
        }
        if ((i & 2) != 0) {
            this.l.setScaleY(c392330FJs.c);
        }
        if ((i & 4) != 0) {
            this.l.setAlpha(c392330FJs.d);
        }
        if ((i & 8) != 0) {
            this.l.setTranslationX(c392330FJs.e);
        }
        if ((i & 16) != 0) {
            this.l.setTranslationY(c392330FJs.f);
        }
        if ((i & 32) != 0) {
            this.l.LJIJI(c392330FJs.g);
        }
        if ((i & 64) != 0) {
            this.l.LJIJ(C0FB9.LJII(c392330FJs.h));
        }
        if ((i & 128) != 0) {
            this.l.LJIILJJIL(C0FB9.LJII(c392330FJs.i));
        }
        if ((i & 1024) != 0) {
            this.l.LJII(c392330FJs.l);
        }
        if ((i & 256) != 0) {
            this.l.LJFF(c392330FJs.j);
        }
        if ((i & 512) != 0) {
            this.l.LJI(c392330FJs.k);
        }
        if ((i & 2048) != 0) {
            this.l.LJIIJ(c392330FJs.f1547m);
        }
        if (i2 != 0) {
            this.l.LIZ(C0F73.LIZ(this.k) * this.l.getWidth());
            this.l.LIZIZ(C0F73.LIZIZ(this.k) * this.l.getHeight());
        }
        if (c392330FJs.p && c392330FJs.o != C0F40.LIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 24576) != 0) {
            this.l.LJIL(z2);
            InterfaceC392920FLz interfaceC392920FLz = this.l;
            if (c392330FJs.p && c392330FJs.o == C0F40.LIZ) {
                z3 = true;
            } else {
                z3 = false;
            }
            interfaceC392920FLz.LJIIL(z3);
        }
        if ((131072 & i) != 0) {
            this.l.LJIIIZ(c392330FJs.s);
        }
        if ((32768 & i) != 0) {
            this.l.LIZJ(c392330FJs.q);
        }
        boolean zLIZLLL = this.e.LIZLLL(c392330FJs.o, c392330FJs.d, z2, c392330FJs.g, layoutDirection, interfaceC371120Ea3);
        C0F8N c0f8n = this.e;
        if (c0f8n.LJII) {
            this.l.LJIJJLI(c0f8n.LIZIZ());
        }
        if (z2 && !(!this.e.LJIIIIZZ)) {
            z4 = true;
        }
        if (z != z4 || (z4 && zLIZLLL)) {
            if (!this.d && !this.f) {
                this.a.invalidate();
                LJIIIZ(true);
            }
        } else if (Build.VERSION.SDK_INT >= 26) {
            C393100FMr.LIZ.LIZ(this.a);
        } else {
            this.a.invalidate();
        }
        if (!this.g && this.l.LJIIIIZZ() > 0.0f && (function0 = this.c) != null) {
            function0.invoke();
        }
        if ((i & 7963) != 0) {
            this.i.LIZJ();
        }
        this.f5085m = c392330FJs.a;
    }
}
