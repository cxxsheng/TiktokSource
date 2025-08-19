package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discover.hitrank.HitRankServiceImpl;
import com.ss.android.ugc.aweme.discover.hitrank.IHitRankService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.115r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194868115r {
    public static final /* synthetic */ C194868115r LIZ = new C194868115r();

    public static InterfaceC421980GZt LIZ() {
        IHitRankService iHitRankServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHitRankService.class, false);
        if (serviceFromMap != null) {
            iHitRankServiceLIZJ = (IHitRankService) serviceFromMap;
        } else {
            iHitRankServiceLIZJ = HitRankServiceImpl.LIZJ();
        }
        Intrinsics.checkNotNullExpressionValue(iHitRankServiceLIZJ, "getService(...)");
        iHitRankServiceLIZJ.LIZ();
        return C421970GZs.LIZ;
    }
}
