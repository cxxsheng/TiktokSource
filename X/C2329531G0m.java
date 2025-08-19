package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329531G0m {

    @SerializedName("micro_sub_title")
    public final String LIZ;

    @SerializedName("sub_icon")
    public final String LIZIZ;

    @SerializedName("sub_micro_app_id")
    public final String LIZJ;

    @SerializedName("log_extra")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2329531G0m)) {
            return false;
        }
        C2329531G0m c2329531G0m = (C2329531G0m) obj;
        return Intrinsics.areEqual(this.LIZ, c2329531G0m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2329531G0m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2329531G0m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2329531G0m.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppProfileCardData(microSubTitle=");
        sb.append(this.LIZ);
        sb.append(", subIcon=");
        sb.append(this.LIZIZ);
        sb.append(", subMicroAppId=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C2329531G0m() {
        this(null, null, null, null);
    }

    public C2329531G0m(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
