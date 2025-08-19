package X;

import com.bytedance.scene.Scene;
import com.livecore.base.tinyjson.annotations.Serialized;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0OZP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OZP {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;

    @Serialized("MediaCodecOMX")
    public JSONArray MediaCodecOMX;

    @Serialized("TPCheckLeakWhenRef0")
    public boolean TPCheckLeakWhenRef0;

    @Serialized("TPCrashLooperWhiteList")
    public JSONObject TPCrashLooperWhiteList;

    @Serialized("TPEnableThreadPoolMode")
    public boolean TPEnableThreadPoolMode;

    @Serialized("TPLayerControl")
    public boolean TPLayerControl;

    @Serialized("TPThreadAliveTimeMs")
    public int TPThreadAliveTimeMs;

    @Serialized("TPUsingNativeThread")
    public boolean TPUsingNativeThread;

    @Serialized("tdi_lite_config")
    public C0OYX TdiLiteConfig;

    @Serialized("UnReleaseInInputStream")
    public boolean UnReleaseInInputStream;

    @Serialized("aCodec")
    public String aCodec;

    @Serialized("adm_ab_config")
    public String admABConfig;

    @Serialized("adm_enable_adm_stats_report")
    public boolean admEnableADMStatsReport;

    @Serialized("adm_enable_aux_stream_report")
    public boolean admEnableAuxReport;

    @Serialized("adm_hardware_audio_effect_table")
    public JSONObject admHardwareAudioEffectTable;

    @Serialized("adm_server_cfg")
    public JSONObject admServerConfig;

    @Serialized("adm_sub_type")
    public int admSubType;

    @Serialized("adm_type")
    public int admType;

    @Serialized("aecAutoSwitch")
    public boolean aecAutoSwitch;

    @Serialized("audioBitrate")
    public int audioBitrate;

    @Serialized("audioCalDBSwitch")
    public int audioCalDBSwitch;

    @Serialized("audioChannel")
    public int audioChannel;

    @Serialized("audioDecodeChannels")
    public int audioDecodeChannels;

    @Serialized("audioDecodeSampleRate")
    public int audioDecodeSampleRate;

    @Serialized("audioFilterAsyncReportError")
    public boolean audioFilterAsyncReportError;

    @Serialized("audioProfile")
    public String audioProfileStr;

    @Serialized("audioRenderSinkStartOpt")
    public boolean audioRenderSinkStartOpt;

    @Serialized("audioSample")
    public int audioSample;

    @Serialized("audioVariableBitrateMode")
    public int audioVariableBitrateMode;

    @Serialized("audioVariableBitrateSwitch")
    public boolean audioVariableBitrateSwitch;

    @Serialized("bmf_auto_bright")
    public JSONObject autoBrightParams;

    @Serialized("autoRepush")
    public JSONObject autoRepushConfig;

    @Serialized("auxThreadPriority")
    public int auxThreadPriority;

    @Serialized("backoffReconnect")
    public boolean backoffReconnect;

    @Serialized("bgMode")
    public int bgMode;

    @Serialized("bgModeLastFrameUseProcessedFrame")
    public boolean bgModeLastFrameUseProcessedFrame;

    @Serialized("BgPushWithAdaptedResolution")
    public boolean bgPushWithAdaptedResolution;

    @Serialized("bitrateRatio")
    public double bitrateRatio;

    @Serialized("bitrate_strategy")
    public int bitrateStrategy;

    @Serialized("br_table")
    public C627170Oc4 brTable;

    @Serialized("business_id")
    public String businessId;

    @Serialized("byteaudio_internal_auto_volume")
    public boolean byteAudioInternalAutoVolume;

    @Serialized("byteaudio_internal_mix_bgm")
    public boolean byteAudioInternalMixBgm;

    @Serialized("byteVC1MosaicIssueOptimizeLevel")
    public int byteVC1MosaicIssueOptimizeLevel;

    @Serialized("byteVC1Preset")
    public int byteVC1Preset;

    @Serialized("cameraSwitchInternal")
    public boolean cameraSwitchInternal;

    @Serialized("cap_adapted_height")
    public int capAdaptedHeight;

    @Serialized("cap_adapted_quirks")
    public int capAdaptedQuirks;

    @Serialized("cap_adapted_width")
    public int capAdaptedWidth;

    @Serialized("capHeightRate")
    public Double capHeightRate;

    @Serialized("capWidthRate")
    public Double capWidthRate;

    @Serialized("captureReleaseLockOpt")
    public boolean captureReleaseLockOpt;

    @Serialized("catchMediaTaskMax")
    public int catchMediaTaskMax;

    @Serialized("changeEncodeFpsThreshold")
    public int changeEncodeFpsThreshold;

    @Serialized("changeEncodeFpsVersion")
    public int changeEncodeFpsVersion;

    @Serialized("checkEncodeFpsInterval")
    public int checkEncodeFpsInterval;

    @Serialized("closeReceiverAsync")
    public boolean closeReceiverAsync;

    @Serialized("bmf_color_hist")
    public JSONObject colorHistParams;

    @Serialized("defaultBitrate")
    public int defaultBitrate;

    @Serialized("disAbleBitrateAdjust")
    public int disAbleBitrateAdjust;

    @Serialized("disable2DTrans")
    public boolean disable2DTrans;

    @Serialized("disableCropScale")
    public boolean disableCropScale;

    @Serialized("disableDropFrames")
    public boolean disableDropFrames;

    @Serialized("disableEffect")
    public boolean disableEffect;

    @Serialized("disableMixWhenSingleLayerOnly")
    public boolean disableMixWhenSingleLayerOnly;

    @Serialized("disable_set_cap_adapted_quirks")
    public boolean disableSetCapAdaptedQuirks;

    @Serialized("disableUpdateVideoCapture")
    public boolean disableUpdateVideoCapture;

    @Serialized("dumpEffectInOut")
    public JSONObject dumpEffectInOut;

    @Serialized("dumpEncodeFrames")
    public JSONObject dumpEncodeFrames;

    @Serialized("dumpOesTo2D")
    public JSONObject dumpOesTo2D;

    @Serialized("dumpRtcIn")
    public JSONObject dumpRtcIn;

    @Serialized("dumpRtcOut")
    public JSONObject dumpRtcOut;

    @Serialized("dumpScreen")
    public JSONObject dumpScreen;

    @Serialized("EffectLogLevel")
    public int effectLogLevel;

    @Serialized("enableADMCloseMicFix")
    public boolean enableADMCloseMicFix;

    @Serialized("enableADMDeviceEventReport")
    public boolean enableADMDeviceEventReport;

    @Serialized("enableADMInitNotOpenMicFix")
    public boolean enableADMInitNotOpenMicFix;

    @Serialized("enableADMLSBundleCrashFix")
    public boolean enableADMLSBundleCrashFix;

    @Serialized("enableAbortRequest")
    public boolean enableAbortRequest;

    @Serialized("enableAddRtmNackList")
    public boolean enableAddRtmNackList;

    @Serialized("enableAddSeiListener")
    public boolean enableAddSeiListener;

    @Serialized("adm_enable_aec_on_headset_mode")
    public boolean enableAecOnHeadsetMode;

    @Serialized("EnableAlgorithmSyncer")
    public boolean enableAlgorithmSyncer;

    @Serialized("enableAudioConsumeAsync")
    public boolean enableAudioConsumeAsync;

    @Serialized("enableAudioDecodedDataCallback")
    public boolean enableAudioDecodedDataCallback;

    @Serialized("enableAudioDriverPictureV2")
    public boolean enableAudioDriverPictureV2;

    @Serialized("enableAudioTimestampAscend")
    public boolean enableAudioTimestampAscend;

    @Serialized("enableAutoFitAlphaPlanar")
    public boolean enableAutoFitAlphaPlanar;

    @Serialized("enable_auto_volume")
    public boolean enableAutoVolume;

    @Serialized("enableBFrame")
    public boolean enableBFrame;

    @Serialized("enableByteAudioFilterOptimized")
    public boolean enableByteAudioFilterOptimized;

    @Serialized("enableCalculateAudioLoudness")
    public boolean enableCalculateAudioLoudness;

    @Serialized("enableCapAdaptedChooseStrategyOpt")
    public boolean enableCapAdaptedChooseStrategyOpt;

    @Serialized("enableCaptureListener")
    public boolean enableCaptureListener;

    @Serialized("enableChooseBestCaptureResolution")
    public boolean enableChooseBestCaptureResolution;

    @Serialized("enableConstantTimePeriodGop")
    public boolean enableConstantTimePeriodGop;

    @Serialized("EnableDropFrameWhenNoBuffer")
    public boolean enableDropFrameWhenNoBuffer;

    @Serialized("enableEarMonitorRoute")
    public boolean enableEarMonitorRoute;

    @Serialized("enableExternalEffect")
    public boolean enableExternalEffect;

    @Serialized("enable_ffmpeg_avframe_reused")
    public boolean enableFFmpegAvframeReused;

    @Serialized("EnableFindContour")
    public boolean enableFindContour;

    @Serialized("fixConnecFailCDNIP")
    public boolean enableFixConnecFailCDNIP;

    @Serialized("enableFixCrossIsp")
    public boolean enableFixCrossIsp;

    @Serialized("enableFixEffectAudioIssue")
    public boolean enableFixEffectAudioIssue;

    @Serialized("enableGetFrameQP")
    public boolean enableGetFrameQP;

    @Serialized("enable_getproperty_anr_fix")
    public boolean enableGetPropertyANRFix;

    @Serialized("enableGlFenceAfterEffect")
    public boolean enableGlFenceAfterEffect;

    @Serialized("enableHardEncBFrame")
    public int enableHardEncBFrame;

    @Serialized("enableHardwareQPSetting")
    public boolean enableHardwareQPSetting;

    @Serialized("enableKaraokFilterCpp")
    public boolean enableKaraokFilterCpp;

    @Serialized("enableKtvAccurateProgress")
    public boolean enableKtvAccurateProgressFromVpaas;

    @Serialized("enableMatrixOpt")
    public boolean enableMatrixOpt;

    @Serialized("enableMaxTimePeriodGopSec")
    public double enableMaxTimePeriodGopSec;

    @Serialized("enable_motion_sense")
    public boolean enableMotionSense;

    @Serialized("enable_motion_sense_log")
    public boolean enableMotionSenseLog;

    @Serialized("enableNew3ARmsStatistics")
    public boolean enableNew3ARmsStatistics;

    @Serialized("enableNewNetWorkQuality")
    public boolean enableNewNetWorkQuality;

    @Serialized("enable_ns_work_thread")
    public boolean enableNsInWorkThread;

    @Serialized("enableOesEncodeResetThread")
    public boolean enableOesEncodeResetThread;

    @Serialized("enableOptimizeAudioInputStream")
    public boolean enableOptimizeAudioInputStream;

    @Serialized("enableOptimizeAudioMicObserver")
    public boolean enableOptimizeAudioMicObserver;

    @Serialized("pitchShift")
    public boolean enablePitchShift;

    @Serialized("enablePulseGeneratorFilter")
    public boolean enablePulseGeneratorFilterFromVpaas;

    @Serialized("enable_push_stall_statistics")
    public boolean enablePushStallStatistics;

    @Serialized("enableRenderStallStats")
    public boolean enableRenderStallStats;

    @Serialized("enableRtmpConnectRedirect")
    public boolean enableRtmpConnectRedirect;

    @Serialized("enableRtmpSendRedirect")
    public boolean enableRtmpSendRedirect;

    @Serialized("enableSamiMemLeakFix")
    public boolean enableSamiMemLeakFix;

    @Serialized("enableScreenAudioEchoCancellation")
    public boolean enableScreenAudioEchoCancellation;

    @Serialized("enableScreenAudioStereoCapture")
    public boolean enableScreenAudioStereoCapture;

    @Serialized("screenCaptureRetry")
    public boolean enableScreenCaptureRetry;

    @Serialized("enableSeekANRFix")
    public boolean enableSeekANRFix;

    @Serialized("enableSeiProcessor")
    public boolean enableSeiProcessor;

    @Serialized("enableSingleChorusTwoVoicesFix")
    public boolean enableSingleChorusTwoVoicesFix;

    @Serialized("enable_siti")
    public boolean enableSiti;

    @Serialized("enable_siti_log")
    public boolean enableSitiLog;

    @Serialized("enableStereoProcess")
    public boolean enableStereoProcess;

    @Serialized("enable_tcp_cork")
    public boolean enableTcpCork;

    @Serialized("enable_tdi_lite")
    public boolean enableTdiLite;

    @Serialized("enable_tdi_lite_log")
    public boolean enableTdiLiteLog;

    @Serialized("EnableThreeBuffer")
    public boolean enableThreeBuffer;

    @Serialized("enableVendorAdvanceAudio")
    public boolean enableVendorAdvanceAudio;

    @Serialized("enable_mixer_render_init_opt")
    public boolean enable_mixer_render_init_opt;

    @Serialized("enable_render_fixed_size")
    public boolean enable_render_fixed_size;

    @Serialized("enc_strategy_config")
    public C0OYV encStrategyConfig;

    @Serialized("fallback_fps_map")
    public JSONObject fallbackFpsMap;

    @Serialized("fenceUsingClientWait")
    public boolean fenceUsingClientWait;

    @Serialized("FilterBufferPoolSize")
    public int filterBufferPoolSize;

    @Serialized("FilterBufferPoolSyncMode")
    public boolean filterBufferPoolSyncMode;

    @Serialized("FilterProcessType")
    public int filterProcessType;

    @Serialized("fixExternalCameraBgModeBitMapError")
    public boolean fixExternalCameraBgModeBitMapError;

    @Serialized("forceAlignTo16")
    public boolean forceAlignTo16;

    @Serialized("ForceGlFinish")
    public boolean forceGlFinish;

    @Serialized("forceUseRealGlVersion")
    public boolean forceUseRealGlVersion;

    @Serialized("fps")
    public int fps;

    @Serialized("frameRateMode")
    public int frameRateMode;

    @Serialized("gamma_correction")
    public boolean gammaCorrectionOnExternVideoCapture;

    @Serialized("getLiveStreamInfoSyncGetMicDB")
    public boolean getLiveStreamInfoSyncGetMicDB;

    @Serialized("glFilter")
    public String glFilter;

    @Serialized("gopSec")
    public float gopSec;

    @Serialized("guardTransportSetupUri")
    public boolean guardTransportSetupUri;

    @Serialized("hardwareEncodeQPCfg")
    public JSONObject hardwareEncodeQPCfg;

    @Serialized("hwBitrateMode")
    public String hwBitrateMode;

    @Serialized("hw_encode_oes")
    public boolean hwEncodeOes;

    @Serialized("iSizeFactor")
    public double iSizeFactor;

    @Serialized("interact_fallback_fps")
    public boolean interactFallbackFps;

    @Serialized("interactRenderSinkSkipJni")
    public boolean interactRenderSinkSkipJni;

    @Serialized("isEnableLocalTransfer")
    public boolean isEnableLocalTransfer;

    @Serialized("IsScreenRecordDisableMixer")
    public boolean isScreenRecordDisableMixer;

    @Serialized("layerCreateTrackOptimize")
    public boolean layerCreateTrackOptimize;

    @Serialized("live_fallback_fps")
    public boolean liveFallbackFps;

    @Serialized("live_gl_version")
    public int liveGlVersion;

    @Serialized("liveioSettings")
    public String liveioSettings;

    @Serialized("logFieldMask")
    public int logFieldMask;

    @Serialized("delayEnableAec")
    public boolean mDelayEnableAec;

    @Serialized("markLayerBFrame")
    public boolean markLayerBFrame;

    @Serialized("maxBitrate")
    public int maxBitrate;

    @Serialized("maxChangeEncodeFpsTimes")
    public int maxChangeEncodeFpsTimes;

    @Serialized("maxReconnectInterval")
    public int maxReconnectInterval;

    @Serialized("minBitrate")
    public int minBitrate;

    @Serialized("motion_sense_config")
    public C0OYY motionSenseConfig;

    @Serialized("mutex_callback_log")
    public boolean mutexCallbackLog;

    @Serialized("NeedChangeModeWhenTriggetEncoder")
    public boolean needChangeModeWhenTriggetEncoder;

    @Serialized("need_report_video_mixer")
    public boolean needReportVideoMixerInfo;

    @Serialized("NeedUpdateByteAudioConfig")
    public boolean needUpdateByteAudioConfig;

    @Serialized("networkDetect")
    public JSONObject networkDetectParam;

    @Serialized("newSendCacheConfig")
    public boolean newSendCacheConfig;

    @Serialized("nodeProbeFixIspIssue")
    public boolean nodeProbeFixIspIssue;

    @Serialized("noise_evaluate")
    public JSONObject noiseEvaluateParams;

    @Serialized("noise_suppress")
    public double noiseSuppress;

    @Serialized("oneKeyProcess")
    public C625780OZp oneKeyProcess;

    @Serialized("optimizedRemoveTrack")
    public boolean optimizedRemoveTrack;

    @Serialized("pauseFps")
    public int pauseFps;

    @Serialized("previewFps")
    public int previewFps;

    @Serialized("previewRenderSinkSkipJni")
    public boolean previewRenderSinkSkipJni;

    @Serialized("publishPlanarRender")
    public boolean publishPlanarRender;

    @Serialized("push_stream_result_report_second")
    public int pushStreamResultReportSecond;

    @Serialized("qId")
    public String qosId;

    @Serialized("qIdV2")
    public JSONObject qosIdV2;

    @Serialized("rate_control_config")
    public C0OYS rateControlConfig;

    @Serialized("reconnectImmediately")
    public boolean reconnectImmediately;

    @Serialized("reconnectInterval")
    public int reconnectInterval;

    @Serialized("recorderManagerReleaseCrashFix")
    public int recorderManagerReleaseCrashFix;

    @Serialized("redundantCallbackOpt")
    public boolean redundantCallbackOpt;

    @Serialized("release_adm_early")
    public boolean releaseADMEarly;

    @Serialized("renderFilterCrashFix")
    public boolean renderFilterCrashFix;

    @Serialized("renderFilterDropFirstFrames")
    public int renderFilterDropFirstFrames;

    @Serialized("restartCameraWhenChangeResolution")
    public boolean restartCameraWhenChangeResolution;

    @Serialized("retryConnectCount")
    public int retryConnectCount;

    @Serialized("roi")
    public final C0OZS roi;

    @Serialized("rtmNackListParam")
    public String rtmNackListParam;

    @Serialized("rtmpConnectRedirectCount")
    public int rtmpConnectRedirectCount;

    @Serialized("rtmpLockOpt")
    public boolean rtmpLockOpt;

    @Serialized("enableRtmpSendRedirectCount")
    public int rtmpSendRedirectCount;

    @Serialized("rtsBweThreshhold")
    public int rtsBweThreshhold;

    @Serialized("rtsConfig")
    public String rtsConfig;

    @Serialized("SamiDiagnosisInVpaas")
    public JSONObject samiDiagnosisInVpaas;

    @Serialized(Scene.SCENE_SERVICE)
    public int scene;

    @Serialized("seiProcessorInterval")
    public int seiProcessorInterval;

    @Serialized("seiProcessorSendRoi")
    public boolean seiProcessorSendRoi;

    @Serialized("setInitBitrateToMax")
    public int setInitBitrateToMax;

    @Serialized("SettinsByteAudioConfigLevel")
    public boolean settinsByteAudioConfigLevel;

    @Serialized("showRoiRegion")
    public boolean showRoiRegion;

    @Serialized("siti_config")
    public C0OYU sitiConfig;

    @Serialized("siti_strategy_ver")
    public int siti_strategy_ver;

    @Serialized("softwareEncoderBitRateRatioMaxtoDefault")
    public double softwareEncoderBitRateRatioMaxtoDefault;

    @Serialized("softwareEncoderBitRateRatioMintoDefault")
    public double softwareEncoderBitRateRatioMintoDefault;

    @Serialized("softwareEncoderMinMaxBitrateAdjust")
    public int softwareEncoderMinMaxBitrateAdjust;

    @Serialized("stopBaePushStreamWhenServerMix")
    public boolean stopBaePushStreamWhenServerMix;

    @Serialized("streamPublishSuccessInterval")
    public int streamPublishSuccessInterval;

    @Serialized("adm_support_hardware_ear_monitor")
    public int supportHardWareEarMonitor;

    @Serialized("timestampSynMode")
    public int timestampSynMode;

    @Serialized("uploadLogInterval")
    public int uploadLogInterval;

    @Serialized("useByteVC1Plugin")
    public boolean useByteVC1Plugin;

    @Serialized("useHardware")
    public boolean useHardwareEncode;

    @Serialized("useMediaCodecVCPlugin")
    public boolean useMediaCodecVCPlugin;

    @Serialized("useMediaEngineNewLiveCore")
    public boolean useMediaEngineNewLiveCore;

    @Serialized("useRtmPluginTransport")
    public boolean useRtmPluginTransport;

    @Serialized("useRtmpPluginTransport")
    public boolean useRtmpPluginTransport;

    @Serialized("usingMainGLThreadConvertYuv")
    public boolean usingMainGLThreadConvertYuv;

    @Serialized("vCodec")
    public String vCodec;

    @Serialized("vfrSupportedRatio")
    public double vfrSupportedRatio;

    @Serialized("video_adapter_crop_mode")
    public int videoAdapterCropMode;

    @Serialized("video_adapter_disable_drop_frame")
    public boolean videoAdapterDisableDropFrame;

    @Serialized("video_adapter_drop_check_interval")
    public long videoAdapterDropCheckIntervalNs;

    @Serialized("video_adapter_enable_drop_adapter")
    public boolean videoAdapterEnableDropAdapter;

    @Serialized("video_adapter_enable_smooth")
    public boolean videoAdapterEnableSmooth;

    @Serialized("video_adapter_enable_ext_fps")
    public int videoAdapterExtFps;

    @Serialized("video_adapter_max_flu_fps")
    public long videoAdapterMaxFluFps;

    @Serialized("videoAlgorithm")
    public int videoAlgorithm;

    @Serialized("videoDenoise")
    public JSONObject videoDenoiseParams;

    @Serialized("videoEncoderStrategy")
    public C0OZV videoEncoderStrategy;

    @Serialized("frameDetect")
    public JSONObject videoFrameDetectParams;

    @Serialized("videoFrameElapseDisperse")
    public boolean videoFrameElapseDisperse;

    @Serialized("videoMixerAlwaysDeliverOnThread")
    public boolean videoMixerAlwaysDeliverOnThread;

    @Serialized("videoMixerRedrawWithRectSize")
    public boolean videoMixerRedrawWithRectSize;

    @Serialized("videoProfile")
    public String videoProfileStr;

    @Serialized("vqscore")
    public JSONObject vqScoreParams;

    @Serialized("waitNodeOptFetchIpListTime")
    public int waitNodeOptFetchIpListTime;

    @Serialized("YuvBufferAlignment")
    public int yuvBufferAlignment;

    @Serialized("yuvConverterColorRange")
    public int yuvConverterColorRange;

    @Serialized("yuvConverterCpuPerfOpt")
    public boolean yuvConverterCpuPerfOpt;

    @Serialized("YuvConverterUseBufferCnt")
    public int yuvConverterUseBufferCnt;

    @Serialized("width")
    public int width = UserPublishActiveness.INVALID_VALUE;

    @Serialized("height")
    public int height = UserPublishActiveness.INVALID_VALUE;

    public static String LIZIZ(int i, boolean z) {
        return i != 2 ? z ? "hardH264" : "bytevc0" : z ? "hardBytevc1" : "bytevc1";
    }

    public final JSONObject LIZ() {
        C0OZV c0ozv = this.videoEncoderStrategy;
        int i = this.LIZ;
        boolean z = this.useHardwareEncode;
        c0ozv.getClass();
        String strLIZIZ = LIZIZ(i, z);
        switch (strLIZIZ.hashCode()) {
            case 115462291:
                if (!strLIZIZ.equals("hardH264")) {
                    return null;
                }
                return c0ozv.hardH264Strategy;
            case 355428635:
                if (!strLIZIZ.equals("bytevc0")) {
                    return null;
                }
                return c0ozv.bytevc0Strategy;
            case 355428636:
                if (!strLIZIZ.equals("bytevc1")) {
                    return null;
                }
                return c0ozv.bytevc1Strategy;
            case 529756593:
                if (!strLIZIZ.equals("hardBytevc1")) {
                    return null;
                }
                return c0ozv.hardBytevc1Strategy;
            default:
                return null;
        }
    }

    public C0OZP() {
        Double dValueOf = Double.valueOf(0.0d);
        this.capWidthRate = dValueOf;
        this.capHeightRate = dValueOf;
        this.businessId = "";
        this.scene = 0;
        this.capAdaptedHeight = 0;
        this.capAdaptedQuirks = 1;
        this.disableSetCapAdaptedQuirks = false;
        this.videoAdapterEnableSmooth = false;
        this.videoAdapterEnableDropAdapter = false;
        this.videoAdapterDisableDropFrame = false;
        this.videoAdapterExtFps = 0;
        this.videoAdapterDropCheckIntervalNs = 1000000000L;
        this.videoAdapterMaxFluFps = 1000L;
        this.videoAdapterCropMode = 0;
        this.usingMainGLThreadConvertYuv = true;
        this.forceAlignTo16 = true;
        this.retryConnectCount = 10;
        this.reconnectInterval = 3;
        this.maxReconnectInterval = 10;
        this.backoffReconnect = false;
        this.reconnectImmediately = false;
        this.defaultBitrate = 800000;
        this.minBitrate = 0;
        this.bitrateRatio = 1.0d;
        this.disAbleBitrateAdjust = 0;
        this.setInitBitrateToMax = 0;
        this.fps = 25;
        this.enableBFrame = true;
        this.enableHardEncBFrame = 0;
        this.markLayerBFrame = false;
        this.enableGetFrameQP = false;
        this.iSizeFactor = 1.0d;
        this.gopSec = 0.0f;
        this.bitrateStrategy = 0;
        this.hwEncodeOes = false;
        this.enableOesEncodeResetThread = true;
        this.yuvConverterColorRange = -1;
        this.enableSiti = false;
        this.siti_strategy_ver = 0;
        this.isEnableLocalTransfer = false;
        this.encStrategyConfig = new C0OYV();
        this.sitiConfig = new C0OYU();
        this.enableSitiLog = false;
        this.motionSenseConfig = new C0OYY();
        this.enableMotionSense = false;
        this.enableMotionSenseLog = false;
        this.TdiLiteConfig = new C0OYX();
        this.enableTdiLite = false;
        this.enableTdiLiteLog = false;
        this.enableConstantTimePeriodGop = false;
        this.enableMaxTimePeriodGopSec = 0.0d;
        this.changeEncodeFpsVersion = 1;
        this.vfrSupportedRatio = 0.20000000298023224d;
        this.softwareEncoderMinMaxBitrateAdjust = 0;
        this.softwareEncoderBitRateRatioMaxtoDefault = 1.0d;
        this.softwareEncoderBitRateRatioMintoDefault = 1.0d;
        this.byteVC1MosaicIssueOptimizeLevel = 5;
        this.LIZ = 1;
        this.useHardwareEncode = true;
        this.useByteVC1Plugin = true;
        this.useMediaCodecVCPlugin = true;
        this.useRtmPluginTransport = false;
        this.useRtmpPluginTransport = false;
        this.useMediaEngineNewLiveCore = false;
        this.cameraSwitchInternal = true;
        this.noiseSuppress = -15.0d;
        this.enableAutoVolume = false;
        this.aecAutoSwitch = false;
        this.enableNew3ARmsStatistics = true;
        this.LIZIZ = 1;
        this.LIZJ = 1;
        this.LIZLLL = 1;
        this.LJ = 1;
        this.audioSample = 44100;
        this.audioChannel = 2;
        this.audioBitrate = 32000;
        this.audioVariableBitrateSwitch = false;
        this.audioVariableBitrateMode = 0;
        this.audioCalDBSwitch = 0;
        this.enableVendorAdvanceAudio = false;
        this.enableScreenCaptureRetry = false;
        this.qosId = "";
        this.qosIdV2 = new JSONObject();
        this.enablePitchShift = true;
        this.uploadLogInterval = 5000;
        this.enableMatrixOpt = false;
        this.newSendCacheConfig = true;
        this.enableRenderStallStats = true;
        this.needUpdateByteAudioConfig = true;
        this.audioFilterAsyncReportError = false;
        this.byteAudioInternalMixBgm = true;
        this.byteAudioInternalAutoVolume = true;
        this.enableFFmpegAvframeReused = true;
        this.needChangeModeWhenTriggetEncoder = true;
        this.isScreenRecordDisableMixer = true;
        this.previewFps = -1;
        this.publishPlanarRender = true;
        this.bgPushWithAdaptedResolution = true;
        this.settinsByteAudioConfigLevel = true;
        this.forceGlFinish = true;
        this.yuvConverterUseBufferCnt = 0;
        this.yuvConverterCpuPerfOpt = false;
        this.yuvBufferAlignment = 4;
        this.enableFindContour = true;
        this.enableNewNetWorkQuality = false;
        this.enableThreeBuffer = false;
        this.enableAlgorithmSyncer = false;
        this.enableDropFrameWhenNoBuffer = false;
        this.effectLogLevel = 3;
        this.TPThreadAliveTimeMs = 0;
        this.TPCrashLooperWhiteList = null;
        this.MediaCodecOMX = new JSONArray();
        this.TPEnableThreadPoolMode = false;
        this.TPUsingNativeThread = false;
        this.TPLayerControl = false;
        this.TPCheckLeakWhenRef0 = true;
        this.disableDropFrames = false;
        this.disableCropScale = false;
        this.disableEffect = false;
        this.disable2DTrans = false;
        this.bgMode = 1;
        this.bgModeLastFrameUseProcessedFrame = false;
        this.disableUpdateVideoCapture = true;
        this.enableChooseBestCaptureResolution = false;
        this.restartCameraWhenChangeResolution = true;
        this.captureReleaseLockOpt = false;
        this.pauseFps = 0;
        this.getLiveStreamInfoSyncGetMicDB = true;
        this.admType = 1;
        this.admSubType = 1;
        this.mutexCallbackLog = false;
        this.admABConfig = "{\"ak_switch\": {\"enable_stream_decouple\": 0}}";
        this.releaseADMEarly = false;
        this.enableGetPropertyANRFix = true;
        this.admEnableAuxReport = true;
        this.admEnableADMStatsReport = true;
        this.admServerConfig = C2358081HCh.LJ(C626070OaI.class, new Object() { // from class: X.0OaI

            @Serialized("engine_BAC")
            public C654170PeW engineBAC = new Object() { // from class: X.0PeW

                @Serialized("adm")
                public C654210Pea adm = new Object() { // from class: X.0Pea

                    @Serialized("play")
                    public C654230Pec play = new Object() { // from class: X.0Pec

                        @Serialized("chn")
                        public int chn = 2;

                        @Serialized("sr")
                        public int sr = 48000;
                    };

                    @Serialized("record")
                    public C654230Pec record = new Object() { // from class: X.0Pec

                        @Serialized("chn")
                        public int chn = 2;

                        @Serialized("sr")
                        public int sr = 48000;
                    };
                };

                @Serialized("aec")
                public C654180PeX aec = new Object() { // from class: X.0PeX

                    @Serialized("headsetusb_level")
                    public int headsetUsbLevel;

                    @Serialized("delay_mode")
                    public int delayMode = 1;

                    @Serialized("headset_level")
                    public int headsetLevel = 1;

                    @Serialized("level")
                    public int level = 2;

                    @Serialized("sw")
                    public boolean sw = true;

                    @Serialized("type")
                    public int type = 2;

                    @Serialized("aec_channel_mode")
                    public int aecChannelMode = 5;

                    @Serialized("aec_headset_channel_mode")
                    public int aecHeadsetChannelMode = 2;

                    @Serialized("aec_headsetusb_channel_mode")
                    public int aecHeadsetUsbChannelMode = 4;
                };

                @Serialized("ans")
                public C654200PeZ ans = new Object() { // from class: X.0PeZ

                    @Serialized("headset_level")
                    public int headsetLevel;

                    @Serialized("headsetusb_level")
                    public int headsetUsbLevel;

                    @Serialized("level")
                    public int level = 1;

                    @Serialized("sw")
                    public boolean sw = true;

                    @Serialized("type")
                    public int type = 2;
                };

                @Serialized("agc")
                public C654190PeY agc = new Object() { // from class: X.0PeY

                    @Serialized("headset_level")
                    public int headsetLevel;

                    @Serialized("headsetusb_level")
                    public int headsetUsbLevel;

                    @Serialized("level")
                    public int level = 1;

                    @Serialized("sw")
                    public boolean sw = true;

                    @Serialized("target_dbov")
                    public int targetDBov = 18;

                    @Serialized("mode")
                    public int mode = 3;
                };

                @Serialized("loudnorm")
                public C654220Peb loudNorm = new Object() { // from class: X.0Peb

                    @Serialized("enable_vocal_loudnorm")
                    public boolean enableVocalLoudnorm;

                    @Serialized("enable")
                    public boolean enable = true;

                    @Serialized("enable_aux_loudnorm")
                    public boolean enableAuxLoudnorm = true;

                    @Serialized("aux_target_loudness")
                    public int auxTargetLoudness = -18;

                    @Serialized("aux_max_gain")
                    public int auxNaxGain = 20;

                    @Serialized("aux_min_gain")
                    public int auxMinGain = -10;
                };

                @Serialized("version")
                public String version = "live_android_audio_default";
            };
        });
        this.supportHardWareEarMonitor = 0;
        this.admHardwareAudioEffectTable = null;
        this.enableAecOnHeadsetMode = true;
        this.rtmpLockOpt = false;
        this.rtsConfig = "";
        this.rtsBweThreshhold = 0;
        this.liveioSettings = "";
        this.liveGlVersion = UserPublishActiveness.INVALID_VALUE;
        this.filterBufferPoolSize = 4;
        this.filterBufferPoolSyncMode = false;
        this.filterProcessType = 1;
        this.needReportVideoMixerInfo = false;
        this.pushStreamResultReportSecond = 10;
        this.enableByteAudioFilterOptimized = false;
        this.audioRenderSinkStartOpt = false;
        this.redundantCallbackOpt = false;
        this.previewRenderSinkSkipJni = false;
        this.interactRenderSinkSkipJni = false;
        this.enableCalculateAudioLoudness = false;
        this.streamPublishSuccessInterval = 3;
        this.liveFallbackFps = false;
        this.interactFallbackFps = false;
        this.fallbackFpsMap = null;
        this.autoBrightParams = null;
        this.noiseEvaluateParams = null;
        this.vqScoreParams = null;
        this.colorHistParams = null;
        this.videoDenoiseParams = null;
        this.gammaCorrectionOnExternVideoCapture = false;
        this.guardTransportSetupUri = true;
        this.enableAbortRequest = false;
        this.enable_render_fixed_size = false;
        this.enable_mixer_render_init_opt = false;
        this.timestampSynMode = 0;
        this.enableGlFenceAfterEffect = false;
        this.forceUseRealGlVersion = false;
        this.fenceUsingClientWait = false;
        this.enableSeiProcessor = false;
        this.seiProcessorSendRoi = false;
        this.seiProcessorInterval = -1;
        this.samiDiagnosisInVpaas = null;
        this.enableKtvAccurateProgressFromVpaas = true;
        this.enablePulseGeneratorFilterFromVpaas = true;
        this.mDelayEnableAec = false;
        this.enableNsInWorkThread = true;
        this.enableStereoProcess = false;
        this.UnReleaseInInputStream = true;
        this.enableEarMonitorRoute = false;
        this.enableKaraokFilterCpp = false;
        this.enableSeekANRFix = true;
        this.enableADMLSBundleCrashFix = false;
        this.enableADMCloseMicFix = false;
        this.enableADMInitNotOpenMicFix = false;
        this.enableADMDeviceEventReport = false;
        this.auxThreadPriority = 2;
        this.closeReceiverAsync = false;
        this.hardwareEncodeQPCfg = null;
        this.enableSingleChorusTwoVoicesFix = true;
        this.enableHardwareQPSetting = false;
        this.enableAudioDecodedDataCallback = false;
        this.audioDecodeSampleRate = 16000;
        this.audioDecodeChannels = 1;
        this.catchMediaTaskMax = 0;
        this.renderFilterDropFirstFrames = 1;
        this.renderFilterCrashFix = true;
        this.videoFrameElapseDisperse = true;
        this.layerCreateTrackOptimize = true;
        this.nodeProbeFixIspIssue = false;
        this.autoRepushConfig = null;
        this.recorderManagerReleaseCrashFix = LivePhotoEditExperiments.DEFAULT;
        this.enableAudioDriverPictureV2 = true;
        this.rateControlConfig = new C0OYS();
        this.brTable = new C627170Oc4();
        this.videoFrameDetectParams = null;
        this.networkDetectParam = null;
        this.enableAddSeiListener = true;
        this.enableRtmpConnectRedirect = false;
        this.rtmpConnectRedirectCount = 0;
        this.enableRtmpSendRedirect = false;
        this.rtmpSendRedirectCount = 0;
        this.enableCaptureListener = true;
        this.videoEncoderStrategy = new C0OZV();
        this.optimizedRemoveTrack = false;
        this.roi = new C0OZS();
        this.videoAlgorithm = UserPublishActiveness.INVALID_VALUE;
        this.oneKeyProcess = new C625780OZp();
        this.enableScreenAudioStereoCapture = false;
        this.enableScreenAudioEchoCancellation = true;
        this.enableFixConnecFailCDNIP = true;
        this.enableOptimizeAudioMicObserver = false;
        this.enableOptimizeAudioInputStream = false;
        this.enableAudioTimestampAscend = false;
        this.stopBaePushStreamWhenServerMix = false;
        this.enableSamiMemLeakFix = false;
        this.videoMixerRedrawWithRectSize = true;
        this.enableAudioConsumeAsync = false;
        this.enableExternalEffect = false;
        this.fixExternalCameraBgModeBitMapError = true;
        this.enableFixEffectAudioIssue = true;
        this.enableCapAdaptedChooseStrategyOpt = false;
        this.disableMixWhenSingleLayerOnly = false;
        this.enableAutoFitAlphaPlanar = true;
        this.videoMixerAlwaysDeliverOnThread = false;
        this.enableFixCrossIsp = false;
        this.waitNodeOptFetchIpListTime = 1000;
        this.rtmNackListParam = "";
        this.enableAddRtmNackList = false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void LIZJ(JSONObject jSONObject) {
        C0OZV c0ozv = this.videoEncoderStrategy;
        int i = this.LIZ;
        boolean z = this.useHardwareEncode;
        c0ozv.getClass();
        String strLIZIZ = LIZIZ(i, z);
        switch (strLIZIZ.hashCode()) {
            case 115462291:
                if (strLIZIZ.equals("hardH264")) {
                    c0ozv.hardH264Strategy = jSONObject;
                    break;
                }
                break;
            case 355428635:
                if (strLIZIZ.equals("bytevc0")) {
                    c0ozv.bytevc0Strategy = jSONObject;
                    break;
                }
                break;
            case 355428636:
                if (strLIZIZ.equals("bytevc1")) {
                    c0ozv.bytevc1Strategy = jSONObject;
                    break;
                }
                break;
            case 529756593:
                if (strLIZIZ.equals("hardBytevc1")) {
                    c0ozv.hardBytevc1Strategy = jSONObject;
                    break;
                }
                break;
        }
    }
}
