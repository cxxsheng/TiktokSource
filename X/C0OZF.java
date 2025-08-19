package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0OZF, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OZF {

    @Serialized("Common")
    public C0OZH commonParams = new C0OZH();

    @Serialized("Switch")
    public C0OZR switchParams = new C0OZR();

    @Serialized("rtmpq")
    public C0OYR quicParams = new C0OYR();

    @Serialized("node_opt")
    public C0OYZ nodeOpt = new C0OYZ();

    @Serialized("rtmp_cache_cfg")
    public C0OYQ rtmpCacheConfig = new C0OYQ();

    @Serialized("SuggestProtocol")
    public String suggestProtocol = "";

    @Serialized("RtmpPorts")
    public Map<String, Integer> rtmpPorts = new HashMap();

    @Serialized("PushStall")
    public C625520OYp pushStallConfig = new C625520OYp();

    @Serialized("CaptureBase")
    public C0OZW captureBase = new C0OZW();

    @Serialized("PushBase")
    public C0OZP mPushBase = new C0OZP();

    @Serialized("Interact")
    public C640570Oxg mVPassInteractCfg = new C640570Oxg();

    @Serialized("UploadBWProbe")
    public C0OZE mUploadBWProbeParams = new C0OZE();

    @Serialized("enable_global_gl_shared_context_mutex")
    public boolean enableGlobalGlSharedContextMutex = false;

    @Serialized("gl_tracer_count")
    public int gLTracerCount = 0;

    @Serialized("psnr_statistics")
    public C625370OYa psnrStatisics = new C625370OYa();

    @Serialized("logLevel")
    public int logLevel = UserPublishActiveness.INVALID_VALUE;

    @Serialized("live_enable_karaoke_regulator")
    public boolean enableKaraokeRegulator = true;

    @Serialized("enable_aec_v2")
    public boolean enableAecV2Algorithm = true;

    @Serialized("adm_enable_ns")
    public int nsModeOnAecV2 = 0;

    @Serialized("adm_enable_agc")
    public boolean agcEnableOnAecV2Mode = false;

    @Serialized("adm_recording_type")
    public String admRecordingType = "opensles";

    @Serialized("adm_player_type")
    public String admPlayerType = "opensles";

    @Serialized("adm_render_mix_enable_read_mode")
    public boolean admRenderMode = true;
}
