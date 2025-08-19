package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService;
import com.ss.android.ugc.aweme.im.incentive_chat.api.fake.IIncentiveFakeNoticeHelper;
import com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.IIncentiveChatPrizeDrawManager;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatServiceImpl;

/* renamed from: X.0yGU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855070yGU implements IIMIncentiveChatService {
    public static final C1855070yGU LIZIZ = new C1855070yGU();
    public final /* synthetic */ IIMIncentiveChatService LIZ;

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final IIncentiveFakeNoticeHelper LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1723170upk LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1854770yG0 LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final IIncentiveChatPrizeDrawManager LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1844700xzl LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1844340xzB LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1854960yGJ LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1754700veb LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1743910vNC LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1747650vTE router() {
        return this.LIZ.router();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1844010xye share() {
        return this.LIZ.share();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1855770yHc storage() {
        return this.LIZ.storage();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.IIMIncentiveChatService
    public final InterfaceC1854760yFz ui() {
        return this.LIZ.ui();
    }

    public C1855070yGU() {
        IIMIncentiveChatService iIMIncentiveChatServiceLJIIIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMIncentiveChatService.class, false);
        if (serviceFromMap != null) {
            iIMIncentiveChatServiceLJIIIZ = (IIMIncentiveChatService) serviceFromMap;
        } else {
            iIMIncentiveChatServiceLJIIIZ = IMIncentiveChatServiceImpl.LJIIIZ();
        }
        this.LIZ = iIMIncentiveChatServiceLJIIIZ;
    }
}
