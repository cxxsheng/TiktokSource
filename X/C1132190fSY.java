package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fSY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132190fSY {

    @SerializedName("is_open")
    public final Boolean LIZ;

    @SerializedName("play_open_guide")
    public final Boolean LIZIZ;

    @SerializedName("ad_feed_vv_config")
    public final C778710UZu LIZJ;

    @SerializedName("award_amount")
    public final Integer LIZLLL;

    @SerializedName("can_get_award")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1132190fSY)) {
            return false;
        }
        C1132190fSY c1132190fSY = (C1132190fSY) obj;
        return Intrinsics.areEqual(this.LIZ, c1132190fSY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1132190fSY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1132190fSY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1132190fSY.LIZLLL) && Intrinsics.areEqual(this.LJ, c1132190fSY.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C778710UZu c778710UZu = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c778710UZu == null ? 0 : c778710UZu.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdCoinsTaskModel(isTaskOpen=");
        sb.append(this.LIZ);
        sb.append(", shouldPlayOpenGuideAnimation=");
        sb.append(this.LIZIZ);
        sb.append(", addFeedVVConfig=");
        sb.append(this.LIZJ);
        sb.append(", awardAmount=");
        sb.append(this.LIZLLL);
        sb.append(", canGetAward=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C778710UZu LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final Boolean LJ() {
        return this.LIZ;
    }

    public C1132190fSY() {
        this(null, null, null, null, null);
    }

    public C1132190fSY(Boolean bool, Boolean bool2, C778710UZu c778710UZu, Integer num, Boolean bool3) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = c778710UZu;
        this.LIZLLL = num;
        this.LJ = bool3;
    }
}
