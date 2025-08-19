package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import org.json.JSONObject;

/* renamed from: X.0OYR, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OYR {

    @Serialized("bw_probe_opt_cfg")
    public JSONObject bwProbeOptCfg;

    @Serialized("quic_config_json")
    public JSONObject quicConfigJson;

    @Serialized("quic_engine_param")
    public JSONObject quicEngineParam;

    @Serialized("enable_save_scfg")
    public int enableSaveScfg = UserPublishActiveness.INVALID_VALUE;

    @Serialized("congestion_type")
    public int congestionType = UserPublishActiveness.INVALID_VALUE;

    @Serialized("loss_detection_type")
    public int lossDetectionType = UserPublishActiveness.INVALID_VALUE;

    @Serialized("quic_version")
    public int quicVersion = 43;

    @Serialized("log_level")
    public int logLevel = UserPublishActiveness.INVALID_VALUE;

    @Serialized("adapt_est_bw_to_quic_bw")
    public int adatEstBwToQuicBw = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_cert_verify")
    public int enableCertVerify = UserPublishActiveness.INVALID_VALUE;

    @Serialized("init_mtu")
    public int initMtu = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_mtu_discovery")
    public int enableMtuDiscovery = UserPublishActiveness.INVALID_VALUE;

    @Serialized("init_cwnd")
    public int initCwnd = UserPublishActiveness.INVALID_VALUE;

    @Serialized("default_retransmit_time")
    public int defaultRetransmitTime = UserPublishActiveness.INVALID_VALUE;

    @Serialized("fix_stream_fin_and_rst")
    public int fixStreamFinAndRst = UserPublishActiveness.INVALID_VALUE;

    @Serialized("send_buffer_size")
    public int sendBufferSize = UserPublishActiveness.INVALID_VALUE;

    @Serialized("recv_buffer_size")
    public int recvBufferSize = UserPublishActiveness.INVALID_VALUE;

    @Serialized("fix_packet_writer")
    public int fixPacketWriter = UserPublishActiveness.INVALID_VALUE;

    @Serialized("ignore_socket_write_error")
    public int ignoreSocketWriterError = UserPublishActiveness.INVALID_VALUE;

    @Serialized("bw_window_size")
    public int bwWindowSize = UserPublishActiveness.INVALID_VALUE;

    @Serialized("rtt_window_size")
    public int rttWindowSize = UserPublishActiveness.INVALID_VALUE;

    @Serialized("probe_bw_random_cycle_length")
    public int probeBwRandomCycleLength = UserPublishActiveness.INVALID_VALUE;

    @Serialized("probe_rtt_gain")
    public int probeRttGain = UserPublishActiveness.INVALID_VALUE;

    @Serialized("protocol_downgrade")
    public int protocolDowngrade = UserPublishActiveness.INVALID_VALUE;

    @Serialized("protocol_retryTimes")
    public int protocolRetryTimes = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_downgrade_in_send")
    public int enableDowngradeInSend = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_ip_switch_opt")
    public int enableIpSwitch = UserPublishActiveness.INVALID_VALUE;

    @Serialized("disable_ipv6")
    public int disableIpv6 = UserPublishActiveness.INVALID_VALUE;

    @Serialized("retry_count")
    public int retryCount = UserPublishActiveness.INVALID_VALUE;

    @Serialized("abkey_protocol_downgrade")
    public int abkeyProtocolDowngrade = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_bbrinfo_report")
    public int enbaleBbrInfoReport = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_bbr_optimize")
    public int enbaleBbrOptimize = UserPublishActiveness.INVALID_VALUE;

    @Serialized("open_timeout")
    public int openTimeOut = UserPublishActiveness.INVALID_VALUE;

    @Serialized("read_write_timeout")
    public int rwTimeOut = UserPublishActiveness.INVALID_VALUE;

    @Serialized("enable_optimize_memory_copy")
    public int enableOptimizeMemoryCopy = UserPublishActiveness.INVALID_VALUE;

    @Serialized("use_quic_time_v2")
    public int useQuicTimeV2 = UserPublishActiveness.INVALID_VALUE;

    @Serialized("init_quic_type")
    public int initQuicType = UserPublishActiveness.INVALID_VALUE;

    @Serialized("lsquic_open_block")
    public int lsquicOpenBlock = UserPublishActiveness.INVALID_VALUE;

    public final int LIZ() {
        return this.abkeyProtocolDowngrade;
    }

    public final int LIZIZ() {
        return this.adatEstBwToQuicBw;
    }

    public final JSONObject LIZJ() {
        return this.bwProbeOptCfg;
    }

    public final int LIZLLL() {
        return this.bwWindowSize;
    }

    public final int LJ() {
        return this.congestionType;
    }

    public final int LJFF() {
        return this.defaultRetransmitTime;
    }

    public final int LJI() {
        return this.disableIpv6;
    }

    public final int LJII() {
        return this.enableCertVerify;
    }

    public final int LJIIIIZZ() {
        return this.enableDowngradeInSend;
    }

    public final int LJIIIZ() {
        return this.enableIpSwitch;
    }

    public final int LJIIJ() {
        return this.enableMtuDiscovery;
    }

    public final int LJIIJJI() {
        return this.enableOptimizeMemoryCopy;
    }

    public final int LJIIL() {
        return this.enableSaveScfg;
    }

    public final int LJIILIIL() {
        return this.enbaleBbrInfoReport;
    }

    public final int LJIILJJIL() {
        return this.enbaleBbrOptimize;
    }

    public final int LJIILL() {
        return this.fixPacketWriter;
    }

    public final int LJIILLIIL() {
        return this.fixStreamFinAndRst;
    }

    public final int LJIIZILJ() {
        return this.ignoreSocketWriterError;
    }

    public final int LJIJ() {
        return this.initCwnd;
    }

    public final int LJIJI() {
        return this.initMtu;
    }

    public final int LJIJJ() {
        return this.initQuicType;
    }

    public final int LJIJJLI() {
        return this.logLevel;
    }

    public final int LJIL() {
        return this.lossDetectionType;
    }

    public final int LJJ() {
        return this.lsquicOpenBlock;
    }

    public final int LJJI() {
        return this.openTimeOut;
    }

    public final int LJJIFFI() {
        return this.probeBwRandomCycleLength;
    }

    public final int LJJII() {
        return this.probeRttGain;
    }

    public final int LJJIII() {
        return this.protocolDowngrade;
    }

    public final int LJJIIJ() {
        return this.protocolRetryTimes;
    }

    public final JSONObject LJJIIJZLJL() {
        return this.quicConfigJson;
    }

    public final JSONObject LJJIIZ() {
        return this.quicEngineParam;
    }

    public final int LJJIIZI() {
        return this.quicVersion;
    }

    public final int LJJIJ() {
        return this.recvBufferSize;
    }

    public final int LJJIJIIJI() {
        return this.retryCount;
    }

    public final int LJJIJIIJIL() {
        return this.rttWindowSize;
    }

    public final int LJJIJIL() {
        return this.rwTimeOut;
    }

    public final int LJJIJL() {
        return this.sendBufferSize;
    }

    public final int LJJIJLIJ() {
        return this.useQuicTimeV2;
    }
}
