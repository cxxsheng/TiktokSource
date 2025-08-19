package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADJ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADJ {

    @SerializedName("amount")
    public final String LIZ;

    @SerializedName("bottom_left_text")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("sub_title")
    public final String LIZLLL;

    @SerializedName("schema")
    public final String LJ;

    @SerializedName("background_url")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ADJ)) {
            return false;
        }
        C0ADJ c0adj = (C0ADJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0adj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0adj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0adj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0adj.LIZLLL) && Intrinsics.areEqual(this.LJ, c0adj.LJ) && Intrinsics.areEqual(this.LJFF, c0adj.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponInfo(amount=");
        sb.append(this.LIZ);
        sb.append(", bottomLeftText=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(", backgroundUrl=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ADJ() {
        this(null, null, null, null, null, null);
    }

    public C0ADJ(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
