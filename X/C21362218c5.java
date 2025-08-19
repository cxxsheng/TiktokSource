package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18c5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21362218c5 implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final C21342218Xh LJFF;
    public final C21342218Xh LJI;
    public final C21362918cC LJII;

    @Override // X.InterfaceC21371018dV
    public final List<C20315714Um> LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342618Xl> LIZJ() {
        return null;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342518Xk> getVideoInfoList() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342218Xh> LIZ() {
        ArrayList arrayList = new ArrayList();
        C21342218Xh c21342218Xh = this.LJFF;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = this.LJI;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        return arrayList;
    }

    public C21362218c5(String buttonText, int i, int i2, float f, float f2, C21342218Xh c21342218Xh, C21342218Xh c21342218Xh2, C21362918cC c21362918cC) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        this.LIZ = buttonText;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = c21342218Xh;
        this.LJI = c21342218Xh2;
        this.LJII = c21362918cC;
    }
}
