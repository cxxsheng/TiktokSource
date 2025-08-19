package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118050f5k {

    @SerializedName("desc")
    public final String LIZ;

    @SerializedName("reward")
    public final C1118040f5j LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("status")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1118050f5k)) {
            return false;
        }
        C1118050f5k c1118050f5k = (C1118050f5k) obj;
        return Intrinsics.areEqual(this.LIZ, c1118050f5k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1118050f5k.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1118050f5k.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1118050f5k.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1118040f5j c1118040f5j = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1118040f5j == null ? 0 : c1118040f5j.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdditionalReward(desc=");
        sb.append(this.LIZ);
        sb.append(", reward=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", status=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public C1118050f5k() {
        this(null, null, null, null);
    }

    public C1118050f5k(String str, C1118040f5j c1118040f5j, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = c1118040f5j;
        this.LIZJ = str2;
        this.LIZLLL = num;
    }
}
