package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D2G, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D2G {

    @SerializedName("user_id")
    public final String LIZ;

    @SerializedName(Constants.APP_ID)
    public final String LIZIZ;

    @SerializedName("host_app_id")
    public final String LIZJ;

    @SerializedName("promotion_id")
    public final String LIZLLL;

    @SerializedName("product_id")
    public final String LJ;

    @SerializedName("biz_identity")
    public final String LJFF;

    @SerializedName("channel_id")
    public final String LJI;

    @SerializedName("channel_type")
    public final Integer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D2G)) {
            return false;
        }
        C0D2G c0d2g = (C0D2G) obj;
        return Intrinsics.areEqual(this.LIZ, c0d2g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d2g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d2g.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0d2g.LIZLLL) && Intrinsics.areEqual(this.LJ, c0d2g.LJ) && Intrinsics.areEqual(this.LJFF, c0d2g.LJFF) && Intrinsics.areEqual(this.LJI, c0d2g.LJI) && Intrinsics.areEqual(this.LJII, c0d2g.LJII);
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
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.LJII;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewBaseInfo(userId=");
        sb.append(this.LIZ);
        sb.append(", appId=");
        sb.append(this.LIZIZ);
        sb.append(", hostAppId=");
        sb.append(this.LIZJ);
        sb.append(", promotionId=");
        sb.append(this.LIZLLL);
        sb.append(", productId=");
        sb.append(this.LJ);
        sb.append(", bizIdentity=");
        sb.append(this.LJFF);
        sb.append(", channelId=");
        sb.append(this.LJI);
        sb.append(", channelType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0D2G() {
        this(null, null, null, null, null, null, null, null);
    }

    public C0D2G(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = num;
    }
}
