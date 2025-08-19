package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964590b6E {

    @SerializedName("width")
    public final Integer LIZ;

    @SerializedName("height")
    public final Integer LIZIZ;

    @SerializedName("updateAt")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964590b6E)) {
            return false;
        }
        C964590b6E c964590b6E = (C964590b6E) obj;
        return Intrinsics.areEqual(this.LIZ, c964590b6E.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964590b6E.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964590b6E.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentCacheData(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", updateAt=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public C964590b6E(Integer num, Integer num2, Long l) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = l;
    }
}
