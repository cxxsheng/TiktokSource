package X;

import android.content.Context;
import android.graphics.RectF;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.ies.nleimage.jni.Layer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SnB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735980SnB implements C1IGP {
    public final ViewGroup a;
    public final Function0<C0SD9> b;
    public final InterfaceC733730SjY<Layer> c;
    public final C735950Sn8 d;
    public final float[] e;
    public final C735990SnC f;
    public final Lazy g;
    public final RunnableC736030SnG h;

    public final void LIZJ() {
        TimonTransmit.android_view_View_removeCallbacks(this.d, this.h);
        this.h.run();
        C736010SnE c736010SnE = (C736010SnE) this.g.getValue();
        TimonTransmit.android_view_View_removeCallbacks(c736010SnE.LIZ, c736010SnE.LJFF);
        c736010SnE.LJFF.run();
    }

    @Override // X.C1IGP
    public final void LIZ(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.c.LJII(layer);
    }

    @Override // X.C1IGP
    public final void LJIIJ(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.c.LIZLLL(layer);
    }

    @Override // X.C1IGP
    public final void LJIILIIL(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.c.LJIIJ(layer);
    }

    @Override // X.C1IGP
    public final void LIZIZ(Layer layer) {
        C735990SnC c735990SnCLIZLLL;
        Intrinsics.checkNotNullParameter(layer, "layer");
        C0SD9 c0sd9Invoke = this.b.invoke();
        if (c0sd9Invoke == null) {
            return;
        }
        String strLIZJ = layer.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getId(...)");
        if (C1IGF.LJI(Integer.valueOf(c0sd9Invoke.LIZJ(strLIZJ, this.e))) && (c735990SnCLIZLLL = LIZLLL(layer, this.e)) != null) {
            LIZJ();
            this.d.LJII(c735990SnCLIZLLL);
        }
    }

    @Override // X.C1IGP
    public final void LJII(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.f.LIZJ = -layer.LIZLLL();
        this.d.getHelpBoxView().setRotate(this.f.LIZJ);
        LIZJ();
        this.d.LJII(this.f);
    }

    public final C735990SnC LIZLLL(Layer layer, float[] fArr) {
        this.f.LIZJ = -layer.LIZLLL();
        this.d.getHelpBoxView().setRotate(this.f.LIZJ);
        this.f.LIZLLL = 1.0f;
        this.d.getHelpBoxView().setScale(this.f.LIZLLL);
        if (fArr.length == 8) {
            this.f.LIZ = C1IGF.LIZ(fArr);
            this.f.LIZIZ = C1IGF.LIZIZ(fArr);
            this.f.LJ = C1IGF.LJFF(fArr);
            this.f.LJFF = C1IGF.LJ(fArr);
            return this.f;
        }
        return null;
    }

    @Override // X.C1IGP
    public final void LJIILL(Layer layer, float f) {
        ViewGroup viewGroup;
        float f2;
        Intrinsics.checkNotNullParameter(layer, "layer");
        C0SD9 c0sd9Invoke = this.b.invoke();
        if (c0sd9Invoke == null) {
            return;
        }
        String strLIZJ = layer.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getId(...)");
        if (C1IGF.LJI(Integer.valueOf(c0sd9Invoke.LIZJ(strLIZJ, this.e)))) {
            TimonTransmit.android_view_View_removeCallbacks(this.d, this.h);
            this.d.LIZ();
            TimonTransmit.android_view_View_postDelayed(this.d, this.h, PageSessionHandleDelay.DEFAULT);
            C735990SnC c735990SnCLIZLLL = LIZLLL(layer, this.e);
            if (c735990SnCLIZLLL != null) {
                this.d.LJII(c735990SnCLIZLLL);
                C736010SnE c736010SnE = (C736010SnE) this.g.getValue();
                int i = (int) f;
                c736010SnE.getClass();
                TimonTransmit.android_view_View_removeCallbacks(c736010SnE.LIZ, c736010SnE.LJFF);
                c736010SnE.LJFF.run();
                c736010SnE.LIZLLL = layer;
                C735700Smj c735700SmjLIZ = c736010SnE.LIZ(layer);
                if (c735700SmjLIZ != null) {
                    RectF rectF = new RectF();
                    rectF.left = c736010SnE.LIZIZ.getCenterX() - (c736010SnE.LIZIZ.getWidth() * 0.5f);
                    rectF.top = c736010SnE.LIZIZ.getCenterY() - (c736010SnE.LIZIZ.getHeight() * 0.5f);
                    rectF.right = c736010SnE.LIZIZ.getCenterX() + (c736010SnE.LIZIZ.getWidth() * 0.5f);
                    rectF.bottom = c736010SnE.LIZIZ.getCenterY() + (c736010SnE.LIZIZ.getHeight() * 0.5f);
                    C736350Snm c736350Snm = C736350Snm.LIZ;
                    ViewParent parent = c736010SnE.LIZ.getParent();
                    if (parent instanceof ViewGroup) {
                        viewGroup = (ViewGroup) parent;
                    } else {
                        viewGroup = null;
                    }
                    c736350Snm.getClass();
                    int iLJIIJ = C736350Snm.LJIIJ(viewGroup);
                    int iLJIILIIL = C706770RhA.LJIILIIL(c736010SnE.LIZ.getContext());
                    if (iLJIIJ >= 0 && iLJIIJ <= iLJIILIIL / 3) {
                        f2 = iLJIIJ - iLJIILIIL;
                    } else {
                        f2 = 0.0f;
                    }
                    c735700SmjLIZ.LIZLLL(rectF, i, i, c736010SnE.LIZ.getRotation(), f2, false);
                    TimonTransmit.android_view_View_postDelayed(c736010SnE.LIZ, c736010SnE.LJFF, PageSessionHandleDelay.DEFAULT);
                }
            }
            this.c.LJIJI(layer, false);
        }
    }

    @Override // X.C1IGP
    public final void LJIILLIIL(Layer layer, float f, float f2) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.f.LIZLLL *= Math.max(f, f2);
        this.d.getHelpBoxView().setScale(this.f.LIZLLL);
        LIZJ();
        this.d.LJII(this.f);
    }

    public C735980SnB(ViewGroup root, Function0 imageEditorGetter, C0SEF callback) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(imageEditorGetter, "imageEditorGetter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = root;
        this.b = imageEditorGetter;
        this.c = callback;
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C735950Sn8 c735950Sn8 = new C735950Sn8(context);
        this.d = c735950Sn8;
        this.e = new float[8];
        this.f = new C735990SnC();
        this.g = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS848S0100000_17(this, 346));
        this.h = new RunnableC736030SnG(this);
        root.addView(c735950Sn8);
    }
}
