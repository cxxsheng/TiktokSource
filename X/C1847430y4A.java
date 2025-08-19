package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847430y4A {

    @SerializedName("sub_title")
    public final String LIZ;

    @SerializedName("confirm_button_text_for_follow")
    public final String LIZIZ;

    @SerializedName("confirm_button_text_for_not_follow")
    public final String LIZJ;

    @SerializedName("card_img_url")
    public final String LIZLLL;

    @SerializedName("label_text")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1847430y4A)) {
            return false;
        }
        C1847430y4A c1847430y4A = (C1847430y4A) obj;
        return Intrinsics.areEqual(this.LIZ, c1847430y4A.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1847430y4A.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1847430y4A.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1847430y4A.LIZLLL) && Intrinsics.areEqual(this.LJ, c1847430y4A.LJ);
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
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivateReflowViewConfig(subTitle=");
        sb.append(this.LIZ);
        sb.append(", confirmButtonTextForFollow=");
        sb.append(this.LIZIZ);
        sb.append(", confirmButtonTextForNoFollow=");
        sb.append(this.LIZJ);
        sb.append(", cardImgUrl=");
        sb.append(this.LIZLLL);
        sb.append(", labelText=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public C1847430y4A() {
        this("聊天得好礼，7 天最高得 10 元", "去聊天", "关注并查看", null, "激励聊天");
    }

    public C1847430y4A(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
