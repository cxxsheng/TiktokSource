package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07qU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2029507qU {

    @SerializedName("enable")
    public final Integer LIZ;

    @SerializedName("teen_lottie_blob")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2029507qU)) {
            return false;
        }
        C2029507qU c2029507qU = (C2029507qU) obj;
        return Intrinsics.areEqual(this.LIZ, c2029507qU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2029507qU.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenLottieShareConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", teenLottieBlob=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C2029507qU() {
        this(0, null);
    }

    public C2029507qU(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
