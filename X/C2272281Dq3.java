package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService;
import com.ss.android.ugc.aweme.payment.service.AwemePermissionCtrlUtilsService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272281Dq3 implements IAwemePermissionCtrlUtilsService {
    public static final C2272281Dq3 LIZIZ = new C2272281Dq3();
    public final /* synthetic */ IAwemePermissionCtrlUtilsService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LIZJ(Aweme aweme) {
        return this.LIZ.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LIZLLL(Aweme aweme) {
        return this.LIZ.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LJ(Aweme aweme) {
        return this.LIZ.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LJFF(Aweme aweme) {
        return this.LIZ.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LJI(Aweme aweme) {
        return this.LIZ.LJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LJII(Aweme aweme) {
        return this.LIZ.LJII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LJIIIIZZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LJIIIIZZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
    public final boolean LJIIIZ(Aweme aweme) {
        return this.LIZ.LJIIIZ(aweme);
    }

    public C2272281Dq3() {
        IAwemePermissionCtrlUtilsService iAwemePermissionCtrlUtilsServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAwemePermissionCtrlUtilsService.class, false);
        if (serviceFromMap != null) {
            iAwemePermissionCtrlUtilsServiceLIZ = (IAwemePermissionCtrlUtilsService) serviceFromMap;
        } else {
            iAwemePermissionCtrlUtilsServiceLIZ = AwemePermissionCtrlUtilsService.LIZ();
        }
        this.LIZ = iAwemePermissionCtrlUtilsServiceLIZ == null ? new IAwemePermissionCtrlUtilsService() { // from class: X.1Dq2
            @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
            public final boolean LIZJ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
            public final boolean LIZLLL(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
            public final boolean LJ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
            public final boolean LJFF(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
            public final boolean LJI(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
            public final boolean LJII(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
            public final boolean LJIIIIZZ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAwemePermissionCtrlUtilsService
            public final boolean LJIIIZ(Aweme aweme) {
                return false;
            }
        } : iAwemePermissionCtrlUtilsServiceLIZ;
    }
}
