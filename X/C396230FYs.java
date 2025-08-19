package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396230FYs {

    @SerializedName("sub_title")
    public final String LIZ;

    @SerializedName("highlight_title")
    public final String LIZIZ;

    @SerializedName("cancel_btn_text")
    public final String LIZJ;

    @SerializedName("clear_msg_success_toast")
    public final String LIZLLL;

    @SerializedName("clear_msg_fail_toast")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C396230FYs)) {
            return false;
        }
        C396230FYs c396230FYs = (C396230FYs) obj;
        return Intrinsics.areEqual(this.LIZ, c396230FYs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c396230FYs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c396230FYs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c396230FYs.LIZLLL) && Intrinsics.areEqual(this.LJ, c396230FYs.LJ);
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
        sb.append("Config(subTitle=");
        sb.append(this.LIZ);
        sb.append(", highlightTitle=");
        sb.append(this.LIZIZ);
        sb.append(", cancelBtnText=");
        sb.append(this.LIZJ);
        sb.append(", clearMsgSuccessToast=");
        sb.append(this.LIZLLL);
        sb.append(", clearMsgFailToast=");
        sb.append(this.LJ);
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
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C396230FYs() {
        this("该聊天记录将在你的所有登录设备上同步清空，无法恢复", "确认清空聊天记录", "取消", "已清空聊天记录", "清空失败，请重试");
    }

    public C396230FYs(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
