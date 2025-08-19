package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.18cP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21364218cP implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LIZJ = 0;
    public final C21366718co LIZ;
    public final C21364118cO LIZIZ;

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
        List<C21342218Xh> listLIZ;
        ArrayList arrayList = new ArrayList();
        C21366718co c21366718co = this.LIZ;
        if (c21366718co != null) {
            arrayList.addAll(c21366718co.LIZ());
        }
        C21364118cO c21364118cO = this.LIZIZ;
        if (c21364118cO != null && (listLIZ = c21364118cO.LIZ()) != null) {
            arrayList.addAll(listLIZ);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        C21366718co c21366718co = this.LIZ;
        if (c21366718co != null) {
            c21366718co.LIZLLL(splashAdLiveParam);
        }
        C21364118cO c21364118cO = this.LIZIZ;
        if (c21364118cO != null) {
            c21364118cO.LIZLLL(splashAdLiveParam);
        }
    }

    public C21364218cP(C21364118cO c21364118cO, C21366718co c21366718co) {
        this.LIZ = c21366718co;
        this.LIZIZ = c21364118cO;
    }
}
