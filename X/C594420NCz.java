package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NCz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594420NCz {

    @SerializedName("native_mall_open_gc_restrain")
    public final Long LIZ;

    @SerializedName("native_mall_open_cpu_turbo")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C594420NCz)) {
            return false;
        }
        C594420NCz c594420NCz = (C594420NCz) obj;
        return Intrinsics.areEqual(this.LIZ, c594420NCz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c594420NCz.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallTuroboConfig(gcRestrain=");
        sb.append(this.LIZ);
        sb.append(", cpuTurbo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public C594420NCz() {
        this(null, null);
    }

    public C594420NCz(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
