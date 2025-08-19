package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15C7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15C7 {
    public final List<C320230CaA> LIZ;
    public final List<C320230CaA> LIZIZ;
    public final Map<String, Map<String, List<C19908512oC>>> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15C7) {
            return CheckNpe.checkEqual(((C15C7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConflictDetectResult:%s,%s,%s", LIZ());
    }

    public C15C7(List itemsOfValueDiff, Map originItems, List itemsOfValueDiffInBlackList) {
        Intrinsics.checkNotNullParameter(itemsOfValueDiff, "itemsOfValueDiff");
        Intrinsics.checkNotNullParameter(itemsOfValueDiffInBlackList, "itemsOfValueDiffInBlackList");
        Intrinsics.checkNotNullParameter(originItems, "originItems");
        this.LIZ = itemsOfValueDiff;
        this.LIZIZ = itemsOfValueDiffInBlackList;
        this.LIZJ = originItems;
    }
}
