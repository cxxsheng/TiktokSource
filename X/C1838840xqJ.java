package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.group.api.IGroupBizService;
import com.ss.android.ugc.aweme.im.group.impl.service.GroupBizServiceImpl;

/* renamed from: X.0xqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838840xqJ implements IGroupBizService {
    public static final C1838840xqJ LIZIZ = new C1838840xqJ();
    public final /* synthetic */ IGroupBizService LIZ;

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC559180Lph LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1836900xnB LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1848890y6W LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC576400McN LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1718870uio LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1749770vWe LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1838920xqR LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1717370ugO LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1709440uTb config() {
        return this.LIZ.config();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1838950xqU create() {
        return this.LIZ.create();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC1836980xnJ join() {
        return this.LIZ.join();
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.IGroupBizService
    public final InterfaceC393790FPi quit() {
        return this.LIZ.quit();
    }

    public C1838840xqJ() {
        IGroupBizService iGroupBizServiceLJIIIIZZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGroupBizService.class, false);
        if (serviceFromMap != null) {
            iGroupBizServiceLJIIIIZZ = (IGroupBizService) serviceFromMap;
        } else {
            iGroupBizServiceLJIIIIZZ = GroupBizServiceImpl.LJIIIIZZ();
        }
        this.LIZ = iGroupBizServiceLJIIIIZZ;
    }
}
