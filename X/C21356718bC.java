package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18bC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21356718bC implements InterfaceC21372518dk, InterfaceC21371018dV {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final C21356918bE LJI;
    public final List<C780050Uc4> LJII;
    public boolean LJIIIIZZ;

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
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC21371018dV
    public final List<C20315714Um> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        List<C780050Uc4> list = this.LJII;
        if (list != null) {
            for (C780050Uc4 c780050Uc4 : list) {
                arrayList.add(new C20315714Um(c780050Uc4.LIZJ, c780050Uc4.LIZIZ));
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        this.LJIIIIZZ = SplashAdLiveParam.Companion.LIZIZ(splashAdLiveParam);
    }

    public C21356718bC(int i, int i2, long j, String renderData, int i3, int i4, C21356918bE c21356918bE, List<C780050Uc4> list) {
        Intrinsics.checkNotNullParameter(renderData, "renderData");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = renderData;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = c21356918bE;
        this.LJII = list;
    }
}
