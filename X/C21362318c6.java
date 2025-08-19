package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18c6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21362318c6 implements InterfaceC21372518dk, InterfaceC21371018dV {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final C21342218Xh LJ;
    public final C21342218Xh LJFF;
    public final C21342218Xh LJI;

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
        return arrayList;
    }

    public C21362318c6(String tipText, String subTipText, String buttonText, String subButtonText, C21342218Xh c21342218Xh, C21342218Xh c21342218Xh2, C21342218Xh c21342218Xh3) {
        Intrinsics.checkNotNullParameter(tipText, "tipText");
        Intrinsics.checkNotNullParameter(subTipText, "subTipText");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(subButtonText, "subButtonText");
        this.LIZ = tipText;
        this.LIZIZ = subTipText;
        this.LIZJ = buttonText;
        this.LIZLLL = subButtonText;
        this.LJ = c21342218Xh;
        this.LJFF = c21342218Xh2;
        this.LJI = c21342218Xh3;
    }
}
