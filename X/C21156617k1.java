package X;

import com.bytedance.android.live.recharge.model.diamond.IDiamondExtra;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.IOneKeyPay;
import com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17k1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21156617k1 implements InterfaceC21156717k2 {
    public final InterfaceC21156717k2 LIZ;
    public final List<C21156817k3> LIZIZ;
    public final List<C21165317lQ> LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final Map<Long, IDiamondExtra> LJFF;
    public final Map<Long, IPanelExtraInfo> LJI;

    @Override // X.InterfaceC21156717k2
    public final List<Long> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC21156717k2
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC21156717k2
    public final int LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC21156717k2
    public final String LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.InterfaceC21156717k2
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // X.InterfaceC21156717k2
    public final IPrePayCashierInfo LJII() {
        return this.LIZ.LJII();
    }

    @Override // X.InterfaceC21156717k2
    public final boolean LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // X.InterfaceC21156717k2
    public final IOneKeyPay LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // X.InterfaceC21156717k2
    public final String LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // X.InterfaceC21156717k2
    public final boolean LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // X.InterfaceC21156717k2
    public final long LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // X.InterfaceC21156717k2
    public final List<C21156817k3> LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC21156717k2
    public final Map<Long, IDiamondExtra> LJFF() {
        return this.LJFF;
    }

    @Override // X.InterfaceC21156717k2
    public final long LJIIIIZZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC21156717k2
    public final List<C21165317lQ> LJIILIIL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC21156717k2
    public final long LJIILJJIL() {
        return this.LJ;
    }

    @Override // X.InterfaceC21156717k2
    public final Map<Long, IPanelExtraInfo> getPanelExtraInfo() {
        return this.LJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21156617k1(InterfaceC21156717k2 original, List<C21156817k3> deals, List<C21165317lQ> customDealTiers, long j, long j2, Map<Long, ? extends IDiamondExtra> diamondExtraInfo, Map<Long, ? extends IPanelExtraInfo> panelExtraInfo) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(deals, "deals");
        Intrinsics.checkNotNullParameter(customDealTiers, "customDealTiers");
        Intrinsics.checkNotNullParameter(diamondExtraInfo, "diamondExtraInfo");
        Intrinsics.checkNotNullParameter(panelExtraInfo, "panelExtraInfo");
        this.LIZ = original;
        this.LIZIZ = deals;
        this.LIZJ = customDealTiers;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = diamondExtraInfo;
        this.LJI = panelExtraInfo;
        Iterator<C21156817k3> it = deals.iterator();
        while (it.hasNext()) {
            it.next().LIZ(this);
        }
        Iterator<T> it2 = this.LIZJ.iterator();
        while (it2.hasNext()) {
            ((AbstractC21156117jw) it2.next()).LIZ(this);
        }
    }
}
