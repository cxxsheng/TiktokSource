package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415540GAz {

    @SerializedName("sub_title")
    public String LIZ;

    @SerializedName("schema")
    public String LIZIZ;

    @SerializedName("id")
    public String LIZJ;

    @SerializedName("type")
    public Integer LIZLLL;

    @SerializedName("biz_id")
    public Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C415540GAz)) {
            return false;
        }
        C415540GAz c415540GAz = (C415540GAz) obj;
        return Intrinsics.areEqual(this.LIZ, c415540GAz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c415540GAz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c415540GAz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c415540GAz.LIZLLL) && Intrinsics.areEqual(this.LJ, c415540GAz.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderCenterSubtitleInfo(subtitle=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", bizId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public C415540GAz() {
        this(null, null, null, null, null);
    }

    public C415540GAz(String str, String str2, String str3, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = num2;
    }
}
