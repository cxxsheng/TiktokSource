package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05fY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1452105fY {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("first_item_text")
    public final String LIZIZ;

    @SerializedName("first_item_sub_text")
    public final String LIZJ;

    @SerializedName("second_item_text")
    public final String LIZLLL;

    @SerializedName("second_item_sub_text")
    public final String LJ;

    @SerializedName("i_know_button_title")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1452105fY)) {
            return false;
        }
        C1452105fY c1452105fY = (C1452105fY) obj;
        return Intrinsics.areEqual(this.LIZ, c1452105fY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1452105fY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1452105fY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1452105fY.LIZLLL) && Intrinsics.areEqual(this.LJ, c1452105fY.LJ) && Intrinsics.areEqual(this.LJFF, c1452105fY.LJFF);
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
        sb.append("CloseFriendsExplanationPanelConfig(title=");
        sb.append(this.LIZ);
        sb.append(", firstItemText=");
        sb.append(this.LIZIZ);
        sb.append(", firstItemsSubText=");
        sb.append(this.LIZJ);
        sb.append(", secondItemText=");
        sb.append(this.LIZLLL);
        sb.append(", secondItemsSubText=");
        sb.append(this.LJ);
        sb.append(", buttonIKnowTitle=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C1452105fY() {
        this("关于密友", "标记你的朋友为密友", "有些内容，只分享给最亲密的人看", "快速识别密友发布的内容", "密友可见的内容会有紫色的特殊标记", "我知道了");
    }

    public C1452105fY(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
