package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18aX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21352618aX implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJII = 0;
    public final C21364118cO LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public String LIZLLL;
    public final C21342618Xl LJ;
    public final C21342618Xl LJFF;
    public final int LJI;

    @Override // X.InterfaceC21371018dV
    public final List<C20315714Um> LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342518Xk> getVideoInfoList() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342218Xh> LIZ() {
        return new ArrayList();
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342618Xl> LIZJ() {
        ArrayList arrayList = new ArrayList();
        C21342618Xl c21342618Xl = this.LJ;
        if (c21342618Xl != null) {
            arrayList.add(c21342618Xl);
        }
        C21342618Xl c21342618Xl2 = this.LJFF;
        if (c21342618Xl2 != null) {
            arrayList.add(c21342618Xl2);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        if (splashAdLiveParam == null || (strLIZ = splashAdLiveParam.LIZ()) == null) {
            strLIZ = this.LIZLLL;
        }
        this.LIZLLL = strLIZ;
    }

    public C21352618aX(C21364118cO c21364118cO, String tipsLabel, long j, String subTipsLabel, C21342618Xl c21342618Xl, C21342618Xl c21342618Xl2, int i) {
        Intrinsics.checkNotNullParameter(tipsLabel, "tipsLabel");
        Intrinsics.checkNotNullParameter(subTipsLabel, "subTipsLabel");
        this.LIZ = c21364118cO;
        this.LIZIZ = tipsLabel;
        this.LIZJ = j;
        this.LIZLLL = subTipsLabel;
        this.LJ = c21342618Xl;
        this.LJFF = c21342618Xl2;
        this.LJI = i;
    }
}
