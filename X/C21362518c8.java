package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18c8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21362518c8 implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final C21342218Xh LIZLLL;
    public final C21342218Xh LJ;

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
        C21342218Xh c21342218Xh = this.LIZLLL;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = this.LJ;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        return arrayList;
    }

    public C21362518c8(String title, String subTitle, int i, C21342218Xh c21342218Xh, C21342218Xh c21342218Xh2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.LIZ = title;
        this.LIZIZ = subTitle;
        this.LIZJ = i;
        this.LIZLLL = c21342218Xh;
        this.LJ = c21342218Xh2;
    }
}
