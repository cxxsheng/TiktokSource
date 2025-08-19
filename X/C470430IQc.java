package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470430IQc {
    public final int LIZ;
    public final List<C1471740oID> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470430IQc) {
            return CheckNpe.checkEqual(((C470430IQc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TradeUnitList:%s,%s", LIZ());
    }

    public C470430IQc(int i, List<C1471740oID> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = i;
        this.LIZIZ = list;
    }
}
