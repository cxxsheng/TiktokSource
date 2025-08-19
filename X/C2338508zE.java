package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08zE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2338508zE {

    @SerializedName("data")
    public final C1104950ekc LIZ;

    @SerializedName("status_code")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2338508zE)) {
            return false;
        }
        C2338508zE c2338508zE = (C2338508zE) obj;
        return Intrinsics.areEqual(this.LIZ, c2338508zE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2338508zE.LIZIZ);
    }

    public final int hashCode() {
        C1104950ekc c1104950ekc = this.LIZ;
        int iHashCode = (c1104950ekc == null ? 0 : c1104950ekc.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginCoinDoActionResp(data=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1104950ekc LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C2338508zE() {
        this(null, null);
    }

    public C2338508zE(C1104950ekc c1104950ekc, Integer num) {
        this.LIZ = c1104950ekc;
        this.LIZIZ = num;
    }
}
