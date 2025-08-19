package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NSz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598580NSz {

    @SerializedName("id")
    public final long LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("num")
    public final Long LIZJ;

    @SerializedName("is_current")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C598580NSz)) {
            return false;
        }
        C598580NSz c598580NSz = (C598580NSz) obj;
        return this.LIZ == c598580NSz.LIZ && Intrinsics.areEqual(this.LIZIZ, c598580NSz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c598580NSz.LIZJ) && this.LIZLLL == c598580NSz.LIZLLL;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        Long l = this.LIZJ;
        return ((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreV2GoodTypeDTO(id=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", num=");
        sb.append(this.LIZJ);
        sb.append(", isCurrent=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public C598580NSz() {
        this(0L, "", null, false);
    }

    public C598580NSz(long j, String name, Long l, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = j;
        this.LIZIZ = name;
        this.LIZJ = l;
        this.LIZLLL = z;
    }
}
