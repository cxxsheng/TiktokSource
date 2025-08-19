package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.usercenter.service.IUserCenterOtherService;
import com.ss.android.ugc.aweme.usercenter.service.UserCenterOtherServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Equ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381570Equ implements IUserCenterOtherService {
    public static final C381570Equ LIZIZ = new C381570Equ();
    public final /* synthetic */ IUserCenterOtherService LIZ;

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterOtherService
    public final InterfaceC378530Em0 LIZ(Class<?> entityClass) {
        Intrinsics.checkNotNullParameter(entityClass, "entityClass");
        return this.LIZ.LIZ(entityClass);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterOtherService
    public final String LIZIZ(String str) {
        return this.LIZ.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterOtherService
    public final User LIZJ(C379630Enm model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LIZJ(model);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterOtherService
    public final boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    public C381570Equ() {
        IUserCenterOtherService iUserCenterOtherServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserCenterOtherService.class, false);
        if (serviceFromMap != null) {
            iUserCenterOtherServiceLJ = (IUserCenterOtherService) serviceFromMap;
        } else {
            iUserCenterOtherServiceLJ = UserCenterOtherServiceImpl.LJ();
        }
        this.LIZ = iUserCenterOtherServiceLJ;
    }
}
