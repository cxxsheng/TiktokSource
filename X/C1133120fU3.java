package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fU3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133120fU3 {

    @SerializedName("jump_schema")
    public String LIZ;

    @SerializedName("landing_type")
    public final String LIZIZ;

    @SerializedName("show_style")
    public final Integer LIZJ;

    @SerializedName("call_type")
    public final Integer LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133120fU3)) {
            return false;
        }
        C1133120fU3 c1133120fU3 = (C1133120fU3) obj;
        return Intrinsics.areEqual(this.LIZ, c1133120fU3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133120fU3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133120fU3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133120fU3.LIZLLL) && Intrinsics.areEqual(this.LJ, c1133120fU3.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickEvent(jumpSchema=");
        sb.append(this.LIZ);
        sb.append(", landingType=");
        sb.append(this.LIZIZ);
        sb.append(", showStyle=");
        sb.append(this.LIZJ);
        sb.append(", callType=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public C1133120fU3() {
        this(null, null, null, null, null);
    }

    public final void LJI(String str) {
        this.LIZ = str;
    }

    public static C1133120fU3 LIZ(C1133120fU3 c1133120fU3) {
        return new C1133120fU3(c1133120fU3.LIZ, c1133120fU3.LIZIZ, c1133120fU3.LIZJ, c1133120fU3.LIZLLL, c1133120fU3.LJ);
    }

    public C1133120fU3(String str, String str2, Integer num, Integer num2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = str3;
    }
}
