package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02M5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02M5 {

    @SerializedName("desc")
    public final String LIZ;

    @SerializedName("count")
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02M5)) {
            return false;
        }
        C02M5 c02m5 = (C02M5) obj;
        return Intrinsics.areEqual(this.LIZ, c02m5.LIZ) && this.LIZIZ == c02m5.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECShopInnerFlowCommentTagsDTO(desc=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C02M5() {
        this("", 0L);
    }

    public C02M5(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
