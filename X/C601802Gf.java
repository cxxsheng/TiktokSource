package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C601802Gf<K> {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("data")
    public final K LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C601802Gf)) {
            return false;
        }
        C601802Gf c601802Gf = (C601802Gf) obj;
        return Intrinsics.areEqual(this.LIZ, c601802Gf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c601802Gf.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        K k = this.LIZIZ;
        return iHashCode + (k != null ? k.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response(statusCode=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final K LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C601802Gf(Integer num, K k) {
        this.LIZ = num;
        this.LIZIZ = k;
    }
}
