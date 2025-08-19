package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.interaction.api.service.IInteractionService;
import com.ss.android.ugc.aweme.interaction.api.waterfall.IWaterfallInteractionService;
import com.ss.android.ugc.aweme.interaction.service.InteractionServiceImpl;

/* renamed from: X.10wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19452010wl implements IInteractionService {
    public static final C19452010wl LIZIZ = new C19452010wl();
    public final /* synthetic */ IInteractionService LIZ;

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final C1D31 LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final InterfaceC1383690m0C LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final InterfaceC19445010vd LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final InterfaceC1384310m1C LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final InterfaceC1053450dPY LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final InterfaceC1065500diz LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final IWaterfallInteractionService LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.service.IInteractionService
    public final InterfaceC20351914dW tagService() {
        return this.LIZ.tagService();
    }

    public C19452010wl() {
        IInteractionService iInteractionServiceLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInteractionService.class, false);
        if (serviceFromMap != null) {
            iInteractionServiceLJII = (IInteractionService) serviceFromMap;
        } else {
            iInteractionServiceLJII = InteractionServiceImpl.LJII();
        }
        this.LIZ = iInteractionServiceLJII;
    }
}
