package X;

import android.graphics.Rect;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;

/* renamed from: X.18aP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21351818aP implements InterfaceC21372518dk {
    public static final /* synthetic */ int LJIJ = 0;
    public double LJ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public float LJIILIIL;
    public boolean LJIILJJIL;
    public SplashAdLiveParam LJIILLIIL;
    public C21355518b0 LJIIZILJ;
    public final Rect LIZ = new Rect();
    public final Rect LIZIZ = new Rect();
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public String LJIIIIZZ = "";
    public int LJIIL = 18;
    public String LJIILL = "";

    public final String LIZ() {
        String strLIZ;
        SplashAdLiveParam splashAdLiveParam = this.LJIILLIIL;
        if (splashAdLiveParam == null || (strLIZ = splashAdLiveParam.LIZ()) == null) {
            return this.LJII;
        }
        return strLIZ;
    }

    public final boolean LIZIZ() {
        Rect rect = this.LIZIZ;
        if (rect.left > 0 && rect.right > 0 && rect.top > 0 && rect.bottom > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        SplashAdLiveParam splashAdLiveParam2 = this.LJIILLIIL;
        if (splashAdLiveParam2 == null || (strLIZ = splashAdLiveParam2.LIZ()) == null) {
            strLIZ = LIZ();
        }
        this.LJII = strLIZ;
    }
}
