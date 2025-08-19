package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18d2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21368118d2 implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJII = 0;
    public String LIZ;
    public final String LIZIZ;
    public final C21342218Xh LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final float LJI;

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
        C21342218Xh c21342218Xh = this.LIZJ;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        if (splashAdLiveParam == null || (strLIZ = splashAdLiveParam.LIZ()) == null) {
            strLIZ = this.LIZ;
        }
        this.LIZ = strLIZ;
    }

    public C21368118d2(String firstTitle, String secondTitle, C21342218Xh c21342218Xh, long j, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(firstTitle, "firstTitle");
        Intrinsics.checkNotNullParameter(secondTitle, "secondTitle");
        this.LIZ = firstTitle;
        this.LIZIZ = secondTitle;
        this.LIZJ = c21342218Xh;
        this.LIZLLL = j;
        this.LJ = i;
        this.LJFF = f;
        this.LJI = f2;
    }
}
