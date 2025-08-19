package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.avframework.livestreamv2.utils.NumberInit;

/* renamed from: X.0OYQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OYQ {

    @Serialized("dns_timeout")
    public int dnsTimeout;

    @Serialized("drop_encode_fps")
    public boolean dropEncodeFps;

    @Serialized("getaddrinfo_opt")
    public int getaddrinfoOpt;

    @Serialized("max_fps_factor")
    public double maxFpsFactor;

    @Serialized("min_fps_factor")
    public double minFpsFactor;

    @Serialized("rtmps_noblock_io")
    public int rtmpsNoblockIo;

    @Serialized("bw_est_cfg")
    public final C0OYT rtmpBwEstCfg = new C0OYT();

    @Serialized("lw_reconnect_cfg")
    public final C0OYW rtmpReconnectCfg = new C0OYW();
    public int LIZ = UserPublishActiveness.INVALID_VALUE;

    @Serialized("min_video_fps")
    public int minVideoFps = UserPublishActiveness.INVALID_VALUE;

    @Serialized("max_video_fps")
    public int maxVideoFps = UserPublishActiveness.INVALID_VALUE;

    @Serialized("max_interleave_delta")
    public int maxInterLeaveDelta = UserPublishActiveness.INVALID_VALUE;

    @Serialized("drop_video_frame_threshold_I")
    public int dropVideoFrameThresholdI = UserPublishActiveness.INVALID_VALUE;

    @Serialized("drop_video_frame_threshold_P")
    public int dropVideoFrameThresholdP = UserPublishActiveness.INVALID_VALUE;

    @Serialized("drop_video_frame_threshold_B")
    public int dropVideoFrameThresholdB = UserPublishActiveness.INVALID_VALUE;

    @Serialized("audio_send_stall_threshold")
    public int audioSendStallThreshold = UserPublishActiveness.INVALID_VALUE;

    @Serialized("video_send_stall_threshold")
    public int videoSendStallThreshold = UserPublishActiveness.INVALID_VALUE;

    @Serialized("log_interval_ms")
    public int logIntervalMS = UserPublishActiveness.INVALID_VALUE;

    @Serialized("android_net_info_opt")
    public int androidNetInfoOpt = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_report_stall_log")
    public int enableReportStallLog = UserPublishActiveness.INVALID_VALUE;

    @Serialized("use_pkt_inTime")
    public int usePktInTime = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_report_net_info")
    public int enablereportNetInfo = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_refactor_report_net_info")
    public int enableRefactorReportNetInfo = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_fps_adjust")
    public int enableFpsAdjust = UserPublishActiveness.INVALID_VALUE;

    @Serialized("open_timeout")
    public int openTimeOut = UserPublishActiveness.INVALID_VALUE;

    @Serialized("read_write_timeout")
    public int rwTimeOut = UserPublishActiveness.INVALID_VALUE;

    @Serialized("rtmp_time_rotation")
    public int rtmpTimeRotation = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_rtmp_stopPoll")
    public int enableRtmpStopPoll = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_report_bw_time")
    public int enableReportBwTime = UserPublishActiveness.INVALID_VALUE;

    @Serialized("bw_time_report_threshold")
    public int bwTimeReportThreshold = UserPublishActiveness.INVALID_VALUE;

    @Serialized("bw_time_report_keep_win")
    public int bwTimeReportKeepWin = UserPublishActiveness.INVALID_VALUE;

    @Serialized("disable_dns_parse_with_ip")
    public int disableDnsParseWithIp = UserPublishActiveness.INVALID_VALUE;

    @Serialized("disable_drop_frame")
    public int disableDropFrame = UserPublishActiveness.INVALID_VALUE;

    @Serialized("change_drop_frame_order")
    public int changeDropFrameOrder = UserPublishActiveness.INVALID_VALUE;

    @Serialized("bw_keep_win_for_fps")
    public int bwKeepWinForFps = UserPublishActiveness.INVALID_VALUE;

    @Serialized("chunk_send_opt")
    public int chunkSendOpt = UserPublishActiveness.INVALID_VALUE;

    @Serialized("set_fps_opt")
    public int setFpsOpt = UserPublishActiveness.INVALID_VALUE;

    public final int LIZ() {
        return this.androidNetInfoOpt;
    }

    public final int LIZIZ() {
        return this.audioSendStallThreshold;
    }

    public final int LIZJ() {
        return this.bwKeepWinForFps;
    }

    public final int LIZLLL() {
        return this.bwTimeReportKeepWin;
    }

    public final int LJ() {
        return this.bwTimeReportThreshold;
    }

    public final int LJFF() {
        return this.changeDropFrameOrder;
    }

    public final int LJI() {
        return this.chunkSendOpt;
    }

    public final int LJII() {
        return this.disableDnsParseWithIp;
    }

    public final int LJIIIIZZ() {
        return this.disableDropFrame;
    }

    public final int LJIIIZ() {
        return this.dnsTimeout;
    }

    public final boolean LJIIJ() {
        return this.dropEncodeFps;
    }

    public final int LJIIJJI() {
        return this.dropVideoFrameThresholdB;
    }

    public final int LJIIL() {
        return this.dropVideoFrameThresholdI;
    }

    public final int LJIILIIL() {
        return this.dropVideoFrameThresholdP;
    }

    public final int LJIILJJIL() {
        return this.enableFpsAdjust;
    }

    public final int LJIILL() {
        return this.enableRefactorReportNetInfo;
    }

    public final int LJIILLIIL() {
        return this.enableReportBwTime;
    }

    public final int LJIIZILJ() {
        return this.enableReportStallLog;
    }

    public final int LJIJ() {
        return this.enableRtmpStopPoll;
    }

    public final int LJIJI() {
        return this.enablereportNetInfo;
    }

    public final int LJIJJ() {
        return this.getaddrinfoOpt;
    }

    public final int LJIJJLI() {
        return this.logIntervalMS;
    }

    public final double LJIL() {
        return this.maxFpsFactor;
    }

    public final int LJJ() {
        return this.maxInterLeaveDelta;
    }

    public final int LJJI() {
        return this.maxVideoFps;
    }

    public final double LJJIFFI() {
        return this.minFpsFactor;
    }

    public final int LJJII() {
        return this.minVideoFps;
    }

    public final int LJJIII() {
        return this.openTimeOut;
    }

    public final C0OYT LJJIIJ() {
        return this.rtmpBwEstCfg;
    }

    public final C0OYW LJJIIJZLJL() {
        return this.rtmpReconnectCfg;
    }

    public final int LJJIIZ() {
        return this.rtmpTimeRotation;
    }

    public final int LJJIIZI() {
        return this.rtmpsNoblockIo;
    }

    public final int LJJIJ() {
        return this.rwTimeOut;
    }

    public final int LJJIJIIJI() {
        return this.setFpsOpt;
    }

    public final int LJJIJIIJIL() {
        return this.usePktInTime;
    }

    public final int LJJIJIL() {
        return this.videoSendStallThreshold;
    }

    public C0OYQ() {
        double d = NumberInit.UNDEFINED_DOUBLE_VALUE;
        this.maxFpsFactor = d;
        this.minFpsFactor = d;
        this.rtmpsNoblockIo = UserPublishActiveness.INVALID_VALUE;
        this.getaddrinfoOpt = UserPublishActiveness.INVALID_VALUE;
        this.dnsTimeout = UserPublishActiveness.INVALID_VALUE;
    }

    public final void LJJIJL(int i) {
        this.maxVideoFps = i;
    }

    public final void LJJIJLIJ(int i) {
        this.minVideoFps = i;
    }
}
