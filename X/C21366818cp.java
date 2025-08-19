package X;

import android.graphics.Rect;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21366818cp implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJIILL = 0;
    public final C21342218Xh LIZ;
    public final C21342218Xh LIZIZ;
    public final String LIZJ;
    public final float LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Rect LJIIJ;
    public final C21342218Xh LJIIJJI;
    public final C21342218Xh LJIIL;
    public final C21370618dR LJIILIIL;
    public boolean LJIILJJIL;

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
        C21342218Xh c21342218Xh = this.LIZ;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = this.LIZIZ;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        C21342218Xh c21342218Xh3 = this.LJIIJJI;
        if (c21342218Xh3 != null) {
            arrayList.add(c21342218Xh3);
        }
        C21342218Xh c21342218Xh4 = this.LJIIL;
        if (c21342218Xh4 != null) {
            arrayList.add(c21342218Xh4);
        }
        C21342218Xh c21342218Xh5 = this.LJIILIIL.LJFF;
        if (c21342218Xh5 != null) {
            arrayList.add(c21342218Xh5);
        }
        C21342218Xh c21342218Xh6 = this.LJIILIIL.LJ;
        if (c21342218Xh6 != null) {
            arrayList.add(c21342218Xh6);
        }
        C21342218Xh c21342218Xh7 = this.LJIILIIL.LJI;
        if (c21342218Xh7 != null) {
            arrayList.add(c21342218Xh7);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        this.LJIILJJIL = SplashAdLiveParam.Companion.LIZIZ(splashAdLiveParam);
    }

    public C21366818cp(C21342218Xh c21342218Xh, C21342218Xh c21342218Xh2, String storeBorderColor, float f, String firstTitle, String firstTitleColor, String secondTitle, String secondTitleColor, String backgroundColor, boolean z, Rect clickExtraSize, Rect breathExtraSize, C21342218Xh c21342218Xh3, C21342218Xh c21342218Xh4, C21370618dR liveInfo) {
        Intrinsics.checkNotNullParameter(storeBorderColor, "storeBorderColor");
        Intrinsics.checkNotNullParameter(firstTitle, "firstTitle");
        Intrinsics.checkNotNullParameter(firstTitleColor, "firstTitleColor");
        Intrinsics.checkNotNullParameter(secondTitle, "secondTitle");
        Intrinsics.checkNotNullParameter(secondTitleColor, "secondTitleColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(clickExtraSize, "clickExtraSize");
        Intrinsics.checkNotNullParameter(breathExtraSize, "breathExtraSize");
        Intrinsics.checkNotNullParameter(liveInfo, "liveInfo");
        this.LIZ = c21342218Xh;
        this.LIZIZ = c21342218Xh2;
        this.LIZJ = storeBorderColor;
        this.LIZLLL = f;
        this.LJ = firstTitle;
        this.LJFF = firstTitleColor;
        this.LJI = secondTitle;
        this.LJII = secondTitleColor;
        this.LJIIIIZZ = backgroundColor;
        this.LJIIIZ = z;
        this.LJIIJ = breathExtraSize;
        this.LJIIJJI = c21342218Xh3;
        this.LJIIL = c21342218Xh4;
        this.LJIILIIL = liveInfo;
    }
}
