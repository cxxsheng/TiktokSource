package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.loginguide.AwemeAccountStrategyServiceImpl;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VW1, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VW1 {
    public static final /* synthetic */ C0VW1 LIZ = new C0VW1();

    public static AwemeAccountStrategyService LIZ() {
        AwemeAccountStrategyService awemeAccountStrategyServiceLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AwemeAccountStrategyService.class, false);
        if (serviceFromMap != null) {
            awemeAccountStrategyServiceLJII = (AwemeAccountStrategyService) serviceFromMap;
        } else {
            awemeAccountStrategyServiceLJII = AwemeAccountStrategyServiceImpl.LJII();
        }
        Intrinsics.checkNotNullExpressionValue(awemeAccountStrategyServiceLJII, "getService(...)");
        return awemeAccountStrategyServiceLJII;
    }
}
