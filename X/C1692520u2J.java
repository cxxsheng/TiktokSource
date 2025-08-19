package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService;
import com.ss.android.ugc.aweme.payment.service.AllInOnePaymentStatusUtilsService;

/* renamed from: X.0u2J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692520u2J implements IAllInOnePaymentStatusUtilsService {
    public static final C1692520u2J LIZIZ = new C1692520u2J();
    public final /* synthetic */ IAllInOnePaymentStatusUtilsService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
    public final boolean LIZLLL(Aweme aweme) {
        return this.LIZ.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
    public final boolean LJ(Aweme aweme) {
        return this.LIZ.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
    public final boolean LJFF(Aweme aweme) {
        return this.LIZ.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
    public final boolean LJI(Aweme aweme, Integer num) {
        return this.LIZ.LJI(aweme, num);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
    public final boolean LJII(Aweme aweme) {
        return this.LIZ.LJII(aweme);
    }

    public C1692520u2J() {
        IAllInOnePaymentStatusUtilsService iAllInOnePaymentStatusUtilsServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAllInOnePaymentStatusUtilsService.class, false);
        if (serviceFromMap != null) {
            iAllInOnePaymentStatusUtilsServiceLIZ = (IAllInOnePaymentStatusUtilsService) serviceFromMap;
        } else {
            iAllInOnePaymentStatusUtilsServiceLIZ = AllInOnePaymentStatusUtilsService.LIZ();
        }
        this.LIZ = iAllInOnePaymentStatusUtilsServiceLIZ == null ? new IAllInOnePaymentStatusUtilsService() { // from class: X.0u2K
            @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
            public final boolean LIZLLL(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
            public final boolean LJ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
            public final boolean LJFF(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
            public final boolean LJI(Aweme aweme, Integer num) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAllInOnePaymentStatusUtilsService
            public final boolean LJII(Aweme aweme) {
                return false;
            }
        } : iAllInOnePaymentStatusUtilsServiceLIZ;
    }
}
