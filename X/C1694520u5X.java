package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService;
import com.ss.android.ugc.aweme.payment.service.AdsPaymentStatusUtilsService;

/* renamed from: X.0u5X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694520u5X implements IAdsPaymentStatusUtilsService {
    public static final C1694520u5X LIZIZ = new C1694520u5X();
    public final /* synthetic */ IAdsPaymentStatusUtilsService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJ(Aweme aweme) {
        return this.LIZ.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJFF(Aweme aweme) {
        return this.LIZ.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJI(Aweme aweme) {
        return this.LIZ.LJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJII(Aweme aweme, Integer num) {
        return this.LIZ.LJII(aweme, num);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJIIIIZZ(Aweme aweme) {
        return this.LIZ.LJIIIIZZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJIIIZ(Aweme aweme) {
        return this.LIZ.LJIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJIIJ(Aweme aweme) {
        return this.LIZ.LJIIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJIIJJI(Aweme aweme) {
        return this.LIZ.LJIIJJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
    public final boolean LJIIL(Aweme aweme) {
        return this.LIZ.LJIIL(aweme);
    }

    public C1694520u5X() {
        IAdsPaymentStatusUtilsService iAdsPaymentStatusUtilsServiceLIZ = AdsPaymentStatusUtilsService.LIZ();
        this.LIZ = iAdsPaymentStatusUtilsServiceLIZ == null ? new IAdsPaymentStatusUtilsService() { // from class: X.0u5Z
            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
            public final boolean LJ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
            public final boolean LJFF(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
            public final boolean LJI(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
            public final boolean LJII(Aweme aweme, Integer num) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
            public final boolean LJIIIIZZ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
            public final boolean LJIIIZ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
            public final boolean LJIIJ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
            public final boolean LJIIJJI(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService
            public final boolean LJIIL(Aweme aweme) {
                return false;
            }
        } : iAdsPaymentStatusUtilsServiceLIZ;
    }
}
