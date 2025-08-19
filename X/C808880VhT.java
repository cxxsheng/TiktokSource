package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.credential.AccountRedDotServiceImpl;
import com.ss.android.ugc.aweme.account.service.IAccountRedDotService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VhT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808880VhT {
    public static final /* synthetic */ C808880VhT LIZ = new C808880VhT();

    public static IAccountRedDotService LIZ() {
        IAccountRedDotService iAccountRedDotServiceLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAccountRedDotService.class, false);
        if (serviceFromMap != null) {
            iAccountRedDotServiceLJII = (IAccountRedDotService) serviceFromMap;
        } else {
            iAccountRedDotServiceLJII = AccountRedDotServiceImpl.LJII();
        }
        Intrinsics.checkNotNullExpressionValue(iAccountRedDotServiceLJII, "getService(...)");
        return iAccountRedDotServiceLJII;
    }
}
