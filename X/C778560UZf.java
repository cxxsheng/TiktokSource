package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IPaidVideoVerifyManager;
import com.ss.android.ugc.aweme.payment.service.PaidVideoVerifyManagerService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778560UZf implements IPaidVideoVerifyManager {
    public static final C778560UZf LIZIZ = new C778560UZf();
    public final /* synthetic */ IPaidVideoVerifyManager LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidVideoVerifyManager
    public final void LIZ(Aweme aweme, long j) {
        this.LIZ.LIZ(aweme, j);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidVideoVerifyManager
    public final boolean LIZIZ(Aweme aweme, Function1<? super Aweme, Boolean> inPaidCase) {
        Intrinsics.checkNotNullParameter(inPaidCase, "inPaidCase");
        return this.LIZ.LIZIZ(aweme, inPaidCase);
    }

    public C778560UZf() {
        IPaidVideoVerifyManager iPaidVideoVerifyManagerLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaidVideoVerifyManager.class, false);
        if (serviceFromMap != null) {
            iPaidVideoVerifyManagerLIZJ = (IPaidVideoVerifyManager) serviceFromMap;
        } else {
            iPaidVideoVerifyManagerLIZJ = PaidVideoVerifyManagerService.LIZJ();
        }
        this.LIZ = iPaidVideoVerifyManagerLIZJ == null ? new IPaidVideoVerifyManager() { // from class: X.0UZe
            @Override // com.ss.android.ugc.aweme.payment.api.IPaidVideoVerifyManager
            public final void LIZ(Aweme aweme, long j) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaidVideoVerifyManager
            public final boolean LIZIZ(Aweme aweme, Function1<? super Aweme, Boolean> inPaidCase) {
                Intrinsics.checkNotNullParameter(inPaidCase, "inPaidCase");
                return false;
            }
        } : iPaidVideoVerifyManagerLIZJ;
    }
}
