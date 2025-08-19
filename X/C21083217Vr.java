package X;

import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.gift.IRoomStateService;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.profit.api.IProfitServiceExternal;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.revenue.service.gift.GiftServiceWrapper;
import com.bytedance.android.live.revenue.service.profit.ProfitServiceWrapper;
import com.bytedance.android.live.revenue.service.recharge.RechargeServiceWrapper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.core.download.RoomStateService;
import com.bytedance.android.livesdkapi.depend.live.ILiveGiftService;
import dagger.internal.Preconditions;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.17Vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21083217Vr implements InterfaceC21083517Vu {
    public final Set<InterfaceC21083517Vu> LIZ;

    @Override // X.InterfaceC21083517Vu
    public final void LIZ() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21083517Vu) it.next()).LIZ();
        }
    }

    @Override // X.InterfaceC21083517Vu
    public final void LIZIZ() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21083517Vu) it.next()).LIZIZ();
        }
    }

    @Override // X.InterfaceC21083517Vu
    public final void LIZJ() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21083517Vu) it.next()).LIZJ();
        }
    }

    @Override // X.InterfaceC21083517Vu
    public final void LIZLLL() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21083517Vu) it.next()).LIZLLL();
        }
    }

    public C21083217Vr() {
        C21083417Vt c21083417Vt = InterfaceC21083717Vw.LIZ;
        c21083417Vt.getClass();
        C21083417Vt c21083417Vt2 = c21083417Vt.LJ;
        C1455230nra c1455230nra = new C1455230nra(4);
        c21083417Vt2.LIZ.getClass();
        InterfaceC21083517Vu interfaceC21083517Vu = new InterfaceC21083517Vu() { // from class: X.17Qf
            @Override // X.InterfaceC21083517Vu
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC21083517Vu
            public final void LIZJ() {
                LIZIZ();
                LIZ();
            }

            @Override // X.InterfaceC21083517Vu
            public final void LIZ() {
                ServiceManager.registerService(IRoomStateService.class, new RoomStateService());
            }

            @Override // X.InterfaceC21083517Vu
            public final void LIZIZ() {
                GiftServiceWrapper giftServiceWrapper = new GiftServiceWrapper();
                ServiceManager.registerService(IGiftService.class, giftServiceWrapper.getRealInstance());
                ServiceManager.registerService(ILiveGiftService.class, giftServiceWrapper);
                ServiceManager.registerService(IGiftServiceExternal.class, giftServiceWrapper);
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC21083517Vu);
        c1455230nra.LIZ(interfaceC21083517Vu);
        c21083417Vt2.LIZIZ.getClass();
        InterfaceC21083517Vu interfaceC21083517Vu2 = new InterfaceC21083517Vu() { // from class: X.17Qe
            @Override // X.InterfaceC21083517Vu
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC21083517Vu
            public final void LIZJ() {
                LIZIZ();
                LIZ();
            }

            @Override // X.InterfaceC21083517Vu
            public final void LIZ() {
                ServiceManager.registerService(IRoomStateService.class, new RoomStateService());
            }

            @Override // X.InterfaceC21083517Vu
            public final void LIZIZ() {
                ServiceManager.registerService(ILinkServiceExternal.class, new C21047217Hv());
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC21083517Vu2);
        c1455230nra.LIZ(interfaceC21083517Vu2);
        c21083417Vt2.LIZJ.getClass();
        InterfaceC21083517Vu interfaceC21083517Vu3 = new InterfaceC21083517Vu() { // from class: X.17Qd
            @Override // X.InterfaceC21083517Vu
            public final void LIZ() {
            }

            @Override // X.InterfaceC21083517Vu
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC21083517Vu
            public final void LIZJ() {
                LIZLLL();
            }

            @Override // X.InterfaceC21083517Vu
            public final void LIZLLL() {
                ServiceManager.registerService(IProfitServiceExternal.class, new ProfitServiceWrapper());
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC21083517Vu3);
        c1455230nra.LIZ(interfaceC21083517Vu3);
        c21083417Vt2.LIZLLL.getClass();
        InterfaceC21083517Vu interfaceC21083517Vu4 = new InterfaceC21083517Vu() { // from class: X.17Vs
            @Override // X.InterfaceC21083517Vu
            public final void LIZ() {
            }

            @Override // X.InterfaceC21083517Vu
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC21083517Vu
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC21083517Vu
            public final void LIZJ() {
                RechargeServiceWrapper rechargeServiceWrapper = new RechargeServiceWrapper();
                ServiceManager.registerService(IRechargeService.class, rechargeServiceWrapper.getRealInstance());
                ServiceManager.registerService(IRechargeServiceExternal.class, rechargeServiceWrapper);
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC21083517Vu4);
        c1455230nra.LIZ(interfaceC21083517Vu4);
        this.LIZ = c1455230nra.LIZIZ();
    }
}
