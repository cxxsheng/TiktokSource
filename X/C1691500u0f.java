package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService;
import com.ss.android.ugc.aweme.payment.service.SeriesVipCardPaymentStatusUtilService;

/* renamed from: X.0u0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691500u0f implements ISeriesVipCardPaymentStatusUtilService {
    public static final C1691500u0f LIZIZ = new C1691500u0f();
    public final /* synthetic */ ISeriesVipCardPaymentStatusUtilService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LIZ(Aweme aweme) {
        return this.LIZ.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LJIIIIZZ(Aweme aweme) {
        return this.LIZ.LJIIIIZZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LJIIIZ(Aweme aweme) {
        return this.LIZ.LJIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LJIIJ(Aweme aweme) {
        return this.LIZ.LJIIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LJIIJJI(Aweme aweme) {
        return this.LIZ.LJIIJJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LJIIL(Aweme aweme) {
        return this.LIZ.LJIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
    public final boolean LJIILIIL(Aweme aweme) {
        return this.LIZ.LJIILIIL(aweme);
    }

    public C1691500u0f() {
        ISeriesVipCardPaymentStatusUtilService iSeriesVipCardPaymentStatusUtilServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISeriesVipCardPaymentStatusUtilService.class, false);
        if (serviceFromMap != null) {
            iSeriesVipCardPaymentStatusUtilServiceLIZIZ = (ISeriesVipCardPaymentStatusUtilService) serviceFromMap;
        } else {
            iSeriesVipCardPaymentStatusUtilServiceLIZIZ = SeriesVipCardPaymentStatusUtilService.LIZIZ();
        }
        this.LIZ = iSeriesVipCardPaymentStatusUtilServiceLIZIZ == null ? new ISeriesVipCardPaymentStatusUtilService() { // from class: X.0u0g
            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
            public final boolean LIZ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
            public final boolean LJIIIIZZ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
            public final boolean LJIIIZ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
            public final boolean LJIIJ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
            public final boolean LJIIJJI(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
            public final boolean LJIIL(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.ISeriesVipCardPaymentStatusUtilService
            public final boolean LJIILIIL(Aweme aweme) {
                return false;
            }
        } : iSeriesVipCardPaymentStatusUtilServiceLIZIZ;
    }
}
