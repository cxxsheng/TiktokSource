package X;

import android.graphics.PointF;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21353718ai implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJJIFFI = 0;
    public final int LIZ;
    public final C21342218Xh LIZIZ;
    public final C21342218Xh LIZJ;
    public final C21342218Xh LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public final C21342218Xh LJIIIIZZ;
    public final C21342218Xh LJIIIZ;
    public final C21342218Xh LJIIJ;
    public final PointF LJIIJJI;
    public final String LJIIL;
    public String LJIILIIL;
    public final long LJIILJJIL;
    public final float LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;
    public final float LJIJI;
    public final float LJIJJ;
    public final int LJIJJLI;
    public final int LJIL;
    public final C21355518b0 LJJ;
    public C21349218Zz LJJI;

    @Override // X.InterfaceC21371018dV
    public final List<C20315714Um> LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342618Xl> LIZJ() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342518Xk> getVideoInfoList() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342218Xh> LIZ() {
        ArrayList arrayList = new ArrayList();
        C21342218Xh c21342218Xh = this.LIZIZ;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = this.LIZJ;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        C21342218Xh c21342218Xh3 = this.LIZLLL;
        if (c21342218Xh3 != null) {
            arrayList.add(c21342218Xh3);
        }
        C21342218Xh c21342218Xh4 = this.LJIIIIZZ;
        if (c21342218Xh4 != null) {
            arrayList.add(c21342218Xh4);
        }
        C21342218Xh c21342218Xh5 = this.LJIIIZ;
        if (c21342218Xh5 != null) {
            arrayList.add(c21342218Xh5);
        }
        C21342218Xh c21342218Xh6 = this.LJIIJ;
        if (c21342218Xh6 != null) {
            arrayList.add(c21342218Xh6);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        if (splashAdLiveParam == null || (strLIZ = splashAdLiveParam.LIZ()) == null) {
            strLIZ = this.LJIILIIL;
        }
        this.LJIILIIL = strLIZ;
    }

    public C21353718ai(int i, C21342218Xh c21342218Xh, C21342218Xh c21342218Xh2, C21342218Xh c21342218Xh3, int i2, int i3, int i4, String twistText, C21342218Xh c21342218Xh4, C21342218Xh c21342218Xh5, C21342218Xh c21342218Xh6, PointF guidePosition, String guideBGColor, String guideText, long j, float f, int i5, int i6, int i7, float f2, float f3, int i8, int i9, C21355518b0 c21355518b0) {
        Intrinsics.checkNotNullParameter(twistText, "twistText");
        Intrinsics.checkNotNullParameter(guidePosition, "guidePosition");
        Intrinsics.checkNotNullParameter(guideBGColor, "guideBGColor");
        Intrinsics.checkNotNullParameter(guideText, "guideText");
        this.LIZ = i;
        this.LIZIZ = c21342218Xh;
        this.LIZJ = c21342218Xh2;
        this.LIZLLL = c21342218Xh3;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = twistText;
        this.LJIIIIZZ = c21342218Xh4;
        this.LJIIIZ = c21342218Xh5;
        this.LJIIJ = c21342218Xh6;
        this.LJIIJJI = guidePosition;
        this.LJIIL = guideBGColor;
        this.LJIILIIL = guideText;
        this.LJIILJJIL = j;
        this.LJIILL = f;
        this.LJIILLIIL = i5;
        this.LJIIZILJ = i6;
        this.LJIJ = i7;
        this.LJIJI = f2;
        this.LJIJJ = f3;
        this.LJIJJLI = i8;
        this.LJIL = i9;
        this.LJJ = c21355518b0;
    }
}
