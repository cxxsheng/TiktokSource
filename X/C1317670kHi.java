package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317670kHi {

    @SerializedName("begin_time")
    public final Integer LIZ;

    @SerializedName("end_time")
    public final Integer LIZIZ;

    @SerializedName("play_time")
    public final Integer LIZJ;

    @SerializedName("suppress_limit")
    public final C1317640kHf LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1317670kHi)) {
            return false;
        }
        C1317670kHi c1317670kHi = (C1317670kHi) obj;
        return Intrinsics.areEqual(this.LIZ, c1317670kHi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1317670kHi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1317670kHi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1317670kHi.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        C1317640kHf c1317640kHf = this.LIZLLL;
        return iHashCode3 + (c1317640kHf != null ? c1317640kHf.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionOnTimeVideoConfig(beginTime=");
        sb.append(this.LIZ);
        sb.append(", endTime=");
        sb.append(this.LIZIZ);
        sb.append(", playTime=");
        sb.append(this.LIZJ);
        sb.append(", suppressLimit=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final C1317640kHf LIZLLL() {
        return this.LIZLLL;
    }

    public C1317670kHi() {
        this(null, null, null, null);
    }

    public C1317670kHi(Integer num, Integer num2, Integer num3, C1317640kHf c1317640kHf) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = c1317640kHf;
    }
}
