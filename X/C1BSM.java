package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.profile.service.IUserCenterService;
import com.ss.android.ugc.aweme.profile.service.UserCenterServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BSM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BSM implements IUserCenterService {
    public static final C1BSM LIZIZ = new C1BSM();
    public final /* synthetic */ IUserCenterService LIZ;

    @Override // com.ss.android.ugc.aweme.profile.service.IUserCenterService
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IUserCenterService
    public final void LIZIZ(boolean z) {
        this.LIZ.LIZIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IUserCenterService
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IUserCenterService
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.setEnterFrom(enterFrom);
    }

    public C1BSM() {
        IUserCenterService iUserCenterServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserCenterService.class, false);
        if (serviceFromMap != null) {
            iUserCenterServiceLIZLLL = (IUserCenterService) serviceFromMap;
        } else {
            iUserCenterServiceLIZLLL = UserCenterServiceImpl.LIZLLL();
        }
        this.LIZ = iUserCenterServiceLIZLLL;
    }
}
