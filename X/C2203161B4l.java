package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.1B4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203161B4l {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("refresh_interval")
    public Long LIZIZ;

    @SerializedName("repeat_request_times")
    public long LIZJ;

    @SerializedName("request_delay_time")
    public long LIZLLL;

    @SerializedName("check_repeat_id_delay_time")
    public long LJ;

    @SerializedName("cache_invalid_when_used")
    public boolean LJFF;

    @SerializedName("enable_cover_only_download")
    public boolean LJI;

    @SerializedName("cache_cover_num")
    public int LJII;

    @SerializedName("preload_card_video_num")
    public int LJIIIIZZ;

    @SerializedName("request_cache_type")
    public int LJIIIZ;

    @SerializedName("show_loading_anim")
    public boolean LJIIJ;

    @SerializedName("download_pics_priority")
    public int LJIIJJI;

    @SerializedName("launch_app_preload_type")
    public int LJIIL;

    @SerializedName("dont_use_uncomsumed_data_for_cache")
    public boolean LJIILIIL;

    @SerializedName("jx_card_index_max")
    public int LJIILJJIL;

    @SerializedName("jx_cache_repeat_enable")
    public boolean LJIILL;

    @SerializedName("jx_cache_size")
    public int LJIILLIIL;

    @SerializedName("placer_timeout")
    public long LJIIZILJ;

    @SerializedName("tab_big_card_play_enable")
    public boolean LJIJ;

    @SerializedName("tab_big_card_play_enable_back_up")
    public boolean LJIJI;

    @SerializedName("tab_big_card_progress_use_backup")
    public boolean LJIJJ;

    @SerializedName("first_page_pics_custom_enable")
    public boolean LJIJJLI;

    @SerializedName("cache_page_user_pics_custom_enable")
    public boolean LJIL;

    @SerializedName("jx_cover_preload_type")
    public int LJJ;

    @SerializedName("jx_cover_prepare_to_draw")
    public boolean LJJI;

    @SerializedName("jx_cover_clear_type")
    public int LJJIFFI;

    @SerializedName("jx_cover_clear_wait_time")
    public long LJJII;

    @SerializedName("jx_cover_preload_width")
    public int LJJIII;

    @SerializedName("jx_cover_preload_height")
    public int LJJIIJ;

    @SerializedName("switch_pause_or_stop_enable")
    public boolean LJJIIJZLJL;

    @SerializedName("update_cache")
    public final boolean LJJIIZ;

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJII;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LJIILIIL;
    }

    public final int LJ() {
        return this.LJIIJJI;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final boolean LJII() {
        return this.LJIJJLI;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIILL;
    }

    public final int LJIIIZ() {
        return this.LJIILLIIL;
    }

    public final int LJIIJ() {
        return this.LJIILJJIL;
    }

    public final int LJIIJJI() {
        return this.LJJ;
    }

    public final int LJIIL() {
        return this.LJJIFFI;
    }

    public final long LJIILIIL() {
        return this.LJJII;
    }

    public final int LJIILJJIL() {
        return this.LJJIIJ;
    }

    public final int LJIILL() {
        return this.LJJIII;
    }

    public final boolean LJIILLIIL() {
        return this.LJJI;
    }

    public final int LJIIZILJ() {
        return this.LJIIL;
    }

    public final int LJIJ() {
        return this.LJIIIIZZ;
    }

    public final Long LJIJI() {
        return this.LIZIZ;
    }

    public final long LJIJJ() {
        return this.LIZJ;
    }

    public final long LJIJJLI() {
        return this.LIZLLL;
    }

    public final int LJIL() {
        return this.LJIIIZ;
    }

    public final boolean LJJ() {
        return this.LJIIJ;
    }

    public final boolean LJJI() {
        return this.LJJIIJZLJL;
    }

    public final boolean LJJIFFI() {
        return this.LJIJ;
    }

    public final boolean LJJII() {
        return this.LJIJI;
    }

    public final boolean LJJIII() {
        return this.LJIJJ;
    }

    public final boolean LJJIIJ() {
        return this.LJJIIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v82, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v83, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v84, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v85, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v86, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v87, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v88, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v89, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v90, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v92, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v93, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v95, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v96, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v97, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r0v98, types: [T, java.lang.Boolean] */
    public C2203161B4l() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        this.LIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
        this.LIZIZ = 3600000L;
        this.LIZJ = 3L;
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Long.valueOf(PageSessionHandleDelay.DEFAULT);
        }
        this.LIZLLL = ((Number) callScope2.getCallResult().value).longValue();
        this.LJ = 200L;
        this.LJFF = true;
        CallScope callScope3 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope3.getHasMatched()) {
            callScope3.getCallResult().value = Boolean.FALSE;
        }
        this.LJI = ((Boolean) callScope3.getCallResult().value).booleanValue();
        this.LJII = 6;
        CallScope callScope4 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope4.getHasMatched()) {
            callScope4.getCallResult().value = 4;
        }
        this.LJIIIZ = ((Number) callScope4.getCallResult().value).intValue();
        CallScope callScope5 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope5.getHasMatched()) {
            callScope5.getCallResult().value = Boolean.TRUE;
        }
        this.LJIIJ = ((Boolean) callScope5.getCallResult().value).booleanValue();
        CallScope callScope6 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope6.getHasMatched()) {
            callScope6.getCallResult().value = 3;
        }
        this.LJIIJJI = ((Number) callScope6.getCallResult().value).intValue();
        this.LJIIL = 1;
        CallScope callScope7 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope7.getHasMatched()) {
            callScope7.getCallResult().value = Boolean.FALSE;
        }
        this.LJIILIIL = ((Boolean) callScope7.getCallResult().value).booleanValue();
        this.LJIILJJIL = 20;
        CallScope callScope8 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope8.getHasMatched()) {
            callScope8.getCallResult().value = Boolean.TRUE;
        }
        this.LJIILL = ((Boolean) callScope8.getCallResult().value).booleanValue();
        CallScope callScope9 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope9.getHasMatched()) {
            callScope9.getCallResult().value = -1;
        }
        this.LJIILLIIL = ((Number) callScope9.getCallResult().value).intValue();
        this.LJIIZILJ = 1000L;
        CallScope callScope10 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope10.getHasMatched()) {
            callScope10.getCallResult().value = Boolean.TRUE;
        }
        this.LJIJ = ((Boolean) callScope10.getCallResult().value).booleanValue();
        this.LJIJI = true;
        this.LJIJJ = true;
        CallScope callScope11 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope11.getHasMatched()) {
            callScope11.getCallResult().value = Boolean.TRUE;
        }
        this.LJIJJLI = ((Boolean) callScope11.getCallResult().value).booleanValue();
        CallScope callScope12 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope12.getHasMatched()) {
            callScope12.getCallResult().value = Boolean.FALSE;
        }
        this.LJIL = ((Boolean) callScope12.getCallResult().value).booleanValue();
        CallScope callScope13 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope13.getHasMatched()) {
            callScope13.getCallResult().value = -1;
        }
        this.LJJ = ((Number) callScope13.getCallResult().value).intValue();
        CallScope callScope14 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope14.getHasMatched()) {
            callScope14.getCallResult().value = Boolean.FALSE;
        }
        this.LJJI = ((Boolean) callScope14.getCallResult().value).booleanValue();
        this.LJJIFFI = 2;
        this.LJJII = PageSessionHandleDelay.DEFAULT;
        this.LJJIII = 1440;
        this.LJJIIJ = 1920;
        CallScope callScope15 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope15.getHasMatched()) {
            callScope15.getCallResult().value = Boolean.FALSE;
        }
        this.LJJIIJZLJL = ((Boolean) callScope15.getCallResult().value).booleanValue();
    }
}
