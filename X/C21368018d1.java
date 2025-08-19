package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18d1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21368018d1 implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJI = 0;
    public final C21364118cO LIZ;
    public String LIZIZ;
    public final List<C11HN> LIZJ;
    public final C21342218Xh LIZLLL;
    public final C21342218Xh LJ;
    public final C21342218Xh LJFF;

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
        C21342218Xh c21342218Xh = this.LIZLLL;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = this.LJ;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        C21342218Xh c21342218Xh3 = this.LJFF;
        if (c21342218Xh3 != null) {
            arrayList.add(c21342218Xh3);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        if (splashAdLiveParam == null || (strLIZ = splashAdLiveParam.LIZ()) == null) {
            strLIZ = this.LIZIZ;
        }
        this.LIZIZ = strLIZ;
    }

    public C21368018d1(C21364118cO c21364118cO, String giftMeetTips, List<C11HN> list, C21342218Xh c21342218Xh, C21342218Xh c21342218Xh2, C21342218Xh c21342218Xh3) {
        Intrinsics.checkNotNullParameter(giftMeetTips, "giftMeetTips");
        this.LIZ = c21364118cO;
        this.LIZIZ = giftMeetTips;
        this.LIZJ = list;
        this.LIZLLL = c21342218Xh;
        this.LJ = c21342218Xh2;
        this.LJFF = c21342218Xh3;
    }
}
