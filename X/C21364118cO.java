package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21364118cO implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public String LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final List<C21371518da> LJI;
    public final C21342218Xh LJII;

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
        C21342218Xh c21342218Xh = this.LJII;
        if (c21342218Xh != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(c21342218Xh);
        }
        return null;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        if (this.LIZ.length() > 0) {
            if (splashAdLiveParam == null || (strLIZ = splashAdLiveParam.LIZ()) == null) {
                strLIZ = this.LIZ;
            }
            this.LIZ = strLIZ;
        }
    }

    public C21364118cO(String slideTitle, int i, float f, float f2, int i2, boolean z, List<C21371518da> fullPeriod, C21342218Xh c21342218Xh) {
        Intrinsics.checkNotNullParameter(slideTitle, "slideTitle");
        Intrinsics.checkNotNullParameter(fullPeriod, "fullPeriod");
        this.LIZ = slideTitle;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = i2;
        this.LJFF = z;
        this.LJI = fullPeriod;
        this.LJII = c21342218Xh;
    }
}
