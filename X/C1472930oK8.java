package X;

import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppBanner;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oK8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472930oK8 {
    public final Map<Long, List<MiniAppEntranceCell>> LIZ;
    public final List<MiniAppBanner> LIZIZ;
    public final List<C0A66> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1472930oK8) {
            return CheckNpe.checkEqual(((C1472930oK8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiniAppGroupedList:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1472930oK8(Map<Long, ? extends List<MiniAppEntranceCell>> entranceCellGroupedList, List<MiniAppBanner> bannerList, List<C0A66> groupPropertyList) {
        Intrinsics.checkNotNullParameter(entranceCellGroupedList, "entranceCellGroupedList");
        Intrinsics.checkNotNullParameter(bannerList, "bannerList");
        Intrinsics.checkNotNullParameter(groupPropertyList, "groupPropertyList");
        this.LIZ = entranceCellGroupedList;
        this.LIZIZ = bannerList;
        this.LIZJ = groupPropertyList;
    }
}
