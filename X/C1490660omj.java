package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0omj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490660omj {

    @SerializedName("poolSize")
    public final Integer LIZ;

    @SerializedName("autoRefill")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1490660omj)) {
            return false;
        }
        C1490660omj c1490660omj = (C1490660omj) obj;
        return Intrinsics.areEqual(this.LIZ, c1490660omj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1490660omj.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LepusNGVMPreCreateOptions(poolSize=");
        sb.append(this.LIZ);
        sb.append(", autoRefill=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C1490660omj(Integer num, Boolean bool) {
        this.LIZ = num;
        this.LIZIZ = bool;
    }
}
