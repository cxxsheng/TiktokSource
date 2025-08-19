package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService;
import com.ss.android.ugc.aweme.payment.service.PaymentStatusUtilsService;

/* renamed from: X.0uAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697760uAl implements IPaymentStatusUtilsService {
    public static final C1697760uAl LIZIZ = new C1697760uAl();
    public final /* synthetic */ IPaymentStatusUtilsService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LIZIZ(Aweme aweme) {
        return this.LIZ.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJI(Aweme aweme) {
        return this.LIZ.LJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIIIZ(Aweme aweme) {
        return this.LIZ.LJIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIIJ(Aweme aweme) {
        return this.LIZ.LJIIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIIJJI(Aweme aweme, Integer num) {
        return this.LIZ.LJIIJJI(aweme, num);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIIL(Aweme aweme) {
        return this.LIZ.LJIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIILIIL(Aweme aweme) {
        return this.LIZ.LJIILIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIILJJIL(Aweme aweme) {
        return this.LIZ.LJIILJJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIILL(Aweme aweme) {
        return this.LIZ.LJIILL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIILLIIL(Aweme aweme) {
        return this.LIZ.LJIILLIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIIZILJ(Aweme aweme) {
        return this.LIZ.LJIIZILJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIJ(Aweme aweme) {
        return this.LIZ.LJIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
    public final boolean LJIJI(Aweme aweme) {
        return this.LIZ.LJIJI(aweme);
    }

    public C1697760uAl() {
        IPaymentStatusUtilsService iPaymentStatusUtilsServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaymentStatusUtilsService.class, false);
        if (serviceFromMap != null) {
            iPaymentStatusUtilsServiceLIZ = (IPaymentStatusUtilsService) serviceFromMap;
        } else {
            iPaymentStatusUtilsServiceLIZ = PaymentStatusUtilsService.LIZ();
        }
        this.LIZ = iPaymentStatusUtilsServiceLIZ == null ? new IPaymentStatusUtilsService() { // from class: X.0uAm
            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LIZIZ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LJI(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LJIIIZ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LJIIJ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LJIIJJI(Aweme aweme, Integer num) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LJIIL(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LJIILIIL(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LJIILJJIL(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LJIILL(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LJIILLIIL(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LJIIZILJ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LJIJ(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentStatusUtilsService
            public final boolean LJIJI(Aweme aweme) {
                return false;
            }
        } : iPaymentStatusUtilsServiceLIZ;
    }
}
