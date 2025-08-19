package X;

import com.bytedance.kmp.live.bean.live_tab.banner.OperationBanner;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationCard;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Exr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385880Exr {
    public static final C385930Exw LIZ(C385870Exq c385870Exq, int i, float f) {
        OperationCard operationCard;
        List<OperationCard> list;
        Intrinsics.checkNotNullParameter(c385870Exq, "<this>");
        OperationBanner operationBanner = c385870Exq.LIZIZ;
        if (operationBanner != null && (list = operationBanner.LIZ) != null) {
            operationCard = list.get(i);
        } else {
            operationCard = null;
        }
        return new C385930Exw(c385870Exq.LIZ, operationCard, f, c385870Exq.LIZJ, c385870Exq.LJFF);
    }
}
