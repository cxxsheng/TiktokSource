package X;

import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oKV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473160oKV extends AbstractC1473190oKY {
    public final List<MiniAppEntranceCell> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchResultUiState$Success:%s", this.LIZ);
    }

    public C1473160oKV(List<MiniAppEntranceCell> resultList) {
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        this.LIZ = resultList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1473160oKV)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1473160oKV) obj).LIZ}, new Object[]{this.LIZ});
    }
}
