package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.share.improve.douplus.IDouShareControlOrder;
import com.ss.android.ugc.aweme.sharefeed.impl.douplus.DouShareControlOrderDefaultImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eGO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086210eGO {
    public static final IDouShareControlOrder LIZ() {
        IDouShareControlOrder iDouShareControlOrderLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDouShareControlOrder.class, false);
        if (serviceFromMap != null) {
            iDouShareControlOrderLIZIZ = (IDouShareControlOrder) serviceFromMap;
        } else {
            iDouShareControlOrderLIZIZ = DouShareControlOrderDefaultImpl.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iDouShareControlOrderLIZIZ, "getService(...)");
        return iDouShareControlOrderLIZIZ;
    }
}
