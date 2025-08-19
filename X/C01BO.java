package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.ab.SlideDegreeOpt;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2Config;
import com.ss.android.ugc.aweme.classpreload.experiment.PreloadClassConfig;
import com.ss.android.ugc.aweme.degrade.experiment.BizDegradeConfig;
import com.ss.android.ugc.aweme.experiment.ABGsonParcelOptAB;
import com.ss.android.ugc.aweme.experiment.CommentPreloadConfig;
import com.ss.android.ugc.aweme.experiment.CommentPreloadOptAB;
import com.ss.android.ugc.aweme.experiment.LaunchConfig;
import com.ss.android.ugc.aweme.experiment.VideoDetailLaunchOptAB;
import com.ss.android.ugc.aweme.experiment.ViewInflateOptAB;
import com.ss.android.ugc.aweme.ipc.IPCOptAB;
import com.ss.android.ugc.aweme.ipc.IPCOptConfig;
import com.ss.android.ugc.aweme.ipc.NetInfoOptAB;
import com.ss.android.ugc.aweme.ipc.NetInfoOptConfig;
import com.ss.android.ugc.aweme.ml.ab.SmartPreloadExperiment;
import com.ss.android.ugc.aweme.opt.ad.PreloadClassAB;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp;
import com.ss.android.ugc.aweme.video.ClickPreloadExp;
import com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment;
import com.ss.android.ugc.aweme.video.preload.experiment.PreloadPromptExp;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;
import com.ss.android.ugc.aweme.video.simkit.PlayerGlobalConfigImpl;
import com.ss.android.ugc.aweme.video.simplayer.PlayerExperimentImpl;
import com.ss.android.ugc.aweme.video.simpreloader.PreloaderExperiment;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerGlobalConfig;
import kotlin.Lazy;

