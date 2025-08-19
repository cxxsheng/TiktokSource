package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209890hTs {

    @SerializedName("display_gaokao_guidance")
    public final Boolean LIZ;

    @SerializedName("is_gaokao_intent")
    public final Boolean LIZIZ;

    @SerializedName("gaokao_intent_query_count")
    public final Integer LIZJ;

    @SerializedName("bar_display_time")
    public final Integer LIZLLL;

    @SerializedName("bar_style_display_time_gap")
    public final Integer LJ;

    @SerializedName("display_info")
    public final C1209870hTq LJFF;

    @SerializedName("gaokao_expire_time")
    public final Long LJI;

    @SerializedName("use_bar_style")
    public final Boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209890hTs)) {
            return false;
        }
        C1209890hTs c1209890hTs = (C1209890hTs) obj;
        return Intrinsics.areEqual(this.LIZ, c1209890hTs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1209890hTs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1209890hTs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1209890hTs.LIZLLL) && Intrinsics.areEqual(this.LJ, c1209890hTs.LJ) && Intrinsics.areEqual(this.LJFF, c1209890hTs.LJFF) && Intrinsics.areEqual(this.LJI, c1209890hTs.LJI) && Intrinsics.areEqual(this.LJII, c1209890hTs.LJII);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        C1209870hTq c1209870hTq = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1209870hTq == null ? 0 : c1209870hTq.hashCode())) * 31;
        Long l = this.LJI;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool3 = this.LJII;
        return iHashCode7 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GaokaoAiSearch2025(displayGaokaoGuidance=");
        sb.append(this.LIZ);
        sb.append(", isGaokaoIntent=");
        sb.append(this.LIZIZ);
        sb.append(", gaokaoIntentQueryCount=");
        sb.append(this.LIZJ);
        sb.append(", barDisplayTime=");
        sb.append(this.LIZLLL);
        sb.append(", barStyleDisplayTimeGap=");
        sb.append(this.LJ);
        sb.append(", displayInfo=");
        sb.append(this.LJFF);
        sb.append(", gaokaoExpireTime=");
        sb.append(this.LJI);
        sb.append(", useBarStyle=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public final C1209870hTq LIZLLL() {
        return this.LJFF;
    }

    public final Boolean LJ() {
        return this.LIZIZ;
    }

    public C1209890hTs(Boolean bool, Boolean bool2, Integer num, Integer num2, Integer num3, C1209870hTq c1209870hTq, Long l, Boolean bool3) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = num3;
        this.LJFF = c1209870hTq;
        this.LJI = l;
        this.LJII = bool3;
    }
}
