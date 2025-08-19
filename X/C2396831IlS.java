package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService;
import com.ss.android.ugc.aweme.usercenter.service.UserCenterWriteServiceImpl;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IlS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396831IlS implements IUserCenterWriteService {
    public static final C2396831IlS LIZIZ = new C2396831IlS();
    public final /* synthetic */ IUserCenterWriteService LIZ;

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final InterfaceC381750ErC LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final InterfaceC381750ErC LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final Object LIZJ(Continuation<? super Unit> continuation) {
        return this.LIZ.LIZJ(continuation);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final void LIZLLL(int i, List blockList) {
        Intrinsics.checkNotNullParameter(blockList, "blockList");
        this.LIZ.LIZLLL(i, blockList);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final void LJ() {
        this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final InterfaceC19327110cc LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final InterfaceC381750ErC LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final InterfaceC381750ErC LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final Object LJIIIIZZ(Continuation<? super Unit> continuation) {
        return this.LIZ.LJIIIIZZ(continuation);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterWriteService
    public final void LJIIIZ(String str, List list) {
        this.LIZ.LJIIIZ(str, list);
    }

    public C2396831IlS() {
        IUserCenterWriteService iUserCenterWriteServiceLJIIJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserCenterWriteService.class, false);
        if (serviceFromMap != null) {
            iUserCenterWriteServiceLJIIJ = (IUserCenterWriteService) serviceFromMap;
        } else {
            iUserCenterWriteServiceLJIIJ = UserCenterWriteServiceImpl.LJIIJ();
        }
        this.LIZ = iUserCenterWriteServiceLJIIJ;
    }
}
