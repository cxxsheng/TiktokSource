package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.avframework.livestreamv2.utils.NumberInit;

/* renamed from: X.0OYT, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OYT {

    @Serialized("bw_adjust_step_opt")
    public int bwAdjustStepOpt;

    @Serialized("bw_drop_frame_ratio")
    public double bwDropFrameRatio;

    @Serialized("bw_go_down_ratio")
    public double bwGoDownRatio;

    @Serialized("bw_go_up_ratio")
    public double bwGoUpRatio;

    @Serialized("bw_long_period_alpha")
    public double bwLongPeriodAlpha;

    @Serialized("bw_long_period_opt")
    public int bwLongPeriodOpt;

    @Serialized("bw_long_period_queue_size")
    public int bwLongPeriodQueueSize;

    @Serialized("bw_long_period_score")
    public double bwLongPeriodScore;

    @Serialized("bw_start_up_opt")
    public int bwStartUpOpt;

    @Serialized("bw_go_down_window_size")
    public int bwGoDownWindowSize = UserPublishActiveness.INVALID_VALUE;

    @Serialized("bw_go_up_window_size")
    public int bwGoUpWindownSize = UserPublishActiveness.INVALID_VALUE;

    @Serialized("bw_go_up_packet_thresh")
    public int bwGoUpPacketThresh = UserPublishActiveness.INVALID_VALUE;

    @Serialized("bw_go_down_score")
    public int bwGoDownScore = UserPublishActiveness.INVALID_VALUE;

    @Serialized("bitrate_adjust_interval")
    public int bitrateAdjustInterval = UserPublishActiveness.INVALID_VALUE;

    @Serialized("bw_go_up_bw_thresh")
    public int bwGoUpBwThresh = UserPublishActiveness.INVALID_VALUE;

    @Serialized("bw_go_down_bw_thresh")
    public int bwGoDownBwThresh = UserPublishActiveness.INVALID_VALUE;

    public final int LIZ() {
        return this.bitrateAdjustInterval;
    }

    public final int LIZIZ() {
        return this.bwAdjustStepOpt;
    }

    public final double LIZJ() {
        return this.bwDropFrameRatio;
    }

    public final int LIZLLL() {
        return this.bwGoDownBwThresh;
    }

    public final double LJ() {
        return this.bwGoDownRatio;
    }

    public final int LJFF() {
        return this.bwGoDownScore;
    }

    public final int LJI() {
        return this.bwGoDownWindowSize;
    }

    public final int LJII() {
        return this.bwGoUpBwThresh;
    }

    public final int LJIIIIZZ() {
        return this.bwGoUpPacketThresh;
    }

    public final double LJIIIZ() {
        return this.bwGoUpRatio;
    }

    public final int LJIIJ() {
        return this.bwGoUpWindownSize;
    }

    public final double LJIIJJI() {
        return this.bwLongPeriodAlpha;
    }

    public final int LJIIL() {
        return this.bwLongPeriodOpt;
    }

    public final int LJIILIIL() {
        return this.bwLongPeriodQueueSize;
    }

    public final double LJIILJJIL() {
        return this.bwLongPeriodScore;
    }

    public final int LJIILL() {
        return this.bwStartUpOpt;
    }

    public C0OYT() {
        double d = NumberInit.UNDEFINED_DOUBLE_VALUE;
        this.bwGoDownRatio = d;
        this.bwGoUpRatio = d;
        this.bwDropFrameRatio = d;
        this.bwStartUpOpt = UserPublishActiveness.INVALID_VALUE;
        this.bwAdjustStepOpt = UserPublishActiveness.INVALID_VALUE;
        this.bwLongPeriodOpt = UserPublishActiveness.INVALID_VALUE;
        this.bwLongPeriodQueueSize = UserPublishActiveness.INVALID_VALUE;
        this.bwLongPeriodScore = d;
        this.bwLongPeriodAlpha = d;
    }
}
