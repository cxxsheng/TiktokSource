package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920120zxP {

    @SerializedName("enable_message_tab")
    public Integer LIZ;

    @SerializedName("b2c")
    public Integer LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName("subtitle")
    public String LIZLLL;

    @SerializedName("service_type")
    public Integer LJ;

    @SerializedName("schema")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1920120zxP)) {
            return false;
        }
        C1920120zxP c1920120zxP = (C1920120zxP) obj;
        return Intrinsics.areEqual(this.LIZ, c1920120zxP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1920120zxP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1920120zxP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1920120zxP.LIZLLL) && Intrinsics.areEqual(this.LJ, c1920120zxP.LJ) && Intrinsics.areEqual(this.LJFF, c1920120zxP.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgTabConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", enableB2cMode=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", subtitle=");
        sb.append(this.LIZLLL);
        sb.append(", type=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final Integer LJFF() {
        return this.LJ;
    }

    public C1920120zxP() {
        this(0, 0, "", "", 0, "");
    }

    public C1920120zxP(Integer num, Integer num2, String str, String str2, Integer num3, String str3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = num3;
        this.LJFF = str3;
    }
}
