package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m34, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385470m34 {

    @SerializedName("video_red_packet_uri")
    public String LIZ;

    @SerializedName("video_red_packet_id")
    public String LIZIZ;

    @SerializedName("video_red_packet_order_id")
    public String LIZJ;

    @SerializedName("first_show_time")
    public String LIZLLL;

    @SerializedName("video_red_packet_type")
    public Integer LJ;

    @SerializedName("coupon_id")
    public String LJFF;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1385470m34)) {
            return false;
        }
        C1385470m34 c1385470m34 = (C1385470m34) obj;
        return Intrinsics.areEqual(this.LIZ, c1385470m34.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1385470m34.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1385470m34.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1385470m34.LIZLLL) && Intrinsics.areEqual(this.LJ, c1385470m34.LJ) && Intrinsics.areEqual(this.LJFF, c1385470m34.LJFF) && Intrinsics.areEqual(this.LJI, c1385470m34.LJI);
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
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketPublishParams(trackUploadId=");
        sb.append(this.LIZ);
        sb.append(", redPacketId=");
        sb.append(this.LIZIZ);
        sb.append(", redPacketOrderId=");
        sb.append(this.LIZJ);
        sb.append(", firstTime=");
        sb.append(this.LIZLLL);
        sb.append(", rpType=");
        sb.append(this.LJ);
        sb.append(", couponId=");
        sb.append(this.LJFF);
        sb.append(", bizExtra=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1385470m34() {
        this(null, null, null, null, null, null, null);
    }

    public C1385470m34(String str, String str2, String str3, String str4, Integer num, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
