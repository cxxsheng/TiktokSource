package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.155n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205056155n {

    @SerializedName("maxClickCount")
    public Integer LIZ;

    @SerializedName("maxShowCount")
    public Integer LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName("subtitle")
    public String LIZLLL;

    @SerializedName("schema")
    public String LJ;

    @SerializedName("exitDay")
    public Integer LJFF;

    @SerializedName("tipToast")
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C205056155n)) {
            return false;
        }
        C205056155n c205056155n = (C205056155n) obj;
        return Intrinsics.areEqual(this.LIZ, c205056155n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c205056155n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c205056155n.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c205056155n.LIZLLL) && Intrinsics.areEqual(this.LJ, c205056155n.LJ) && Intrinsics.areEqual(this.LJFF, c205056155n.LJFF) && Intrinsics.areEqual(this.LJI, c205056155n.LJI);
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
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.LJI;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterPriseChangeConfig(clickCount=");
        sb.append(this.LIZ);
        sb.append(", showCount=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(", exitDay=");
        sb.append(this.LJFF);
        sb.append(", tipToast=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C205056155n() {
        this(1, 5, "企业机构账号重要变更通知", "查看对社交功能的影响说明", "aweme://lynxview/?surl=https%3A%2F%2Flf-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fgrowth%2Fluckycat%2Flynx%2Fbc_notification_popup%2Fpages%2Findex%2Ftemplate.js&hide_nav_bar=1&dynamic=1&should_full_screen=1&ab_params=social_lynx_stable&loading_bgcolor=00000000&container_bgcolor=00000000&trans_status_bar=1&enter_from=message&enable_prefetch=1&enable_font_scale=1&enable_view_zoom=1", 100000, "企业机构账号已不支持密友");
    }

    public C205056155n(Integer num, Integer num2, String str, String str2, String str3, Integer num3, String str4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = num3;
        this.LJI = str4;
    }
}
