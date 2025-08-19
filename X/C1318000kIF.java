package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kIF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318000kIF {

    @SerializedName("aweme_id")
    public final String LIZ;

    @SerializedName("type")
    public final Integer LIZIZ;

    @SerializedName("loop_time")
    public final Integer LIZJ;

    @SerializedName("btn_text")
    public final String LIZLLL;

    @SerializedName("btn_jump_url")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1318000kIF)) {
            return false;
        }
        C1318000kIF c1318000kIF = (C1318000kIF) obj;
        return Intrinsics.areEqual(this.LIZ, c1318000kIF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1318000kIF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1318000kIF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1318000kIF.LIZLLL) && Intrinsics.areEqual(this.LJ, c1318000kIF.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionMaskStruct(awemeId=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", loopTime=");
        sb.append(this.LIZJ);
        sb.append(", buttonText=");
        sb.append(this.LIZLLL);
        sb.append(", buttonJumpUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public C1318000kIF(String str, Integer num, Integer num2, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
