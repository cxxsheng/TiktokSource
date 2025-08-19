package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y22, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846110y22 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("left_text")
    public final String LIZIZ;

    @SerializedName("right_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1846110y22)) {
            return false;
        }
        C1846110y22 c1846110y22 = (C1846110y22) obj;
        return this.LIZ == c1846110y22.LIZ && Intrinsics.areEqual(this.LIZIZ, c1846110y22.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1846110y22.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMBanFloatingTipConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", leftText=");
        sb.append(this.LIZIZ);
        sb.append(", rightText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C1846110y22() {
        this(true, "账号状态异常，消息发送失败", "查看详情");
    }

    public C1846110y22(boolean z, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
