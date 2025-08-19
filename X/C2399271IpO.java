package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor;
import com.ss.android.ugc.aweme.homepage.tab.mob.Entrance;
import com.ss.android.ugc.aweme.service.HomeStructApiBridgeServiceImpl;
import com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2399271IpO implements IHomeStructApiBridgeService {
    public static final C2399271IpO LIZIZ = new C2399271IpO();
    public final /* synthetic */ IHomeStructApiBridgeService LIZ;

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final void LIZJ(Entrance entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.LIZ.LIZJ(entrance);
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponentGroup<? extends ViewModel> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponent<? extends ViewModel> LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponent<? extends ViewModel> LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final InterfaceC2386531INs LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final InterfaceC1021830caY LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final Class<? extends CommonPageFragment> LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final InterfaceC2306861FBh LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final InterfaceC2308771FIq LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final C1BKP LJIIL(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LJIIL(tabId);
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponent<? extends ViewModel> LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponent<? extends ViewModel> LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final InterfaceC1340580ksf LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponentGroup<? extends ViewModel> LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponent<? extends ViewModel> LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponent<? extends ViewModel> LJIJ() {
        return this.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final IHomePageUIConfigProcessor LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final boolean isPad() {
        return this.LIZ.isPad();
    }

    public C2399271IpO() {
        IHomeStructApiBridgeService iHomeStructApiBridgeServiceLJIJJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeStructApiBridgeService.class, false);
        if (serviceFromMap != null) {
            iHomeStructApiBridgeServiceLJIJJ = (IHomeStructApiBridgeService) serviceFromMap;
        } else {
            iHomeStructApiBridgeServiceLJIJJ = HomeStructApiBridgeServiceImpl.LJIJJ();
        }
        this.LIZ = iHomeStructApiBridgeServiceLJIJJ;
    }
}
