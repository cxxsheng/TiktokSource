package X;

import com.google.gson.annotations.SerializedName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.1B6R, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B6R {

    @SerializedName("feed_api_thread_priority_enable")
    public boolean LIZ;

    @SerializedName("feed_api_thread_priority")
    public int LIZIZ;

    @SerializedName("feed_api_task_priority_enable")
    public boolean LIZJ;

    @SerializedName("feed_preload_collection_opt_enable")
    public boolean LIZLLL;

    @SerializedName("feed_preload_fling_opt_enable")
    public boolean LJ;

    @SerializedName("feed_preload_fling_time_ms")
    public int LJFF;

    @SerializedName("feed_preload_loadmore_opt_enable")
    public boolean LJI;

    @SerializedName("feed_preload_soft_reference_opt_enable")
    public boolean LJII;

    @SerializedName("feed_preload_refresh_opt_enable")
    public boolean LJIIIIZZ;

    @SerializedName("feed_memory_cache_hit_opt_enable")
    public boolean LJIIIZ;

    @SerializedName("feed_left_slide_opt_enable")
    public boolean LJIIJ;

    @SerializedName("feed_click_back_opt_enable")
    public boolean LJIIJJI;

    @SerializedName("feed_click_back_use_unconsumed")
    public boolean LJIIL;

    @SerializedName("cancel_preload_on_refresh")
    public boolean LJIILIIL;

    public final boolean LIZ() {
        return this.LJIILIIL;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LJIIL;
    }

    public final boolean LJFF() {
        return this.LJIIIZ;
    }

    public final boolean LJI() {
        return this.LIZLLL;
    }

    public final boolean LJII() {
        return this.LJ;
    }

    public final int LJIIIIZZ() {
        return this.LJFF;
    }

    public final boolean LJIIIZ() {
        return this.LJI;
    }

    public final boolean LJIIJ() {
        return this.LJII;
    }

    public final boolean LJIIJJI() {
        return this.LJIIIIZZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    public C1B6R() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        this.LIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
        this.LIZIZ = -19;
        this.LJFF = 800;
        this.LJIIIIZZ = true;
        this.LJIIIZ = true;
        this.LJIIJ = true;
        this.LJIIL = true;
    }
}
