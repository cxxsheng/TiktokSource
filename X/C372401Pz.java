package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C372401Pz {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C372401Pz)) {
            return false;
        }
        C372401Pz c372401Pz = (C372401Pz) obj;
        return Intrinsics.areEqual(this.LIZ, c372401Pz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c372401Pz.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateCoverOptimizationResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C372401Pz() {
        this(null, null);
    }

    public C372401Pz(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
