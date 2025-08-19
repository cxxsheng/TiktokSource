package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137910fbm {

    @SerializedName("has_task")
    public final Boolean LIZ;

    @SerializedName("red_packet_pendant_style")
    public final Integer LIZIZ;

    @SerializedName("login_page_info")
    public final C965110b74 LIZJ;

    @SerializedName("retain_dialog_img")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1137910fbm)) {
            return false;
        }
        C1137910fbm c1137910fbm = (C1137910fbm) obj;
        return Intrinsics.areEqual(this.LIZ, c1137910fbm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1137910fbm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1137910fbm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1137910fbm.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C965110b74 c965110b74 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c965110b74 == null ? 0 : c965110b74.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketForLoginData(hasTask=");
        sb.append(this.LIZ);
        sb.append(", pendantStyle=");
        sb.append(this.LIZIZ);
        sb.append(", loginPageInfo=");
        sb.append(this.LIZJ);
        sb.append(", retainDialogImg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final C965110b74 LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public C1137910fbm() {
        this(Boolean.FALSE, null, null, 0);
    }

    public C1137910fbm(Boolean bool, Integer num, C965110b74 c965110b74, Integer num2) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = c965110b74;
        this.LIZLLL = num2;
    }
}