/* renamed from: X.01BO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BO {
    public static void LIZIZ() {
        PlayerExperimentImpl playerExperimentImpl = new PlayerExperimentImpl();
        playerExperimentImpl.PlayerAbSuperResolutionVideoDurationExp();
        playerExperimentImpl.getVolLoudUnity();
        playerExperimentImpl.enableIntertrust();
        playerExperimentImpl.enableIntertrustDemotion();
        playerExperimentImpl.PreloadProcessDataExperiment();
        playerExperimentImpl.Bytevc1PlayAddrPolicyUnifyExperiment();
        playerExperimentImpl.PlayeAbVIDDashHijackRetryEnableExp();
        playerExperimentImpl.PlayerAbABRStartUpModelExp();
        playerExperimentImpl.PlayerAbABRSwitchCsModelExp();
        playerExperimentImpl.PlayerAbABRSwitchSensitivityExp();
        playerExperimentImpl.PlayerAbABRTimerIntervalMillExp();
        playerExperimentImpl.PlayerAbABRBandwidthParamExp();
        playerExperimentImpl.PlayerAbABRStallPenaltyParamExp();
        playerExperimentImpl.PlayerAbABRSwitchPenaltyParamExp();
        playerExperimentImpl.PlayeAbFixPrepareSeqTmpEnableExp();
        playerExperimentImpl.PlayeAbDashHijackRetryEnableExp();
        playerExperimentImpl.ABRFixedLevel();
        playerExperimentImpl.ABR4GMaxResolutionIndex();
        playerExperimentImpl.frameWait();
        playerExperimentImpl.videoBitRateEnabled();
        playerExperimentImpl.isDashABREnabled();
        playerExperimentImpl.playEventLogEnabled();
        playerExperimentImpl.getSuperResolutionStrategyConstDash();
        playerExperimentImpl.isAsyncInit();
        playerExperimentImpl.get265DecodeType();
        playerExperimentImpl.PlayeAbEnableCustomizeThreadPoolExp();
        playerExperimentImpl.isDirectUrlCheckInfoEnable();
        playerExperimentImpl.enableCdnUrlExpiredExperiment();
        playerExperimentImpl.cdnUrlExpiredOffset();
        playerExperimentImpl.enableBufferTimeControl();
        playerExperimentImpl.cacheDuration(0);
        playerExperimentImpl.resumeFileIoBlockDurationThreshold();
        playerExperimentImpl.memCacheVideoDurationThreshold();
    }

    public static void LIZJ() {
        PlayerGlobalConfigImpl playerGlobalConfigImpl = new PlayerGlobalConfigImpl();
        PlayerGlobalConfig.CC.$default$isPrepareAhead(playerGlobalConfigImpl);
        playerGlobalConfigImpl.getPlayerType();
        playerGlobalConfigImpl.getRenderType();
        playerGlobalConfigImpl.isMultiPlayer();
        playerGlobalConfigImpl.isEnableBytevc1();
        playerGlobalConfigImpl.isEnableBytevc1BlackList();
        playerGlobalConfigImpl.isUseSurfaceView();
        playerGlobalConfigImpl.isUseSurfaceControl();
        playerGlobalConfigImpl.isPrerenderSurfaceSlowSetFix();
        playerGlobalConfigImpl.isCallbackCompletionFix();
        playerGlobalConfigImpl.getPlayerBackgroundSleepStrategy();
        playerGlobalConfigImpl.getBitrateModelThreshold();
        playerGlobalConfigImpl.getPreloadType();
        playerGlobalConfigImpl.forceHttps();
        playerGlobalConfigImpl.isDynamicBitrateEnable();
        playerGlobalConfigImpl.shouldForceToKeepSurfaceBelowKITKAT();
        playerGlobalConfigImpl.isAsyncInit();
        playerGlobalConfigImpl.getPlayerFramesWait();
        playerGlobalConfigImpl.isUseVideoTextureRenderer();
        playerGlobalConfigImpl.isEnablePlayerLogV2();
        playerGlobalConfigImpl.isEnableSurfaceLifeCycleNotification();
        PlayerGlobalConfig.CC.$default$getPredictLabelResult(playerGlobalConfigImpl);
        PlayerGlobalConfig.CC.$default$isPowerModeHandlerEnable(playerGlobalConfigImpl);
    }

    public static void LIZLLL() {
        PreloaderExperiment preloaderExperiment = new PreloaderExperiment();
        preloaderExperiment.PreloadTypeExperiment();
        preloaderExperiment.PlayerAbABRAlgoExp();
        preloaderExperiment.PlayerAbABRSpeedPredictAlgoExp();
        preloaderExperiment.PlayerAbABRSpeedPredictTimeIntervalExp();
        preloaderExperiment.PlayerAbDashPreloadAudioFirstExp();
        preloaderExperiment.PlayerAbBackupDnsTypeExp();
        preloaderExperiment.PlayerAbMainDnsDelayTimeExp();
        preloaderExperiment.PlayerAbMainDnsTypeExp();
        preloaderExperiment.P2pStragetyEnableSyndnsExperiment();
        preloaderExperiment.P2pStragetyExpiredTimeExperiment();
        preloaderExperiment.P2pStragetyMaxBufferingTimeExperiment();
        preloaderExperiment.P2pStragetyMaxLeaveWaitTimeExperiment();
        preloaderExperiment.P2pStragetyMinNetSpeedExperiment();
        preloaderExperiment.P2pStragetyMinPlayNumberExperiment();
        preloaderExperiment.P2pStragetyXyLibValueExperiment();
        preloaderExperiment.DisableVideocacheLocalServerExperiment();
        preloaderExperiment.EnableGetCDNLogExperiment();
        preloaderExperiment.EnableP2pStragetyControlExperiment();
        preloaderExperiment.EnginePreloaderConcurrentNumExperiment();
        preloaderExperiment.EnginePreloaderConfigExperiment();
        preloaderExperiment.EnginePreloaderEnableNetworkChangedListenExperiment();
        preloaderExperiment.EnginePreloaderOpenTimeoutExperiment();
        preloaderExperiment.EnginePreloaderPreloadStrategyExperiment();
        preloaderExperiment.EnginePreloaderRWTimeoutExperiment();
        preloaderExperiment.EnginePreloaderStackOrQueueExperiment();
        preloaderExperiment.EnginePreloaderTlsSessionTimeoutExperiment();
        preloaderExperiment.PlayerAbChecksumLevelExp();
        preloaderExperiment.PlayerAbEnableDebugLogExp();
        preloaderExperiment.PlayerAbMedialoaderAccessCheckLevelExp();
        preloaderExperiment.PlayerAbMediaLoaderCheckPreloadLevelExp();
        preloaderExperiment.PlayerAbMedialoaderEnableBackupDnsIPExp();
        preloaderExperiment.PlayerAbMedialoaderEnableBenchmarkExp();
        preloaderExperiment.PlayerAbMedialoaderEnableDnsLogExp();
        preloaderExperiment.PlayerAbMedialoaderEnableDnsParallelExp();
        preloaderExperiment.PlayerAbMedialoaderEnableDnsRefreshExp();
        preloaderExperiment.PlayerAbMedialoaderEnableFileExtendBuffer();
        preloaderExperiment.PlayerAbMedialoaderEnableFileRingBuffer();
        preloaderExperiment.PlayerAbMedialoaderEnablePreconneExp();
        preloaderExperiment.PlayerAbMedialoaderEnableSpeedCoefficientExp();
        preloaderExperiment.PlayerAbMedialoaderEnableTaskReuseExp();
        preloaderExperiment.PlayerAbMedialoaderEnableTLSSessionReuseExp();
        preloaderExperiment.PlayerAbMedialoaderGoogleDnsHostExp();
        preloaderExperiment.PlayerAbMedialoaderHeaderDataMemCache();
        preloaderExperiment.PlayerAbMedialoaderIpv4Num();
        preloaderExperiment.PlayerAbMedialoaderIpv6Num();
        preloaderExperiment.PlayerAbMedialoaderLazyBufferPoolEnableExp();
        preloaderExperiment.PlayerAbMedialoaderOwnDnsHostExp();
        preloaderExperiment.PlayerAbMedialoaderPreconnectNumExp();
        preloaderExperiment.PlayerAbMedialoaderTaskReuseParallelNextThresholdExp();
        preloaderExperiment.PlayerAbMedialoaderTLSVersionExp();
        preloaderExperiment.PlayerAbPreloadSizeOffsetThresholdExp();
        preloaderExperiment.PlayerAbSpeedSinkExp();
        preloaderExperiment.PlayerAbTestSpeedVersionExp();
        preloaderExperiment.PlayerDataEncryptExperiment();
        preloaderExperiment.PlayerMdlLogEnableExperiment();
        preloaderExperiment.PlayerPreloadLazyGetUrlsExperiment();
        preloaderExperiment.RingBufferSizeMdlExperiment();
        preloaderExperiment.VideoCacheLoaderTypeExperiment();
        preloaderExperiment.VideoCacheP2pLevelExperiment();
        preloaderExperiment.VideoNetworkSpeedAlgorithmExperiment();
        preloaderExperiment.VideoSpeedQueueSizeExperiment();
        preloaderExperiment.CheckVideoCacheRequestHeaderExperiment();
        preloaderExperiment.PlayeAbUserHttp2Exp();
        preloaderExperiment.PlayerAbUseLastIf403Exp();
        preloaderExperiment.PlayUse2UrlExperiment();
        preloaderExperiment.PreloadLocalCachePathVideoPlayExperiment();
        preloaderExperiment.UseTTNetExperiment();
        preloaderExperiment.UseVideoCacheHttpDnsExperiment();
        preloaderExperiment.VideoCacheAutoAdjustPreloadMaxExperiment();
        preloaderExperiment.VideoCacheReadBuffersizeExperiment();
        preloaderExperiment.VideoCacheTTnetPreloadTimeoutExperiment();
        preloaderExperiment.VideoCacheTTnetProxyTimeoutExperiment();
        preloaderExperiment.VideoCacheWriteAsynchronousExperiment();
        preloaderExperiment.VideoDownloadSpeedCostTimeExperiment();
        preloaderExperiment.EnginePreloaderNetSchedulerEnableExperiment();
        preloaderExperiment.EnginePreloaderNetSchedulerBlockErrorCountExperiment();
        preloaderExperiment.EnginePreloaderNetSchedulerBlockDurationExperiment();
        preloaderExperiment.EnginePreloaderNetSchedulerBlockAllNetErrorExperiment();
        preloaderExperiment.EnableDownloaderLogExpErrorExperiment();
        preloaderExperiment.EnginePreloaderBlockHostErrIPCountExperiment();
        preloaderExperiment.EngineDataloaderDownloadMonitorTimeInternalExperiment();
        preloaderExperiment.EngineDataloaderDownloadMonitorMinLoadSizeExperiment();
        preloaderExperiment.EngineEnableMaxFileMemCacheSizeExp();
        preloaderExperiment.EngineEnableMaxFileMemCacheNumExp();
        preloaderExperiment.engineStaticOptionList();
        if (PlayerSettingCenter.getPreloadDynamicInstanceAB().booleanValue()) {
            PlayerAbDynamicOptionKeysExp.LIZ.getClass();
            PlayerAbDynamicOptionKeysExp.LIZ();
        }
        Boolean unused = Boolean.FALSE;
        preloaderExperiment.getPreloaderExpModel();
        preloaderExperiment.enginePreloaderEnableTTnetLoader();
        preloaderExperiment.EnableDetailNotification();
        preloaderExperiment.getPlayerTraceHost();
        IPreloaderExperiment.CC.$default$getPreloadPromptConfig(preloaderExperiment);
        preloaderExperiment.EnableTTnetClientInject();
        preloaderExperiment.getBufferPreloadStrategyConfig();
        preloaderExperiment.getExCacheDirSizeConfig();
    }

    public static void LIZ() {
        ABManager.getInstance().getBooleanValue(true, "enable_sync_preload_exp", 31744, false);
        ABManager.getInstance().getIntValue(true, "cold_boot_player_session_create_experiment", 31744, 0);
        ABManager.getInstance().getIntValue(true, "player_enable_v3_alog", 31744, 0);
        ABManager.getInstance().getIntValue(true, "lottie_opt_group_ab", 31744, 1039);
        ABManager.getInstance().getBooleanValue(true, "cold_boot_ensure_task_opt", 31744, false);
        ABManager.getInstance().getBooleanValue(true, "main_page_logger", 31744, false);
        ABManager.getInstance().getBooleanValue(true, "feedback_opt_switch", 31744, true);
        ABManager.getInstance().getBooleanValue(true, "is_player_platform_open_settings", 31744, false);
        ABManager.getInstance().getIntValue(true, "player_background_release_codec_res", 31744, 0);
        ABManager.getInstance().getBooleanValue(true, "enable_report_interval_adjust", 31744, false);
        C385001Uv c385001Uv = new C385001Uv("ab_repo_cold_boot", true);
        Lazy lazy = C334301Bi.LIZ;
        c385001Uv.LIZ("refactor_applog_enable", "com/ss/android/ugc/aweme/experiment/RefactorAppLogEnableExperiment", "default", false);
        ABManager.getInstance().getBooleanValue(true, "enable_app_log_get_uid_from_event", 31744, false);
        ABManager.getInstance().getBooleanValue(true, "main_page_touch_opt_ab", 31744, false);
        ABManager.getInstance().getBooleanValue(true, "player_background_resume_position_experiment", 31744, false);
        if (!ABGsonParcelOptAB.LIZ()) {
            ABManager.getInstance().getValueSafely(true, "comment_preload_opt_ab_v2", 31744, CommentPreloadConfig.class, CommentPreloadOptAB.LIZIZ);
        }
        ABManager.getInstance().getIntValue(true, "slide_boost", 31744, 0);
        ABManager.getInstance().getValueSafely(true, "view_inflate_opt", 31744, C01BW.class, ViewInflateOptAB.LIZ);
        if (!ABGsonParcelOptAB.LIZ()) {
            ABManager.getInstance().getValueSafely(true, "preload_class_config", 31744, PreloadClassConfig[].class, C2248331CsW.LIZ);
        }
        ABManager.getInstance().getIntValue(true, "recommend_feed_live_class_settings_preload", 31744, 0);
        ABManager.getInstance().getBooleanValue(true, "opt_slow_get_process_name", 31744, false);
        ABManager.getInstance().getBooleanValue(true, "ipc_opt_result", 31744, false);
        ABManager.getInstance().getValueSafely(true, "ipc_opt", 31744, IPCOptConfig.class, IPCOptAB.f45default);
        if (!ABGsonParcelOptAB.LIZ()) {
            ABManager.getInstance().getValueSafely(true, "ipc_net_opt", 31744, NetInfoOptConfig.class, NetInfoOptAB.f47default);
        }
        ABManager.getInstance().getBooleanValue(true, "is_async_setting", 31744, true);
        if (!ABGsonParcelOptAB.LIZ()) {
            ABManager.getInstance().getValueSafely(true, "video_detail_launch_opt_v5_ab", 31744, LaunchConfig.class, VideoDetailLaunchOptAB.LIZIZ);
            ABManager.getInstance().getValueSafely(true, "view_pager_on_change2_opt", 31744, ViewPagerOnPageChange2Config.class, C2244811Cmq.LIZIZ);
        }
        ABManager.getInstance().getBooleanValue(true, "cold_boot_audio_forward_fix_experiment", 31744, false);
        ABManager.getInstance().getBooleanValue(true, "cold_boot_audio_forward_fix_v2_experiment", 31744, false);
        ABManager.getInstance().getIntValue(true, "player_enable_force_use_h264_check_policy", 31744, 0);
        ABManager.getInstance().getIntValue(true, "player_enable_bytevc1_fail_count_check_policy", 31744, 0);
        ABManager.getInstance().getIntValue(true, "player_enable_force_use_h264_global", 31744, 0);
        ABManager.getInstance().getIntValue(true, "player_mdl_file_io_net_speed_threshold_exp", 31744, 0);
        ABManager.getInstance().getBooleanValue(true, "first_feed_jank_opt_enable", 31744, false);
        ABManager.getInstance().getBooleanValue(true, "enable_push_initialize_optimize", 31744, false);
        ABManager.getInstance().getIntValue(true, "jato_scheduler_flags", 31744, 1);
        ABManager.getInstance().getIntValue(true, "lego_component_commit_opt", 31744, 0);
        ABManager.getInstance().getIntValue(true, "abmock_v1_uninstall", 31744, 0);
        ABManager.getInstance().getIntValue(true, "boot_finish_task_replace_v1", 31744, 0);
        ABManager.getInstance().getBooleanValue(true, "no_network_opt", 31744, false);
        ABManager.getInstance().getIntValue(true, "limit_system_font_scale", 31744, 1);
        ABManager.getInstance().getIntValue(true, "cold_boot_opt_yxp_v1", 31744, 0);
        ABManager.getInstance().getIntValue(true, "sp_preload_opt", 31744, 0);
        ABManager.getInstance().getIntValue(true, "gson_reflect_opt", 31744, 0);
        ABManager.getInstance().getIntValue(true, "cold_boot_opt_yxp_v2", 31744, 0);
        ABManager.getInstance().getIntValue(true, "account_init_opt_v1", 31744, 0);
        if (!ABGsonParcelOptAB.LIZ()) {
            ABManager.getInstance().getValueSafely(true, "biz_degrade_exp", 31744, BizDegradeConfig.class, C1294060jfd.LIZIZ);
        }
        ABManager.getInstance().getIntValue(true, "hw_weak_net_predict_v2", 31744, 0);
        ABManager.getInstance().getIntValue(true, "player_prerender_download_done_check_enable", 31744, 0);
        ABManager.getInstance().getValueSafely(true, "smart_preload_strategy", 31744, PreloadStrategyConfig[].class, null);
        ABManager.getInstance().getValueSafely(true, "preload_prompt_config", 31744, C01F1.class, PreloadPromptExp.LIZ);
        if (!ABGsonParcelOptAB.LIZ()) {
            ABManager.getInstance().getValueSafely(true, "playtime_ml", 31744, SmartPreloadExperiment.SmartPreloadModel.class, null);
        }
        ABManager.getInstance().getIntValue(true, "video_bulk_preload_async_experiment_1640", 31744, 0);
        ABManager.getInstance().getBooleanValue(true, "stop_main_anim_when_invisible", 31744, false);
        ABManager.getInstance().getIntValue(true, "player_play_start_time_storge_opt", 31744, 1);
        ABManager.getInstance().getValueSafely(true, "preload_class", 31744, C334901Bo.class, PreloadClassAB.LIZIZ);
        ABManager.getInstance().getIntValue(true, "player_prerender_first_frame_check_enable", 31744, 1);
        ABManager.getInstance().getIntValue(true, "player_prerender_need_check_cache", 31744, 1);
        ABManager.getInstance().getIntValue(true, "player_prerender_check_cache_size", 31744, 204800);
        ABManager.getInstance().getIntValue(true, "player_prerender_buffered_percent", 31744, 90);
        ABManager.getInstance().getIntValue(true, "player_surfacetexture_keep", 31744, 0);
        ABManager.getInstance().getBooleanValue(true, "jank_opt_cal_nav_bar_height", 31744, false);
        ABManager.getInstance().getValueSafely(true, "slide_degree_opt", 31744, C087A[].class, SlideDegreeOpt.LIZIZ);
        ABManager.getInstance().getIntValue(true, "player_scroll_prerender_enable", 31744, 1);
        ABManager.getInstance().getIntValue(true, "player_prerender_need_scroll_check_cache", 31744, 0);
        ABManager.getInstance().getIntValue(true, "video_buffering_threshold", 31744, 80);
        ABManager.getInstance().getIntValue(true, "video_buffering_show_threshold", 31744, 320);
        ABManager.getInstance().getBooleanValue(true, "player_prerender_scroll_unlimit_range", 31744, false);
        ABManager.getInstance().getIntValue(true, "player_prerender_prev_enable", 31744, 1);
        ABManager.getInstance().getBooleanValue(true, "feed_launch_opt_other", 31744, false);
        ABManager.getInstance().getIntValue(true, "profile_video_preload_concurrent_experiment_2103", 31744, 1);
        ABManager.getInstance().getBooleanValue(true, "feed_load_more_preload_experiment_1630", 31744, true);
        ABManager.getInstance().getIntValue(true, "profile_video_preload_experiment_2103", 31744, 0);
        ABManager.getInstance().getBooleanValue(true, "enable_reuse_external_image_include_static_image", 31744, true);
        ABManager.getInstance().getBooleanValue(true, "profile_video_preload_mutex_experiment_1640", 31744, false);
        ABManager.getInstance().getBooleanValue(true, "jank_show_load_empty", 31744, false);
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy2 = ClickPreloadExp.LIZ;
        aBManager.getValueSafely(true, "click_preload_config", 31744, C01KS.class, null);
    }
}
