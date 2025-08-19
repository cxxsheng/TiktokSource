package X;

import android.graphics.Rect;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21367318cu implements InterfaceC21372518dk, InterfaceC21371018dV {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public final String LIZLLL;
    public final C21342218Xh LJ;
    public final C21342218Xh LJFF;
    public final C21342218Xh LJI;
    public final C21342218Xh LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final Rect LJIIJJI;
    public final Rect LJIIL;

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
        C21342218Xh c21342218Xh = this.LJ;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = this.LJFF;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        C21342218Xh c21342218Xh3 = this.LJI;
        if (c21342218Xh3 != null) {
            arrayList.add(c21342218Xh3);
        }
        C21342218Xh c21342218Xh4 = this.LJII;
        if (c21342218Xh4 != null) {
            arrayList.add(c21342218Xh4);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        if (splashAdLiveParam == null || (strLIZ = splashAdLiveParam.LIZ()) == null) {
            strLIZ = this.LIZJ;
        }
        this.LIZJ = strLIZ;
    }

    public C21367318cu(String firstTitle, String firstTitleColor, String secondTitle, String secondTitleColor, C21342218Xh c21342218Xh, C21342218Xh c21342218Xh2, C21342218Xh c21342218Xh3, C21342218Xh c21342218Xh4, String backgroundColor, String gradientLeft, String gradientRight, Rect breathExtraSize, Rect clickExtraSize) {
        Intrinsics.checkNotNullParameter(firstTitle, "firstTitle");
        Intrinsics.checkNotNullParameter(firstTitleColor, "firstTitleColor");
        Intrinsics.checkNotNullParameter(secondTitle, "secondTitle");
        Intrinsics.checkNotNullParameter(secondTitleColor, "secondTitleColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(gradientLeft, "gradientLeft");
        Intrinsics.checkNotNullParameter(gradientRight, "gradientRight");
        Intrinsics.checkNotNullParameter(breathExtraSize, "breathExtraSize");
        Intrinsics.checkNotNullParameter(clickExtraSize, "clickExtraSize");
        this.LIZ = firstTitle;
        this.LIZIZ = firstTitleColor;
        this.LIZJ = secondTitle;
        this.LIZLLL = secondTitleColor;
        this.LJ = c21342218Xh;
        this.LJFF = c21342218Xh2;
        this.LJI = c21342218Xh3;
        this.LJII = c21342218Xh4;
        this.LJIIIIZZ = backgroundColor;
        this.LJIIIZ = gradientLeft;
        this.LJIIJ = gradientRight;
        this.LJIIJJI = breathExtraSize;
        this.LJIIL = clickExtraSize;
    }
}
