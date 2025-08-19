package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18d7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21368618d7 implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJ = 0;
    public final C21342218Xh LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public C18YK LIZLLL;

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

    public C21368618d7(C21342218Xh c21342218Xh, String guideTitle, String guideDesc) {
        Intrinsics.checkNotNullParameter(guideTitle, "guideTitle");
        Intrinsics.checkNotNullParameter(guideDesc, "guideDesc");
        this.LIZ = c21342218Xh;
        this.LIZIZ = guideTitle;
        this.LIZJ = guideDesc;
    }
}
