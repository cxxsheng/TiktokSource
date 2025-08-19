package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21364518cS implements InterfaceC21372518dk, InterfaceC21371018dV {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final int LIZ;
    public String LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final C21342218Xh LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final C21355518b0 LJIIJ;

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
        C21342218Xh c21342218Xh = this.LJI;
        if (c21342218Xh != null) {
            return CollectionsKt__CollectionsKt.mutableListOf(c21342218Xh);
        }
        return null;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        if (splashAdLiveParam == null || (strLIZ = splashAdLiveParam.LIZ()) == null) {
            strLIZ = this.LIZIZ;
        }
        this.LIZIZ = strLIZ;
    }

    public C21364518cS(int i, String buttonText, int i2, long j, String countdownText, boolean z, C21342218Xh c21342218Xh, String firstCircleColor, String secondCircleColor, String thirdCircleColor, C21355518b0 c21355518b0) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(countdownText, "countdownText");
        Intrinsics.checkNotNullParameter(firstCircleColor, "firstCircleColor");
        Intrinsics.checkNotNullParameter(secondCircleColor, "secondCircleColor");
        Intrinsics.checkNotNullParameter(thirdCircleColor, "thirdCircleColor");
        this.LIZ = i;
        this.LIZIZ = buttonText;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = countdownText;
        this.LJFF = z;
        this.LJI = c21342218Xh;
        this.LJII = firstCircleColor;
        this.LJIIIIZZ = secondCircleColor;
        this.LJIIIZ = thirdCircleColor;
        this.LJIIJ = c21355518b0;
    }
}
