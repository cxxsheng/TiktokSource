package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13FC, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13FC {
    public static final C13FC LJIILIIL = new C13FC(false, false, "sa_ad_rerank", 60, 30, 30, 3, new JsonObject(), false, null, 10, false, false);

    @SerializedName("enable_pitaya_re_rank")
    public final boolean LIZ;

    @SerializedName("enable_in_feed_rank")
    public final boolean LIZIZ;

    @SerializedName("business_name")
    public final String LIZJ;

    @SerializedName("run_period")
    public final int LIZLLL;

    @SerializedName("record_aweme_count_server")
    public final int LJ;

    @SerializedName("record_aweme_count_pitaya")
    public final int LJFF;

    @SerializedName("min_run_interval")
    public final int LJI;

    @SerializedName("pitaya_re_rank_ab_params")
    public final JsonObject LJII;

    @SerializedName("enable_client_ai_replace_hide")
    public final boolean LJIIIIZZ;

    @SerializedName("async_request_ad_params")
    public final C13FO LJIIIZ;

    @SerializedName("task_cache_size")
    public final int LJIIJ;

    @SerializedName("enable_double_rerank")
    public final boolean LJIIJJI;

    @SerializedName("search_ad_rerank_opt_enable")
    public final boolean LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13FC)) {
            return false;
        }
        C13FC c13fc = (C13FC) obj;
        return this.LIZ == c13fc.LIZ && this.LIZIZ == c13fc.LIZIZ && Intrinsics.areEqual(this.LIZJ, c13fc.LIZJ) && this.LIZLLL == c13fc.LIZLLL && this.LJ == c13fc.LJ && this.LJFF == c13fc.LJFF && this.LJI == c13fc.LJI && Intrinsics.areEqual(this.LJII, c13fc.LJII) && this.LJIIIIZZ == c13fc.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c13fc.LJIIIZ) && this.LJIIJ == c13fc.LJIIJ && this.LJIIJJI == c13fc.LJIIJJI && this.LJIIL == c13fc.LJIIL;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (((((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        JsonObject jsonObject = this.LJII;
        int iHashCode2 = (((iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        C13FO c13fo = this.LJIIIZ;
        return ((((((iHashCode2 + (c13fo != null ? c13fo.hashCode() : 0)) * 31) + this.LJIIJ) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "SearchRankABModel(enablePitayaReRank=" + this.LIZ + ", enableInFeedRank=" + this.LIZIZ + ", businessName=" + this.LIZJ + ", runPeriod=" + this.LIZLLL + ", recordAwemeCountServer=" + this.LJ + ", recordAwemeCountPitaya=" + this.LJFF + ", minRunInterval=" + this.LJI + ", pitayaReRankAbParams=" + this.LJII + ", enableClientAIReplaceHide=" + this.LJIIIIZZ + ", asyncRequestAdParams=" + this.LJIIIZ + ", taskCacheSize=" + this.LJIIJ + ", enableDoubleReRank=" + this.LJIIJJI + ", searchAdRerankOptEnable=" + this.LJIIL + ')';
    }

    public final C13FO LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LJIIJJI;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final JsonObject LJFF() {
        return this.LJII;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public final int LJII() {
        return this.LJ;
    }

    public final int LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final boolean LJIIIZ() {
        return this.LJIIL;
    }

    public final int LJIIJ() {
        return this.LJIIJ;
    }

    static {
        new C13FC(true, false, "sa_ad_rerank", 60, 30, 30, 3, new JsonObject(), false, null, 10, false, false);
    }

    public C13FC() {
        this(true, false, "sa_ad_rerank", 60, 30, 30, 3, new JsonObject(), false, null, 10, false, false);
    }

    public C13FC(boolean z, boolean z2, String str, int i, int i2, int i3, int i4, JsonObject jsonObject, boolean z3, C13FO c13fo, int i5, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = jsonObject;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = c13fo;
        this.LJIIJ = i5;
        this.LJIIJJI = z4;
        this.LJIIL = z5;
    }
}
