package X;

import android.graphics.Rect;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21366718co implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public final int LIZ;
    public final C21342218Xh LIZIZ;
    public final C21367618cx LIZJ;
    public final C21367818cz LIZLLL;
    public final String LJ;
    public final float LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final C21342218Xh LJIIJJI;
    public final boolean LJIIL;
    public final Rect LJIILIIL;
    public final Rect LJIILJJIL;
    public final C21370618dR LJIILL;
    public boolean LJIILLIIL;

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
        C21367618cx c21367618cx = this.LIZJ;
        if (c21367618cx != null) {
            arrayList.addAll(c21367618cx.LIZ());
        }
        C21367818cz c21367818cz = this.LIZLLL;
        if (c21367818cz != null) {
            arrayList.addAll(c21367818cz.LIZ());
        }
        C21342218Xh c21342218Xh2 = this.LJIIJJI;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        C21342218Xh c21342218Xh3 = this.LJIILL.LJFF;
        if (c21342218Xh3 != null) {
            arrayList.add(c21342218Xh3);
        }
        C21342218Xh c21342218Xh4 = this.LJIILL.LJ;
        if (c21342218Xh4 != null) {
            arrayList.add(c21342218Xh4);
        }
        C21342218Xh c21342218Xh5 = this.LJIILL.LJI;
        if (c21342218Xh5 != null) {
            arrayList.add(c21342218Xh5);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        this.LJIILLIIL = SplashAdLiveParam.Companion.LIZIZ(splashAdLiveParam);
    }

    public C21366718co(int i, C21342218Xh c21342218Xh, C21367618cx c21367618cx, C21367818cz c21367818cz, String storeBorderColor, float f, String firstTitle, String firstTitleColor, String secondTitle, String secondTitleColor, String backgroundColor, C21342218Xh c21342218Xh2, boolean z, Rect clickExtraSize, Rect breathExtraSize, C21370618dR liveInfo) {
        Intrinsics.checkNotNullParameter(storeBorderColor, "storeBorderColor");
        Intrinsics.checkNotNullParameter(firstTitle, "firstTitle");
        Intrinsics.checkNotNullParameter(firstTitleColor, "firstTitleColor");
        Intrinsics.checkNotNullParameter(secondTitle, "secondTitle");
        Intrinsics.checkNotNullParameter(secondTitleColor, "secondTitleColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(clickExtraSize, "clickExtraSize");
        Intrinsics.checkNotNullParameter(breathExtraSize, "breathExtraSize");
        Intrinsics.checkNotNullParameter(liveInfo, "liveInfo");
        this.LIZ = i;
        this.LIZIZ = c21342218Xh;
        this.LIZJ = c21367618cx;
        this.LIZLLL = c21367818cz;
        this.LJ = storeBorderColor;
        this.LJFF = f;
        this.LJI = firstTitle;
        this.LJII = firstTitleColor;
        this.LJIIIIZZ = secondTitle;
        this.LJIIIZ = secondTitleColor;
        this.LJIIJ = backgroundColor;
        this.LJIIJJI = c21342218Xh2;
        this.LJIIL = z;
        this.LJIILIIL = clickExtraSize;
        this.LJIILJJIL = breathExtraSize;
        this.LJIILL = liveInfo;
    }
}
