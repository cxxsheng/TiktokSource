package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C635402Td {

    @SerializedName("domains")
    public final Set<String> LIZ;

    @SerializedName("paths")
    public final Set<String> LIZIZ;

    public final Set<String> LIZ() {
        return this.LIZ;
    }

    public final Set<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C635402Td)) {
            return false;
        }
        C635402Td c635402Td = (C635402Td) obj;
        return Intrinsics.areEqual(this.LIZ, c635402Td.LIZ) && Intrinsics.areEqual(this.LIZIZ, c635402Td.LIZIZ);
    }

    public final int hashCode() {
        Set<String> set = this.LIZ;
        int iHashCode = (set == null ? 0 : set.hashCode()) * 31;
        Set<String> set2 = this.LIZIZ;
        return iHashCode + (set2 != null ? set2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AllowApiConfig(domains=");
        sb.append(this.LIZ);
        sb.append(", paths=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C635402Td() {
        this(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet());
    }

    public C635402Td(Set<String> set, Set<String> set2) {
        this.LIZ = set;
        this.LIZIZ = set2;
    }
}
