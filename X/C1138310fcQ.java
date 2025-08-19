package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fcQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138310fcQ {

    @SerializedName("widget_fold_state")
    public final Integer LIZ;

    @SerializedName("widget_loop_state")
    public final Integer LIZIZ;

    @SerializedName("extra_task_page_jump_link")
    public final JsonElement LIZJ;

    @SerializedName("luckybag_state")
    public final Integer LIZLLL;

    @SerializedName("block_read_top_view")
    public final Boolean LJ;

    @SerializedName("block_task_page_widget")
    public final Boolean LJFF;

    @SerializedName("bubble_info")
    public final C1132340fSn LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1138310fcQ)) {
            return false;
        }
        C1138310fcQ c1138310fcQ = (C1138310fcQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1138310fcQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1138310fcQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1138310fcQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1138310fcQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1138310fcQ.LJ) && Intrinsics.areEqual(this.LJFF, c1138310fcQ.LJFF) && Intrinsics.areEqual(this.LJI, c1138310fcQ.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        JsonElement jsonElement = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C1132340fSn c1132340fSn = this.LJI;
        return iHashCode6 + (c1132340fSn != null ? c1132340fSn.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinTaskExitData(widgetFoldStatus=");
        sb.append(this.LIZ);
        sb.append(", widgetLoopStatus=");
        sb.append(this.LIZIZ);
        sb.append(", extraTaskPageJumpLink=");
        sb.append(this.LIZJ);
        sb.append(", luckybagState=");
        sb.append(this.LIZLLL);
        sb.append(", blockReadTopView=");
        sb.append(this.LJ);
        sb.append(", blockTaskPageWidget=");
        sb.append(this.LJFF);
        sb.append(", bubbleInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LJ;
    }

    public final Boolean LIZIZ() {
        return this.LJFF;
    }

    public final C1132340fSn LIZJ() {
        return this.LJI;
    }

    public final JsonElement LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LIZ;
    }

    public final Integer LJI() {
        return this.LIZIZ;
    }

    public C1138310fcQ() {
        this(-1, -1, null, -1, Boolean.FALSE, Boolean.FALSE, null);
    }

    public C1138310fcQ(Integer num, Integer num2, JsonElement jsonElement, Integer num3, Boolean bool, Boolean bool2, C1132340fSn c1132340fSn) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = jsonElement;
        this.LIZLLL = num3;
        this.LJ = bool;
        this.LJFF = bool2;
        this.LJI = c1132340fSn;
    }
}
