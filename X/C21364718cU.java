package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21364718cU implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJ = 0;
    public String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final C21342218Xh LIZLLL;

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
        C21342218Xh c21342218Xh = this.LIZLLL;
        if (c21342218Xh != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(c21342218Xh);
        }
        return null;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        if (splashAdLiveParam == null || (strLIZ = splashAdLiveParam.LIZ()) == null) {
            strLIZ = this.LIZ;
        }
        this.LIZ = strLIZ;
    }

    public C21364718cU(String title, String subTitle, int i, C21342218Xh c21342218Xh) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.LIZ = title;
        this.LIZIZ = subTitle;
        this.LIZJ = i;
        this.LIZLLL = c21342218Xh;
    }
}
