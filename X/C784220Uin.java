package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784220Uin {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("corePoolSize")
    public final Integer LIZIZ;

    @SerializedName("maxPoolSize")
    public final Integer LIZJ;

    @SerializedName("interval")
    public final Integer LIZLLL;

    @SerializedName("delayTime")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784220Uin)) {
            return false;
        }
        C784220Uin c784220Uin = (C784220Uin) obj;
        return Intrinsics.areEqual(this.LIZ, c784220Uin.LIZ) && Intrinsics.areEqual(this.LIZIZ, c784220Uin.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c784220Uin.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c784220Uin.LIZLLL) && Intrinsics.areEqual(this.LJ, c784220Uin.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TobSuperThreadConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", corePoolSize=");
        sb.append(this.LIZIZ);
        sb.append(", maxPoolSize=");
        sb.append(this.LIZJ);
        sb.append(", interval=");
        sb.append(this.LIZLLL);
        sb.append(", delayTime=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C784220Uin() {
        this(Boolean.TRUE, 30, 50, 100, 0);
    }

    public C784220Uin(Boolean bool, Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
    }
}
