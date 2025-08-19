package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19gF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21642819gF {

    @SerializedName("report_duration")
    public final int LIZ;

    @SerializedName("enable_animate_bg")
    public final boolean LIZIZ;

    @SerializedName("max_temp_watch_duration")
    public final long LIZJ;

    @SerializedName("temp_end_view_alpha")
    public final float LIZLLL;

    @SerializedName("portrait_temp_watch_bg_url")
    public final String LJ;

    @SerializedName("landscape_temp_watch_bg_url")
    public final String LJFF;

    @SerializedName("replay_generating_url")
    public final String LJI;

    @SerializedName("core_log_enable")
    public final boolean LJII;

    @SerializedName("auto_re_enter_room")
    public final boolean LJIIIIZZ;

    @SerializedName("smooth_enter_room")
    public final boolean LJIIIZ;

    @SerializedName("temp_watch_end_player_blur")
    public final boolean LJIIJ;

    @SerializedName("replay_generating_url_live_end")
    public final String LJIIJJI;

    @SerializedName("temp_watch_end_player_freeze")
    public final boolean LJIIL;

    @SerializedName("temp_watch_refresh_stream_data_interval")
    public final long LJIILIIL;

    public final boolean LIZ() {
        return this.LJII;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LJIIJ;
    }

    public final boolean LJI() {
        return this.LJIIL;
    }

    public C21642819gF() {
        this(10, true, 300L, 0.98f, "https://p9.douyinpic.com/aweme-client-static-resource/ttlive_paid_temp_watch_portrait.webp~tplv-obj.image", "https://p9.douyinpic.com/aweme-client-static-resource/ttlive_paid_temp_watch_landscape.webp~tplv-obj.image", "https://p9.douyinpic.com/aweme-client-static-resource/ttlive_paid_live_replay_generating_new.webp~tplv-obj.image", true, false, true, true, "https://p9.douyinpic.com/aweme-client-static-resource/ttlive_replay_generating_new.webp~tplv-obj.image", false, 20L);
    }

    public C21642819gF(int i, boolean z, long j, float f, String portraitTempWatchBgUrl, String landscapeTempWatchBgUrl, String replayGeneratingUrl, boolean z2, boolean z3, boolean z4, boolean z5, String replayGeneratingUrlLiveEnd, boolean z6, long j2) {
        Intrinsics.checkNotNullParameter(portraitTempWatchBgUrl, "portraitTempWatchBgUrl");
        Intrinsics.checkNotNullParameter(landscapeTempWatchBgUrl, "landscapeTempWatchBgUrl");
        Intrinsics.checkNotNullParameter(replayGeneratingUrl, "replayGeneratingUrl");
        Intrinsics.checkNotNullParameter(replayGeneratingUrlLiveEnd, "replayGeneratingUrlLiveEnd");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = f;
        this.LJ = portraitTempWatchBgUrl;
        this.LJFF = landscapeTempWatchBgUrl;
        this.LJI = replayGeneratingUrl;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = z4;
        this.LJIIJ = z5;
        this.LJIIJJI = replayGeneratingUrlLiveEnd;
        this.LJIIL = z6;
        this.LJIILIIL = j2;
    }
}
