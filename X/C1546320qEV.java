package X;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qEV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546320qEV {
    public static final HybridType LIZ(IHybridComponent.HybridType annieHybridType) {
        Intrinsics.checkNotNullParameter(annieHybridType, "annieHybridType");
        int i = C1546260qEP.LIZ[annieHybridType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return HybridType.LYNX;
            }
            throw new NoWhenBranchMatchedException();
        }
        return HybridType.H5;
    }
}
