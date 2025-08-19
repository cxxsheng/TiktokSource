package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966220b8r {

    @SerializedName("apply_free_memory")
    public final Long LIZ;

    @SerializedName("apply_gc_num")
    public final Long LIZIZ;

    @SerializedName("tab_select_rule")
    public final C966240b8t LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966220b8r)) {
            return false;
        }
        C966220b8r c966220b8r = (C966220b8r) obj;
        return Intrinsics.areEqual(this.LIZ, c966220b8r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966220b8r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c966220b8r.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        C966240b8t c966240b8t = this.LIZJ;
        return iHashCode2 + (c966240b8t != null ? c966240b8t.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LowMemorySingleStrategy(applyFreeMemory=");
        sb.append(this.LIZ);
        sb.append(", applyGcNum=");
        sb.append(this.LIZIZ);
        sb.append(", rule=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public final C966240b8t LIZJ() {
        return this.LIZJ;
    }

    public C966220b8r() {
        this(-1L, -1L, null);
    }

    public final boolean LIZLLL() {
        Long l;
        Long l2;
        C966240b8t c966240b8t = this.LIZJ;
        if (c966240b8t == null || !c966240b8t.LJ() || (l = this.LIZ) == null || l.longValue() < 0 || (l2 = this.LIZIZ) == null || l2.longValue() < 0) {
            return false;
        }
        return true;
    }

    public C966220b8r(Long l, Long l2, C966240b8t c966240b8t) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = c966240b8t;
    }
}
