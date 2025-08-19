package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.13Gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20024213Gj {
    public static final C20024213Gj LJI = new C20024213Gj(false, "aweme_immersive_live_feed_rerank", 60, 30, 1.0f, new JsonObject());

    @SerializedName("enable_pitaya_re_rank")
    public final boolean LIZ;

    @SerializedName("business_name")
    public final String LIZIZ;

    @SerializedName("run_period")
    public final long LIZJ;

    @SerializedName("record_webcast_count")
    public final int LIZLLL;

    @SerializedName("min_run_interval")
    public final float LJ;

    @SerializedName("pitaya_re_rank_ab_params")
    public final JsonObject LJFF;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public C20024213Gj() {
        this(false, "aweme_immersive_live_feed_rerank", 60L, 30, 1.0f, new JsonObject());
    }

    static {
        new C20024213Gj(true, "aweme_immersive_live_feed_rerank", 60L, 30, 1.0f, new JsonObject());
    }

    public C20024213Gj(boolean z, String str, long j, int i, float f, JsonObject jsonObject) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = f;
        this.LJFF = jsonObject;
    }
}
