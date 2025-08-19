package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ep1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107680ep1 {

    @SerializedName("can_del")
    public final int LIZ;

    @SerializedName("stay_popup")
    public final C1107720ep5 LIZIZ;

    @SerializedName("reopen_bubble")
    public final C0CZC LIZJ;

    @SerializedName("del_interaction_style")
    public final Integer LIZLLL;

    @SerializedName("close_pendant_config")
    public final C04CH LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1107680ep1)) {
            return false;
        }
        C1107680ep1 c1107680ep1 = (C1107680ep1) obj;
        return this.LIZ == c1107680ep1.LIZ && Intrinsics.areEqual(this.LIZIZ, c1107680ep1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1107680ep1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1107680ep1.LIZLLL) && Intrinsics.areEqual(this.LJ, c1107680ep1.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1107720ep5 c1107720ep5 = this.LIZIZ;
        int iHashCode = (i + (c1107720ep5 == null ? 0 : c1107720ep5.hashCode())) * 31;
        C0CZC c0czc = this.LIZJ;
        int iHashCode2 = (iHashCode + (c0czc == null ? 0 : c0czc.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C04CH c04ch = this.LJ;
        return iHashCode3 + (c04ch != null ? c04ch.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DelConf(canDel=");
        sb.append(this.LIZ);
        sb.append(", stayPopup=");
        sb.append(this.LIZIZ);
        sb.append(", reopenBubble=");
        sb.append(this.LIZJ);
        sb.append(", delInteractionStyle=");
        sb.append(this.LIZLLL);
        sb.append(", closePendantConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final C04CH LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final C1107720ep5 LIZLLL() {
        return this.LIZIZ;
    }

    public C1107680ep1() {
        this(1, new C1107720ep5("确认删除金币挂件吗", "删除挂件后，看视频将无法获得金币", new C0UUG("删除"), new C0UUG("暂不删除")), new C0CZC("看视频,赚金币", "已开启", 3), null, null);
    }

    public C1107680ep1(int i, C1107720ep5 c1107720ep5, C0CZC c0czc, Integer num, C04CH c04ch) {
        this.LIZ = i;
        this.LIZIZ = c1107720ep5;
        this.LIZJ = c0czc;
        this.LIZLLL = num;
        this.LJ = c04ch;
    }
}
