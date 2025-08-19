package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W37, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W37 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("sub_title")
    public final String LIZIZ;

    @SerializedName("left_btn_text")
    public final String LIZJ;

    @SerializedName("right_btn_text")
    public final String LIZLLL;

    @SerializedName("left_btn_text_v2")
    public final String LJ;

    @SerializedName("right_btn_text_v2")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0W37)) {
            return false;
        }
        C0W37 c0w37 = (C0W37) obj;
        return Intrinsics.areEqual(this.LIZ, c0w37.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0w37.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0w37.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0w37.LIZLLL) && Intrinsics.areEqual(this.LJ, c0w37.LJ) && Intrinsics.areEqual(this.LJFF, c0w37.LJFF);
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
        sb.append("TurnOnConfig(title=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", leftBtnText=");
        sb.append(this.LIZJ);
        sb.append(", rightBtnText=");
        sb.append(this.LIZLLL);
        sb.append(", leftBtnTextV2=");
        sb.append(this.LJ);
        sb.append(", rightBtnTextV2=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C0W37() {
        this("开启私密账号？", "开启后陌生人无法找到你，你的名片和作品不会被推荐。你的作品只有粉丝可见，他人关注你需要向你申请。", "创建新账号", "确定开启", "再想想", "继续");
    }

    public C0W37(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
