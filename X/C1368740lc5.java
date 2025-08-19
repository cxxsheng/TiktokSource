package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lc5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368740lc5<K, V> {
    public final List<V> LIZ;
    public final List<Pair<K, List<V>>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1368740lc5) {
            return CheckNpe.checkEqual(((C1368740lc5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CategoryList:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1368740lc5(List<? extends V> list, List<? extends Pair<? extends K, ? extends List<? extends V>>> table) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(table, "table");
        this.LIZ = list;
        this.LIZIZ = table;
    }
}
