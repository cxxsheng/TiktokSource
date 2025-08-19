package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21288718Cs {

    @SerializedName("is_open")
    public final Boolean LIZ;

    @SerializedName("max_free")
    public final Long LIZIZ;

    @SerializedName("min_gc_count")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21288718Cs)) {
            return false;
        }
        C21288718Cs c21288718Cs = (C21288718Cs) obj;
        return Intrinsics.areEqual(this.LIZ, c21288718Cs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21288718Cs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21288718Cs.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LowMemoryConfig(isOpen=");
        sb.append(this.LIZ);
        sb.append(", maxFreeMemory=");
        sb.append(this.LIZIZ);
        sb.append(", minGcCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public C21288718Cs() {
        this(Boolean.FALSE, 0L, 0L);
    }

    public C21288718Cs(Boolean bool, Long l, Long l2) {
        this.LIZ = bool;
        this.LIZIZ = l;
        this.LIZJ = l2;
    }
}
