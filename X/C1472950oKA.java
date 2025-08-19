package X;

import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oKA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472950oKA extends AbstractC1473040oKJ {
    public final List<MiniAppEntranceCell> LIZ;
    public final C0A66 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1472950oKA) {
            return CheckNpe.checkEqual(((C1472950oKA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EntranceCellListUiState$Success:%s,%s", LIZ());
    }

    public C1472950oKA(List<MiniAppEntranceCell> entranceCellList, C0A66 groupProperty) {
        Intrinsics.checkNotNullParameter(entranceCellList, "entranceCellList");
        Intrinsics.checkNotNullParameter(groupProperty, "groupProperty");
        this.LIZ = entranceCellList;
        this.LIZIZ = groupProperty;
    }
}
