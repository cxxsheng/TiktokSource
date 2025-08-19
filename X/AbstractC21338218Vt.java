package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21338218Vt {
    public C21350718aE LIZ;
    public AbstractC21352718aY LIZIZ;
    public boolean LIZJ;

    public abstract String LIZJ();

    public abstract int LIZLLL();

    public abstract void LJ(C18Y5 c18y5);

    public void LJFF() {
    }

    public void LJII(C18Y5 styleContext, boolean z) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
    }

    public void LJI(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        C21376518eO c21376518eO = new C21376518eO();
        this.LIZIZ = c21376518eO;
        c21376518eO.LJIIIZ(styleContext);
    }

    public final void LJIIIIZZ(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        SplashAdLogger.SHOW.i(LIZJ(), "renderReady");
        C21350718aE c21350718aE = this.LIZ;
        if (c21350718aE != null) {
            c21350718aE.LJIIIIZZ(styleContext);
        } else {
            LJFF();
        }
    }

    public final void LIZ(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        String strLJIIIZ = C1564560qhv.LJIIIZ(styleContext.LIZIZ);
        if (strLJIIIZ == null) {
            strLJIIIZ = "";
        }
        C21338318Vu c21338318Vu = styleContext.LJFF;
        c21338318Vu.LJ = LIZJ();
        c21338318Vu.LJFF = LIZLLL();
        C18NF.LIZ(strLJIIIZ, c21338318Vu);
        SplashAdLogger.SHOW.i(LIZJ(), "bind");
        LJ(styleContext);
    }

    public void LIZIZ(C18Y5 styleContext, int i) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        this.LIZJ = true;
        styleContext.LJFF.LJI = i;
        C21350718aE c21350718aE = new C21350718aE();
        this.LIZ = c21350718aE;
        styleContext.LJFF = new C21338318Vu("fallback_style");
        c21350718aE.LIZ(styleContext);
    }

    public final void LJIIIZ(C18Y5 styleContext, boolean z) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        C21350718aE c21350718aE = this.LIZ;
        if (c21350718aE != null) {
            c21350718aE.LJIIIZ(styleContext, z);
        }
        this.LIZ = null;
        AbstractC21352718aY abstractC21352718aY = this.LIZIZ;
        if (abstractC21352718aY != null) {
            abstractC21352718aY.LJII(styleContext);
        }
        LJII(styleContext, z);
    }
}
