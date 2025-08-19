package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.List;

/* renamed from: X.18cQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21364318cQ implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C21366818cp LIZ;
    public final C21364118cO LIZIZ;
    public boolean LIZJ;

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
        C21366818cp c21366818cp = this.LIZ;
        if (c21366818cp != null) {
            return c21366818cp.LIZ();
        }
        return null;
    }

    public final boolean LJ() {
        C21366818cp c21366818cp = this.LIZ;
        if (c21366818cp == null || this.LIZIZ == null) {
            return false;
        }
        if (c21366818cp.LJIILJJIL) {
            if (c21366818cp.LJIILIIL.LIZ.length() == 0) {
                return false;
            }
        } else if (c21366818cp.LJ.length() == 0) {
            return false;
        }
        if (this.LIZ.LJIIIIZZ.length() == 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        C21366818cp c21366818cp = this.LIZ;
        if (c21366818cp != null) {
            c21366818cp.LIZLLL(splashAdLiveParam);
        }
        C21364118cO c21364118cO = this.LIZIZ;
        if (c21364118cO != null) {
            c21364118cO.LIZLLL(splashAdLiveParam);
        }
    }

    public C21364318cQ(C21366818cp c21366818cp, C21364118cO c21364118cO) {
        this.LIZ = c21366818cp;
        this.LIZIZ = c21364118cO;
    }
}
