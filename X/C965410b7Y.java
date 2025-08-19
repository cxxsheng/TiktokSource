package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965410b7Y {

    @SerializedName("cardType")
    public Integer LIZ;

    @SerializedName("initData")
    public String LIZIZ;

    @SerializedName("schema")
    public String LIZJ;

    @SerializedName("id")
    public String LIZLLL;

    @SerializedName("type")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965410b7Y)) {
            return false;
        }
        C965410b7Y c965410b7Y = (C965410b7Y) obj;
        return Intrinsics.areEqual(this.LIZ, c965410b7Y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965410b7Y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965410b7Y.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c965410b7Y.LIZLLL) && Intrinsics.areEqual(this.LJ, c965410b7Y.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateDataStruct(cardType=");
        sb.append(this.LIZ);
        sb.append(", initData=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", id=");
        sb.append(this.LIZLLL);
        sb.append(", type=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C965410b7Y() {
        this(-1, null, null, null, null);
    }

    public C965410b7Y(Integer num, String str, String str2, String str3, String str4) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
