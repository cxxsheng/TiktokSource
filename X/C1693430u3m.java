package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService;
import com.ss.android.ugc.aweme.payment.service.PaymentDataUtilService;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693430u3m implements IPaymentDataUtilService {
    public static final C1693430u3m LIZIZ = new C1693430u3m();
    public final /* synthetic */ IPaymentDataUtilService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService
    public final Pair<Long, Long> LIZ(Aweme aweme) {
        return this.LIZ.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService
    public final void LIZIZ(Aweme aweme, C1695330u6q newPaymentData) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(newPaymentData, "newPaymentData");
        this.LIZ.LIZIZ(aweme, newPaymentData);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService
    public final void LIZJ(Aweme aweme, int i, C1695530u7A c1695530u7A, long j, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LIZJ(aweme, i, c1695530u7A, j, z);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService
    public final C1695330u6q LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LIZLLL(aweme);
    }

    public C1693430u3m() {
        IPaymentDataUtilService iPaymentDataUtilServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaymentDataUtilService.class, false);
        if (serviceFromMap != null) {
            iPaymentDataUtilServiceLJ = (IPaymentDataUtilService) serviceFromMap;
        } else {
            iPaymentDataUtilServiceLJ = PaymentDataUtilService.LJ();
        }
        this.LIZ = iPaymentDataUtilServiceLJ == null ? new IPaymentDataUtilService() { // from class: X.0u3n
            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService
            public final void LIZIZ(Aweme aweme, C1695330u6q newPaymentData) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(newPaymentData, "newPaymentData");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService
            public final void LIZJ(Aweme aweme, int i, C1695530u7A c1695530u7A, long j, boolean z) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService
            public final C1695330u6q LIZLLL(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService
            public final Pair<Long, Long> LIZ(Aweme aweme) {
                return new Pair<>(0L, 0L);
            }
        } : iPaymentDataUtilServiceLJ;
    }
}
