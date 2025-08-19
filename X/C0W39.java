package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W39, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W39 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("sub_title")
    public final String LIZIZ;

    @SerializedName("left_btn_text")
    public final String LIZJ;

    @SerializedName("right_btn_text")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0W39)) {
            return false;
        }
        C0W39 c0w39 = (C0W39) obj;
        return Intrinsics.areEqual(this.LIZ, c0w39.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0w39.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0w39.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0w39.LIZLLL);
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
        sb.append("TurnOffConfig(title=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", leftBtnText=");
        sb.append(this.LIZJ);
        sb.append(", rightBtnText=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C0W39() {
        this("关闭私密账号？", "关闭后任何人都能查看你的作品，关注你无须申请。请注意：待处理的关注申请会直接通过。", "再想想", "确认关闭");
    }

    public C0W39(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
