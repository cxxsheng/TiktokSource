package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.exp.UGLaunchGuessExperiment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.account.experiment.AccountSDKInterceptSafetyErrorCodeListExperiment;
import com.ss.android.ugc.aweme.experiment.AppLogEventForwardConfig;
import com.ss.android.ugc.aweme.experiment.LaunchABCallOpt;
import com.ss.android.ugc.aweme.experiment.LaunchCostOptAB;
import com.ss.android.ugc.aweme.im.service.experiment.ABColdLaunchOptForDuoShanExp;
import com.ss.android.ugc.aweme.im.service.experiment.ColdLaunchOptForDuoShanConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.large_font_mode_impl.settings.LargeFontCommentHotSwitchAdaptSettings;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01CF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01CF {
    public static final ArrayList<C01K1> LIZ = new ArrayList<>();

    public static void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/compliance_protection_common_api/common/settings/EnableEventNewComplianceProtectionLog", SettingsManager.getInstance().getBooleanValue("enable_event_new_compliance_protection_log", true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/MainSaveInstanceOptAB", ABManager.getInstance().getBooleanValue(true, "save_state_main_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/BgTaskMemoryOptExperiment", ABManager.getInstance().getBooleanValue(true, "bg_task_memory_opt", 31744, false));
        Keva.getRepo("applog_monitor_repo").storeBoolean("com/ss/android/ugc/aweme/experiment/ApplogMonitorConfigLoadOptAB", ABManager.getInstance().getBooleanValue(true, "applog_monitor_config_load_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeFloat("com/ss/android/ugc/aweme/image/experiment/PrefetchBitmapMaxCacheSizeExp", ABManager.getInstance().getFloatValue(true, "img_prefetch_max_cache_size", 31744, 0.0f));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/PullSamplingSettingsDelayType", ABManager.getInstance().getIntValue(true, "app_log_pull_sampling_settings_delay_type", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/TurboInitWithJatoOptAB", ABManager.getInstance().getBooleanValue(true, "turbo_init_with_jato_opt_ab", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/commerce/sdk/mall/ab/MallGeckoLockOptConfig", ABManager.getInstance().getIntValue(true, "mall_gecko_lock_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/image/experiment/ABFrescoExecutorPriorityOpt", ABManager.getInstance().getIntValue(true, "fresco_executor_priority_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/cache/experiment/FeedCacheAddMob", ABManager.getInstance().getIntValue(true, "feed_cache_add_mob", 31744, 1));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/services/NitaRelayTimeoutAB", ABManager.getInstance().getIntValue(true, "nita_relay_timeout", 31744, CameraPositionSearchWaitTime.DEFAULT));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/RecommendFeedTimeoutExp", ABManager.getInstance().getIntValue(true, "recommend_feed_time_out_exp", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/EcomSdkLazyInitOpt", ABManager.getInstance().getIntValue(true, "ecom_sdk_lazy_init_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeString("com/ss/android/ugc/aweme/experiment/AppLogEventCacheOptConfigExperiment", ABManager.getInstance().getStringValue(true, "applog_cache_config_opt", 31744, ""));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/homepage/tab/ab/BottomTabDrawablePreloadOptAB", ABManager.getInstance().getBooleanValue(true, "bottom_tab_drawable_preload_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/LowDeviceBootOptApplicationConfigV1", ABManager.getInstance().getIntValue(true, "low_device_boot_opt_app_config_v1", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/Dex2OatFailFileCheckEnableAB", ABManager.getInstance().getBooleanValue(true, "dex2oat_fail_file_check_enable_ab", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ColdBootLightLocateFixOptAB", ABManager.getInstance().getBooleanValue(true, "enable_cold_boot_get_light_location_fix", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/MemLowConfig$MemoryTTWebviewSensitive", ABManager.getInstance().getIntValue(false, "mem_sensitive_ttwebview_opt_v2", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ApplogAdjustTerminate", ABManager.getInstance().getBooleanValue(true, "applog_adjust_terminate", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogOffLineNewUserHeader", ABManager.getInstance().getBooleanValue(true, "applog_offline_new_user_header", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/HubbleAppAddSocialTaskSwitch", ABManager.getInstance().getBooleanValue(true, "hubble_app_add_social_task_switch", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogSettingsThreadPriority", ABManager.getInstance().getIntValue(true, "app_log_settings_thread_priority", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/FixAppLogCustomHeaderEmpty", ABManager.getInstance().getBooleanValue(true, "fix_applog_custom_header_empty", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/FpsForcePowerModeExp", ABManager.getInstance().getIntValue(true, "fps_control_force_power_mode", 31744, -1));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/routemonitor/SdkImplInitAsyncOpt", ABManager.getInstance().getBooleanValue(true, "sdk_impl_init_async_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABSrBitmapCacheOpt", ABManager.getInstance().getBooleanValue(true, "sr_bitmap_cache_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/FpsListenerOptAB", ABManager.getInstance().getBooleanValue(true, "apm_fps_Listener", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/legoImp/task/block/BlockReliefExecutorAB", ABManager.getInstance().getBooleanValue(true, "block_relief_executor_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/QLiveDataMemLeakFix", ABManager.getInstance().getIntValue(true, "qlivedata_mem_leak_fix", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/FixAppLogSessionLost", ABManager.getInstance().getBooleanValue(true, "fix_applog_session_lost", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/BcmSdkLazyInitOpt", ABManager.getInstance().getIntValue(true, "bcm_sdk_lazy_init_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/LaunchConfigTaskOptExperiment3270", ABManager.getInstance().getIntValue(true, "launch_config_task_opt_3270", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/LaunchConfigTaskOptExperiment3030", ABManager.getInstance().getIntValue(true, "launch_config_task_opt_3030", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogSizePackEventCount", ABManager.getInstance().getIntValue(true, "applog_size_pack_event_count", 31744, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/JatoWebViewOptAB", ABManager.getInstance().getIntValue(true, "jato_webview_pri_opt", 31744, -4));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/setting/ab/DiskDeepCleanUINewMBFormatOpt", ABManager.getInstance().getBooleanValue(true, "disk_deep_clean_ui_new_mb_format_opt", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ApplogLaunchCacheExperiment", ABManager.getInstance().getIntValue(true, "applog_launch_cache_opt", 31744, -1));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/DLOpenHookExp", ABManager.getInstance().getBooleanValue(true, "dlopen_hook_exp", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/plato/ab/FeedComponentSortCompatOpt", ABManager.getInstance().getIntValue(true, "feed_component_compat_sort", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/JatoUnblockOptAB", ABManager.getInstance().getIntValue(true, "jato_unblock_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/compliance/protection/teenmode/TeenageEERefactorExp", ABManager.getInstance().getBooleanValue(true, "teenage_exit_enter_refactor_exp", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABFrescoExceedLimitMonitor", ABManager.getInstance().getBooleanValue(true, "fresco_exceed_limit_monitor", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/qmi/QmiDebugModeAB", ABManager.getInstance().getIntValue(true, "qmi_debug_mode_config", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/compliance/business/setting/utils/TimonInitOpt", SettingsManager.getInstance().getIntValue("timon_init_opt", 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/CheckExitAppFeedReplaceOpt", ABManager.getInstance().getIntValue(true, "check_exit_app_feed_replace", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedReqClientExtraException", ABManager.getInstance().getIntValue(true, "feed_client_extra_throw_exception", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/LaunchConfigTaskOptExperiment3140", ABManager.getInstance().getIntValue(true, "launch_config_task_opt_3140", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/settings/QuickFixModuleViewAddErrorSettings", SettingsManager.getInstance().getBooleanValue("fix_quick_module_view_add_error", false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/CrashSdkAsyncOpt", ABManager.getInstance().getBooleanValue(true, "crash_sdk_async_opt", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/JatoGcBlockerHeapSizeExp", ABManager.getInstance().getIntValue(true, "jato_gc_blocker_heap_limit", 31744, -1));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/DeviceManagerFinger", ABManager.getInstance().getBooleanValue(true, "device_manager_finger", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AlogNativeCacheOptExperiment", ABManager.getInstance().getIntValue(true, "alog_native_cache_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/plugin/experiment/PluginTriggerMonitorExp", ABManager.getInstance().getBooleanValue(true, "plugin_trigger_monitor", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AnrReducedPressureForNativeALogOpt", ABManager.getInstance().getBooleanValue(true, "AnrReducedPressureForNativeALogOpt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/qmi/QmiIdleOptV2", ABManager.getInstance().getIntValue(true, "qmi_idle_opt_v2", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/qmi/QmiIdleOptV1", ABManager.getInstance().getBooleanValue(true, "qmi_idle_opt_v1", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnconsumedFeedCachePreloadBestFeedConfig", ABManager.getInstance().getIntValue(true, "unconsumed_feed_cache_preload_best_feed_config", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/bytedance/ies/ugc/aweme/commercialize/splash/ab/EnableInterceptPlayOnNormalColdStartOpt", ABManager.getInstance().getBooleanValue(true, "enable_intercept_play_on_normal_cold_start", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/qmi/QmiBootMessageOptV1", ABManager.getInstance().getIntValue(true, "qmi_message_boot_v1", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/JatoGpuResCleanAB", ABManager.getInstance().getBooleanValue(true, "jato_gpu_res_clean", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/awemepushapi/settings/SingleSceneSupportOutNotifyExperiment", ABManager.getInstance().getBooleanValue(true, "single_scene_support_out_notify", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/plato/business/experience/ab/SequenceThreadImproveExp", ABManager.getInstance().getIntValue(true, "sequence_thread_improve_exp", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeLong("com/ss/android/ugc/aweme/experiment/VideoSnapshotTimeoutExp", ABManager.getInstance().getLongValue(true, "feed_video_snapshot_timeout", 31744, 5000L));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/PushInitTaskOptAB", ABManager.getInstance().getBooleanValue(true, "push_init_task_opt_ab", 31744, false));
        Keva.getRepo("zip_crc_opt_enable").storeBoolean("com/ss/android/ugc/aweme/experiment/ZipCrcOptAB$ZipCrcOptExperiment", ABManager.getInstance().getBooleanValue(true, "zip_crc_opt_enable", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/cache/experiment/FeedCacheEvaluatorUseServer", ABManager.getInstance().getIntValue(true, "feed_cache_evaluator_use_server", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/utils/bug/EventbusLoggerSetting", SettingsManager.getInstance().getBooleanValue("eventbus_logger", false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogReportInterceptor", ABManager.getInstance().getIntValue(true, "app_log_report_interceptor", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/image/experiment/ABFrescoExecutorOpt", ABManager.getInstance().getIntValue(true, "fresco_executor_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogWcdbOptExperiment", ABManager.getInstance().getBooleanValue(true, "applog_wcdb_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeString("com/ss/android/ugc/aweme/experiment/FeedCacheDuplicatesRequestShuntExp", ABManager.getInstance().getStringValue(true, "cache_duplicates_request_shunt", 31744, ""));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABFrescoCountingMemoryCacheOpt", ABManager.getInstance().getBooleanValue(true, "fresco_counting_memory_cache_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/ad/download/settings/InitDownloadMonitorTeaListener", ABManager.getInstance().getBooleanValue(true, "init_download_monitor_tea_listener", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/localize/logic/LocalizePreloadSoModeExperiments", ABManager.getInstance().getIntValue(true, "localize_preload_wcdb2_mode", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/search/experiment/SearchLongBarInteractStickerMarginExp", ABManager.getInstance().getIntValue(true, "search_long_bar_interact_sticker_safe_distance", 31744, 8));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/feed/experiment/FeedCacheUserChangeDiscardExp", ABManager.getInstance().getBooleanValue(true, "feed_cache_user_change_discard", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/LaunchConfigTaskOptExperiment", ABManager.getInstance().getIntValue(true, "launch_config_task_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/BlockReliefTaskOptAB", ABManager.getInstance().getBooleanValue(true, "block_relief_task_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ApmJsonSampleOptAB", ABManager.getInstance().getBooleanValue(true, "apm_json_sample_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/PlayerEnginePoolExemptExp", ABManager.getInstance().getIntValue(true, "play_engine_pool_exempt_exp", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/JingxuanAnrFixAB", ABManager.getInstance().getBooleanValue(true, "jingxuan_anr_fix", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/CrashCatchLifecycleCallbackOptExp", ABManager.getInstance().getIntValue(true, "crash_catch_life_cycle_opt", 31744, 0));
        C385001Uv.LJ("ab_repo_cold_boot").LJIIIIZZ(ABManager.getInstance().getValueSafely(true, "cold_launch_opt_for_duoshan", 31744, ColdLaunchOptForDuoShanConfig.class, ABColdLaunchOptForDuoShanExp.LIZ), "com/ss/android/ugc/aweme/im/service/experiment/ABColdLaunchOptForDuoShanExp", "cold_launch_opt_for_duoshan");
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogMiscLogLimit", ABManager.getInstance().getIntValue(true, "app_log_misc_log_pack_limit", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/LowDeviceBootOptMainActivityConfigV1", ABManager.getInstance().getIntValue(true, "low_device_boot_opt_main_config_v1", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/services/NitaViewTagInterceptorAB", ABManager.getInstance().getBooleanValue(true, "nita_view_tag_interceptor", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeLong("com/ss/android/ugc/aweme/experiment/AppLogSqliteMmapAB", ABManager.getInstance().getLongValue(true, "app_log_sqlite_mmap_ab", 31744, 0L));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/feed/experiments/LiveInitArcPreInitOpt", ABManager.getInstance().getBooleanValue(true, "live_init_arc_pre_init_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogEnableOffsetInstallInfo", ABManager.getInstance().getBooleanValue(true, "applog_enable_offset_install_info", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogProcessInterval", ABManager.getInstance().getIntValue(true, "applog_batch_interval", 31744, CameraPositionSearchWaitTime.DEFAULT));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ConsecutiveFailDisableExp", ABManager.getInstance().getIntValue(true, "consecutive_fail_disable_exp", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/setting/ab/DiskExternalAppLogSettings", ABManager.getInstance().getBooleanValue(true, "enable_disk_external_applog", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/legoImp/task/block/BlockCheckFilterAB", ABManager.getInstance().getBooleanValue(true, "block_check_filter_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/qmi/QmiRuntimeHookV1", ABManager.getInstance().getIntValue(true, "qmi_runtime_hook_v1", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/NpthSetTagOptAB$NpthSetTagOptExperiment", ABManager.getInstance().getBooleanValue(true, "npth_set_tag_opt_enable", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/JatoGCBlockerDDPFAB", ABManager.getInstance().getBooleanValue(true, "jato_gcblocker_ddpf_support", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/PullSettingsDelayType", ABManager.getInstance().getIntValue(true, "app_log_pull_settings_delay_type", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/UIManagerBindStateCheckExp", ABManager.getInstance().getIntValue(true, "uimanager_bind_state_check_exp", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/awemepushlib/interaction/PushInitOptExperimentV2", ABManager.getInstance().getBooleanValue(true, "push_init_opt_experiment_v2", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/BitmapSplitPrefetchCacheExp", ABManager.getInstance().getBooleanValue(true, "img_split_prefetch_cache", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/ab/InterceptorLancetProcessOpt", ABManager.getInstance().getBooleanValue(true, "interceptor_lancet_process", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/DisableProfileSaveExp", ABManager.getInstance().getIntValue(true, "disable_profile_save_exp", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ALogPGOOptAB", ABManager.getInstance().getBooleanValue(true, "alog_pgo_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/c2recommend/experiment/C2RecommendPreRenderAb", ABManager.getInstance().getIntValue(true, "double_column_recommend_simple", 31744, 1));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/NetCookieSetSyncOptExp", ABManager.getInstance().getIntValue(true, "net_cookie_set_sync_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/BrowserAsyncInitExp", ABManager.getInstance().getIntValue(true, "browser_async_init_exp", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/xbridge/experiment/PermissionLoadOptExperiment", ABManager.getInstance().getBooleanValue(true, "permission_load_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/legoImp/task/TimonSceneContextEnableActivityInvokePath", SettingsManager.getInstance().getIntValue("timon_scene_context_enable_activity_invokepath", 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogRequestIntervalMinuteOpt", ABManager.getInstance().getIntValue(true, "applog_request_interval_minute", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/SuperThreadPoolCycleTime", ABManager.getInstance().getIntValue(true, "super_thread_pool_cycle_time", 31744, 60));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/BtmSdkLazyInitOpt", ABManager.getInstance().getIntValue(true, "btm_sdk_lazy_init_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/LaunchConfigTaskOptExperiment3210", ABManager.getInstance().getIntValue(true, "launch_config_task_opt_3210", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ViewObserverOptFlagsAB", ABManager.getInstance().getIntValue(true, "jato_view_obs_opt_flags", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ToolPreLoadBeauty", ABManager.getInstance().getIntValue(true, "tool_pre_load_beauty", 31744, 1));
        Keva.getRepo("inflate_fast_crash_optimize_enable").storeBoolean("com/ss/android/ugc/aweme/experiment/ZipInflateFastCrashOptAB$ZipInflateFastCrashOptExperiment", ABManager.getInstance().getBooleanValue(true, "inflate_fast_crash_optimize_enable", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogClassificationAB", ABManager.getInstance().getBooleanValue(true, "applog_classification_ab", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/NetworkInitOpt", ABManager.getInstance().getIntValue(true, "network_init_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/TTNetInitInAttachExperiment", ABManager.getInstance().getIntValue(true, "app_init_provider_to_attach", 31744, 1));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ProfileInstallerOptAB", ABManager.getInstance().getIntValue(true, "jato_profile_installer_enabled", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABFrescoHeifAnimDecOpt", ABManager.getInstance().getBooleanValue(true, "fresco_heif_anim_dec_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogBatchInsertOpt", ABManager.getInstance().getBooleanValue(true, "applog_batch_insert_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeString("com/ss/android/ugc/aweme/experiment/ConsecutiveFailShuntExp", ABManager.getInstance().getStringValue(true, "consecutive_fail_shunt_exp", 31744, ""));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnconsumedFeedCacheDeleteFailureConfig", ABManager.getInstance().getIntValue(true, "unconsumed_feed_cache_delete_failure_config", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ConsecutiveFailCondition", ABManager.getInstance().getIntValue(true, "consecutive_fail_shunt_condition", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/BdtrackerReportDropStrategy", ABManager.getInstance().getBooleanValue(true, "bdtracker_report_drop_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogSizePackCalculateOpt", ABManager.getInstance().getBooleanValue(true, "applog_size_pack_calculate_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedApiGetNoClientExtra$FeedApiGetNoClientExtraHs", ABManager.getInstance().getIntValue(true, "feed_use_get_no_client_extra_hs", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogNewMonitorEnable", ABManager.getInstance().getBooleanValue(true, "applog_new_monitor", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppMonitorOptV1AB", ABManager.getInstance().getBooleanValue(true, "app_monitor_opt_v1", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ColdBootABRepoOptExp", ABManager.getInstance().getBooleanValue(true, "cold_boot_ab_repo_load_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/InitTTWebviewOpt", ABManager.getInstance().getBooleanValue(true, "ttwebview_init_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/JatoRemoveLimitExp", ABManager.getInstance().getBooleanValue(true, "jato_gc_blocker_enable_all", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/setting/ab/DraftPluginLoadOpt", ABManager.getInstance().getBooleanValue(true, "draft_plugin_load_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/FeedCacheUseOriginUrlAB", ABManager.getInstance().getBooleanValue(true, "feed_cache_use_origin_url", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeString("com/ss/android/ugc/aweme/commerce/sdk/mall/ab/ECFirstScreenImageFilterAB", ABManager.getInstance().getStringValue(true, "ec_first_screen_image_filter", 31744, ""));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogExceptionCommonNotify", ABManager.getInstance().getBooleanValue(true, "applog_exception_common_notify", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ApmLGOptAB", ABManager.getInstance().getBooleanValue(true, "apm_lg_module_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogClassificationNativeAb", ABManager.getInstance().getBooleanValue(true, "applog_classification_native_ab", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnconsumedFeedCacheDeleteUsedAidConfig", ABManager.getInstance().getIntValue(true, "unconsumed_feed_cache_delete_used_aid_config", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogClassificationInitDelayAb", ABManager.getInstance().getBooleanValue(true, "applog_classification_init_delay", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/MallDeeplinkFinderABV2", ABManager.getInstance().getBooleanValue(true, "ec_enable_deeplink_prefetch_v2", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/RefactorAppLogEnableExperiment", ABManager.getInstance().getBooleanValue(false, "refactor_applog_enable", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABLocalVideoThumbnailOpt", ABManager.getInstance().getBooleanValue(true, "local_video_thumbnail_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogMemoryOptAB", ABManager.getInstance().getIntValue(true, "applog_memory_opt_v1", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/FpsControlByPowerModeExp", ABManager.getInstance().getIntValue(true, "fps_control_by_power", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/image/experiment/ABDefaultBitmapConfig", ABManager.getInstance().getIntValue(true, "default_bitmap_config", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/commerce/sdk/ab/ECHybridSettingsOptAB", ABManager.getInstance().getIntValue(true, "ec_opt_settings_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABDeferredReleaserOpt", ABManager.getInstance().getBooleanValue(true, "fresco_deferred_releaser_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/ab/ResponseExtraOptV1", ABManager.getInstance().getBooleanValue(true, "response_extra_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/HFreqLooperOpt5AB", ABManager.getInstance().getBooleanValue(true, "looper_monitor_opt_v5", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogExceptionNotifyAB", ABManager.getInstance().getBooleanValue(true, "applog_exception_notify_enable", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppMonitorOptV2AB", ABManager.getInstance().getBooleanValue(true, "app_monitor_opt_v2", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ResIdentifierCallAB", ABManager.getInstance().getBooleanValue(true, "res_identifier_call_v1", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogCallerExperiment", ABManager.getInstance().getBooleanValue(true, "applog_fun_caller", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/FpsControlByConcentrationExp", ABManager.getInstance().getIntValue(true, "fps_control_by_concentration", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/BluetoothFixHookAB", ABManager.getInstance().getBooleanValue(true, "bluetooth_fix_hook", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/routemonitor/RouteLazyConfigExp", ABManager.getInstance().getBooleanValue(true, "route_lazy_config_exp", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABFrescoHeifDecOpt", ABManager.getInstance().getBooleanValue(true, "fresco_heif_dec_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/FeedCacheMaxProcessCount", ABManager.getInstance().getIntValue(true, "feed_cache_max_process_count", 31744, 3));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/settings/DebugInstrumentationFixSettings", SettingsManager.getInstance().getBooleanValue("debug_instrumentation_fix", true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/legoImp/task/allProcessTask/InitDownloadMonitorConfigV2", ABManager.getInstance().getBooleanValue(true, "init_download_monitor_config_v2", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogDebugLogAB", ABManager.getInstance().getBooleanValue(true, "applog_debug_log_ab", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/pad_api/experiment/PadMobOptimizeExperiment", ABManager.getInstance().getBooleanValue(true, "pad_mob_optimize", 31744, false));
        C385001Uv.LJ("ab_repo_cold_boot").LJIIIIZZ(ABManager.getInstance().getValueSafely(true, "bandwidth_cold_start_v2", 31744, C344001Fb.class, C337001Cj.LIZ), "com/ss/android/ugc/aweme/net/experiment/BandWidthColdStartOptV2", "bandwidth_cold_start_v2");
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/ClientExtraMoveToPostBodyExperiment", ABManager.getInstance().getIntValue(true, "client_extra_move_to_post_body", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/pad_api/experiment/PadFixAutoPlayModeExperiment", ABManager.getInstance().getBooleanValue(true, "pad_fix_auto_play_mode", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/image/experiment/PrefetchBitmapMaxCacheEntriesExp", ABManager.getInstance().getIntValue(true, "img_prefetch_max_cache_entries", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/app/launch/SampleMetricLoggerAB", ABManager.getInstance().getIntValue(true, "sample_launch_metric_logger", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/PictureIVVicAB", ABManager.getInstance().getBooleanValue(true, "pic_vvic_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/base/utils/CommonLogSampleOpt", ABManager.getInstance().getIntValue(true, "common_log_sample_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeString("com/ss/android/ugc/aweme/experiment/JatoJNIGuardAB", ABManager.getInstance().getStringValue(true, "jato_jni_guard_ab", 31744, ""));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/JatoGlobalDisableNonVerifyReset", ABManager.getInstance().getBooleanValue(true, "jato_global_disable_nonverify_reset", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/FeedLoadCacheEmitAB", ABManager.getInstance().getBooleanValue(true, "feed_load_cache_emit", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/MainPreloadAdvanceOpt", ABManager.getInstance().getIntValue(true, "main_preload_advance_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogThreadOptAB", ABManager.getInstance().getIntValue(true, "applog_thread_opt_v1", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogLancetFilterExperiment", ABManager.getInstance().getIntValue(true, "applog_lancet_filter_opt_v1", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogEnableGetGdidOld", ABManager.getInstance().getBooleanValue(true, "applog_enable_get_gdid_old", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/FpsControlMainSwitch", ABManager.getInstance().getIntValue(true, "fps_control_switch", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/InitDeviceKiteAB", ABManager.getInstance().getBooleanValue(true, "init_device_kit_ab", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/SrBitmapTaskOptExp", ABManager.getInstance().getBooleanValue(true, "sr_bitmap_task_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/bugfix/ABLightenDownloadAnrFix", ABManager.getInstance().getBooleanValue(true, "lighten_download_anr_fix", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/commerce/sdk/mall/ab/FixLynxEnsureInitializeAB", ABManager.getInstance().getIntValue(true, "fix_lynx_ensure_initialize", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/LancetABUpdateOpt", ABManager.getInstance().getIntValue(true, "lancet_ab_utils_update_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedApiUsePostExp$FeedApiUsePostExpHs", ABManager.getInstance().getIntValue(true, "feed_use_post_hs", 31744, 1));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogTimezoneExperimentConfig", ABManager.getInstance().getBooleanValue(true, "enable_applog_timezone_opt", 31744, true));
        Keva.getRepo("launch_so_load_monitor_repo").storeLong("com/ss/android/ugc/aweme/experiment/LaunchSoLoadWindowConfig", ABManager.getInstance().getLongValue(true, "launch_so_load_window_config", 31744, 5150L));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogOffLinePolarisActivityHeader", ABManager.getInstance().getBooleanValue(true, "applog_offline_polaris_activity", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/commerce/sdk/mall/ab/MallFirstScreenRenderOptAB", ABManager.getInstance().getIntValue(true, "ec_mall_first_screen_render_opt", 31744, 0));
        C385001Uv.LJ("ab_repo_cold_boot").LJIIIIZZ(ABManager.getInstance().getValueSafely(true, "live_init_architecture_delayunit_thread", 31744, C21254517zo.class, C01CK.LIZ), "com/ss/android/ugc/aweme/feed/experiments/LiveInitArchitectureDelayUnitThread", "live_init_architecture_delayunit_thread");
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/account/experiment/AccountSDKInterceptSafetyErrorCodeExperiment", ABManager.getInstance().getIntValue(true, "account_sdk_intercept_safety_error_code_ability", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeLong("com/ss/android/ugc/aweme/experiment/BdtrackerStartDelay", ABManager.getInstance().getLongValue(true, "bdtracker_start_delay", 31744, 0L));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/legoImp/task/allProcessTask/InitDownloadComponentTaskEarly", ABManager.getInstance().getBooleanValue(true, "init_download_component_task_early", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/BpeaApplogAB", ABManager.getInstance().getBooleanValue(true, "applog_bpea_switch", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/PluginSoLoadMonitorExp", ABManager.getInstance().getBooleanValue(true, "plugin_so_load_monitor", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppBackgroundSwitchAB", ABManager.getInstance().getIntValue(true, "app_background_fast_switch_ab", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ColdBootLightLocateInMainOptAB", ABManager.getInstance().getBooleanValue(true, "enable_cold_boot_get_light_location_in_main", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/BDXBridgePermissionInitOpt", ABManager.getInstance().getIntValue(true, "bdx_bridge_permission_init_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/FrescoMemoryOptAB", ABManager.getInstance().getIntValue(true, "fresco_memory_policy", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogSizePackEnable", ABManager.getInstance().getBooleanValue(true, "applog_size_pack_enable", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/DisableApplogReportStats", ABManager.getInstance().getBooleanValue(true, "disable_applog_report_stats", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/settings/LowMemoryKillSwitchSettings", SettingsManager.getInstance().getBooleanValue("enable_low_memory_kill", false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ALogNewEncryptOptAB", ABManager.getInstance().getBooleanValue(true, "alog_new_encrypt_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogBatchEventFlush", ABManager.getInstance().getBooleanValue(true, "applog_batch_event_flush", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/feed/FeedLiveItemProcessorSwitch", ABManager.getInstance().getBooleanValue(true, "feed_live_item_processor_switch", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/legoImp/task/TimonSceneContextDelayInit2BootFinish", SettingsManager.getInstance().getIntValue("timon_scene_context_delay_init_2_boot_finish", 0));
        Keva.getRepo("main_lego_task_optimize_enable").storeInt("com/ss/android/ugc/aweme/experiment/MainLegoTaskOptSplitReversalExp", ABManager.getInstance().getIntValue(true, "main_lego_task_optimize_split_reversal", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/image/experiment/SrBitmapTaskNumExp", ABManager.getInstance().getIntValue(true, "sr_bitmap_task_opt_nums", 31744, 4));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/cache/experiment/RemoveScoreFilterOpt", ABManager.getInstance().getIntValue(true, "remove_score_filter_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeLong("com/ss/android/ugc/aweme/experiment/PullSamplingSettingsInterval", ABManager.getInstance().getLongValue(true, "app_log_pull_settings_interval", 31744, 86400000L));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ApplogDelayLoadEventSamplingOpt", ABManager.getInstance().getIntValue(true, "applog_delay_load_event_sampling", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ViewLeakFixV6", ABManager.getInstance().getIntValue(true, "view_leak_fix_v6", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnconsumedFeedCacheMultiDeleteWhenSaveConfig", ABManager.getInstance().getIntValue(true, "unconsumed_feed_cache_multi_delete_when_save", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ViewLeakFixV4", ABManager.getInstance().getIntValue(true, "view_leak_fix_v4", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/FrescoDelayWriteDiskCloseTimeExperiment", ABManager.getInstance().getIntValue(true, "fresco_delay_write_disk_close_time", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ViewLeakFixV5", ABManager.getInstance().getIntValue(true, "view_leak_fix_v5", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedCacheSkipVideoPlayCheckExperiment", ABManager.getInstance().getIntValue(true, "feed_cache_skip_video_play_check", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/HeliosFastSkipOpt", ABManager.getInstance().getIntValue(true, "helios_fast_skip_opt", 31744, 2));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedApiGetNoClientExtra$FeedApiGetNoClientExtraAweme", ABManager.getInstance().getIntValue(true, "feed_use_get_no_client_extra", 31744, 1));
        Keva.getRepo("ab_repo_cold_boot").storeLong("com/ss/android/ugc/aweme/experiment/PullSamplingSettingsDelayFixTime", ABManager.getInstance().getLongValue(true, "app_log_pull_settings_delay_fix_time", 31744, 5000L));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/account/experiment/AccountRemoveAccountUseSaaSExperiment", ABManager.getInstance().getIntValue(true, "account_remove_use_saas", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/account/experiment/AccountErrorProcessUseSaasExperiment", ABManager.getInstance().getIntValue(true, "account_error_process_use_saas", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogRepeatOptExperiment", ABManager.getInstance().getIntValue(true, "applog_session_repeat_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedContinuousErrorCheckExp", ABManager.getInstance().getIntValue(true, "continuous_error_check", 31744, 1));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/PythiaPolicyOptAB", ABManager.getInstance().getIntValue(true, "pythia_policy_opt_ab", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/commerce/sdk/ab/ECSlcImageHookerExp", ABManager.getInstance().getBooleanValue(true, "ec_image_slc_loader_hooker_enable", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/cache/experiment/FeedCachePrePickExp", ABManager.getInstance().getIntValue(true, "feed_cache_pre_pick_exp", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ViewLeakFixV2", ABManager.getInstance().getIntValue(true, "view_leak_fix_v2", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ViewLeakFixV3", ABManager.getInstance().getIntValue(true, "view_leak_fix_v3", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogProcessEventCount", ABManager.getInstance().getIntValue(true, "applog_batch_event_count", 31744, 5));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ViewLeakFixV1", ABManager.getInstance().getIntValue(true, "view_leak_fix_v1", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/qmi/QmiVsyncHookV2", ABManager.getInstance().getIntValue(true, "qmi_vsync_hook_opt_v2", 31744, 2));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ThinMemoryLeakFix", ABManager.getInstance().getIntValue(true, "thin_memory_leak_fix", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABFrescoLazyInit", ABManager.getInstance().getBooleanValue(true, "fresco_lazy_init", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/settings/QuickInsightEnabledSettings", SettingsManager.getInstance().getBooleanValue("quick_insight_enabled", false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogClassificationExclusiveAb", ABManager.getInstance().getBooleanValue(true, "applog_classification_group_exclusive", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AnrSnapBoostOptAB", ABManager.getInstance().getIntValue(true, "ANRSnapBoostOptAB", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ColdBootLightLocateOptimizeOptAB", ABManager.getInstance().getIntValue(true, "interceptor_feed_request_insert_light_location", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABFrescoBitmapConfigFix", ABManager.getInstance().getBooleanValue(true, "fresco_bitmap_config_fix", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/commerce/sdk/ab/ECUseSettingsDefaultLocalConfig", ABManager.getInstance().getBooleanValue(true, "ec_use_settings_default_local_config", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedDuplicationOptEnable", ABManager.getInstance().getIntValue(true, "feed_duplication_opt_enable", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/SamplerCallOptAB", ABManager.getInstance().getIntValue(true, "sampler_call_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ColdBootLightLocateOptAB", ABManager.getInstance().getIntValue(true, "enable_cold_boot_get_light_location", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogGdidRetryIntervalOld", ABManager.getInstance().getIntValue(true, "applog_gdid_retry_interval_old", 31744, 10000));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/plugin/experiment/PluginSubProcessOpt", ABManager.getInstance().getBooleanValue(true, "plugin_sub_process_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/ad/download/settings/DownloadLogExp", ABManager.getInstance().getBooleanValue(true, "download_log_enable", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/DLiteSplashInterceptFeedCachePlayOpt", ABManager.getInstance().getBooleanValue(true, "dlite_feed_cache_play_intercept_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABPngDecodeOpt", ABManager.getInstance().getBooleanValue(true, "png_decode_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogTeaEventSamplingOpt", ABManager.getInstance().getBooleanValue(true, "applog_tea_event_sampling", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/WebViewLoadSoAB", ABManager.getInstance().getBooleanValue(true, "tt_web_view_load_so_ab", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeLong("com/ss/android/ugc/aweme/experiment/AppLogScanLogMaxTimes", ABManager.getInstance().getLongValue(true, "applog_scan_log_max_times", 31744, 0L));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogJsonObjectOptAB", ABManager.getInstance().getIntValue(true, "applog_json_object_opt_v1", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnconsumedFeedCacheDeleteNoPbAidConfig", ABManager.getInstance().getIntValue(true, "unconsumed_feed_cache_delete_no_pb_aid_config", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeString("com/ss/android/ugc/aweme/feed/plato/business/experience/ab/FeedCheckUidOptToast", ABManager.getInstance().getStringValue(true, "feed_check_uid_opt_toast", 31744, ""));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/setting/ab/DiskDeepCleanUNewUpdateBugfix", ABManager.getInstance().getBooleanValue(true, "disk_deep_clean_ui_new_update_bugfix", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/NoMoreClientExtra", ABManager.getInstance().getIntValue(true, "feed_no_more_client_extra", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/JsonElementNameSortExperiment", ABManager.getInstance().getBooleanValue(true, "json_element_name_sort", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogExceptionInternalNotify", ABManager.getInstance().getBooleanValue(true, "applog_exception_internal_notify", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/im/service/wcdb/ABEnablePreloadWCDBSo", ABManager.getInstance().getIntValue(true, "im_wcdb_so_preload_expr", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogCacheLimitOpt", ABManager.getInstance().getIntValue(true, "applog_cache_limit", 31744, 0));
        Keva.getRepo("main_lego_task_optimize_enable").storeBoolean("com/ss/android/ugc/aweme/experiment/MainLegoTaskOptAB$MainHotFixDelayExperiment", ABManager.getInstance().getBooleanValue(true, "main_hotfix_delay", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/DownloadMultiProcessModeOpt", ABManager.getInstance().getIntValue(true, "download_sdk_multi_process_mode", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/PictureInitSizeAB", ABManager.getInstance().getBooleanValue(true, "pic_size_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/bytedance/ies/safemode/PrintLogOptExp", ABManager.getInstance().getIntValue(true, "boot_protector_print_log_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/NetNDSOptAB", ABManager.getInstance().getBooleanValue(true, "honor_dns_opt_ab", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/fps/FpsSampleV2AiAB", ABManager.getInstance().getBooleanValue(true, "fps_sample_opt_v2_ai", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/BitmapOptPrefetchCacheExp", ABManager.getInstance().getBooleanValue(true, "img_opt_prefetch_cache", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/setting/ab/DiskDeepCleanExperiment", ABManager.getInstance().getBooleanValue(true, "disk_deep_clean_open", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/NetCookieBatchNotifyOptExp", ABManager.getInstance().getIntValue(true, "net_cookie_batch_notify_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/legoImp/task/TimonSceneContextDisableHighFreqMethod", SettingsManager.getInstance().getIntValue("timon_scene_context_disable_high_freq_method", 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AlienCardMemLeakFix", ABManager.getInstance().getIntValue(true, "alien_card_mem_leak_fix", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/FixFailCondition", ABManager.getInstance().getBooleanValue(true, "fix_fail_condition", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedApiUsePostExp$FeedApiUsePostExpAweme", ABManager.getInstance().getIntValue(true, "feed_use_post", 31744, 1));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/qmi/QmiStaticHook", ABManager.getInstance().getIntValue(true, "qmi_static_hook", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/bytedance/ies/ugc/nunki/pythia/DegradePythiaOptAB", ABManager.getInstance().getBooleanValue(true, "degrade_pythia_opt_ab", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/FeedPreloadRequestBusinessOptAB", ABManager.getInstance().getIntValue(true, "feed_preload_request_business_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ViewObserverReportAB", ABManager.getInstance().getBooleanValue(true, "jato_view_obs_report", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/JatoPrioProtectAB", ABManager.getInstance().getIntValue(true, "jato_protect_priority_exp", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeLong("com/ss/android/ugc/aweme/experiment/AppLogEventDropLength", ABManager.getInstance().getLongValue(true, "applog_event_drop_length", 31744, Config.DEFAULT_MAX_FILE_LENGTH));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/BDXPermissionSettingsPriorityExp", ABManager.getInstance().getIntValue(true, "permission_settings_request_priority_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogEnableGetGdid", ABManager.getInstance().getBooleanValue(true, "applog_enable_get_gdid", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/SonicGsonLenOpt", ABManager.getInstance().getIntValue(true, "sonic_gson_len_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/plato/business/experience/ab/FeedCheckUidOpt", ABManager.getInstance().getIntValue(true, "feed_check_uid_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ConnectManagerLeakOptAB", ABManager.getInstance().getBooleanValue(true, "jato_connect_manager_leak_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppMonitorOptV3AB", ABManager.getInstance().getBooleanValue(true, "app_monitor_opt_v3", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogDatabaseErrorHandlerOpt", ABManager.getInstance().getIntValue(true, "applog_db_error_handler", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeLong("com/ss/android/ugc/aweme/experiment/BdtrackerReportDropTimeout", ABManager.getInstance().getLongValue(true, "bdtracker_report_drop_timeout", 31744, 5L));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABNewHeifBitmapOpt", ABManager.getInstance().getBooleanValue(true, "fresco_new_heif_bitmap_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ApmFrameCostOpt", ABManager.getInstance().getBooleanValue(true, "apm_fps_frame_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/cloudcontrol/QVsyncAB", ABManager.getInstance().getBooleanValue(true, "feed_vsync_open", 31744, false));
        Keva.getRepo("art_mprotect_opt_enable").storeBoolean("com/ss/android/ugc/aweme/experiment/ArtMProtectOptAB$ArtMProtectOptExperiment", ABManager.getInstance().getBooleanValue(true, "art_mprotect_opt_enable", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/app/experiment/LiveHandleUrlPluginOpt", ABManager.getInstance().getBooleanValue(true, "live_handle_url_plugin_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ShoppingPreloadOptAB", ABManager.getInstance().getBooleanValue(true, "ShoppingPreloadOptAB", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/TTWebViewClassLoadOptAB", ABManager.getInstance().getIntValue(true, "ttwebview_class_load_opt_ab", 31744, 0));
        C385001Uv.LJ("ab_repo_cold_boot").LJIIIIZZ(ABManager.getInstance().getValueSafely(true, "account_sdk_intercept_safety_error_code_list", 31744, int[].class, AccountSDKInterceptSafetyErrorCodeListExperiment.LIZ), "com/ss/android/ugc/aweme/account/experiment/AccountSDKInterceptSafetyErrorCodeListExperiment", "account_sdk_intercept_safety_error_code_list");
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogMaxEventWithTerminate", ABManager.getInstance().getIntValue(true, "applog_max_event_with_terminate", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogEventLimitPerRequestOpt", ABManager.getInstance().getIntValue(true, "applog_event_limit_per_request", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/FrescoInitOpt", ABManager.getInstance().getBooleanValue(true, "fresco_init_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/video/experiment/ABCacheExp", ABManager.getInstance().getBooleanValue(true, "player_setting_enable_ab_cache", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/KevaDisablePreloadAB", ABManager.getInstance().getIntValue(true, "keva_disable_preload_ab", 31744, 1));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/LaunchMemOptAB", ABManager.getInstance().getIntValue(true, "launch_mem_opt_ab", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeString("com/ss/android/ugc/aweme/experiment/WebViewProcessOptShuntExp", ABManager.getInstance().getStringValue(true, "web_view_process_shunt", 31744, ""));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/degrade/experiment/BgToBootFinishTaskRestoreAB", ABManager.getInstance().getBooleanValue(true, "bg_to_bootfinish_restore", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/SkipColdBootLocalFeedFilter", ABManager.getInstance().getIntValue(true, "skip_cold_boot_local_feed_filter", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/KitaAnimationCallAB", ABManager.getInstance().getBooleanValue(true, "kita_animation_call_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/SrBitmapPostCacheExp", ABManager.getInstance().getBooleanValue(true, "sr_bitmap_cache_post_enable", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/BdinstallPassLooperOpt", ABManager.getInstance().getBooleanValue(true, "bdinstall_pass_looper", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/legoImp/task/TimonSceneContextEnable", SettingsManager.getInstance().getIntValue("timon_scene_context_enable", 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/qmi/QmiHandlerOptV2", ABManager.getInstance().getIntValue(true, "qmi_handler_opt_v2", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/qmi/QmiHandlerOptV1", ABManager.getInstance().getIntValue(true, "qmi_handler_opt_v1", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/legoImp/task/block/strategy/StrategyMemorySBAB", ABManager.getInstance().getIntValue(true, "block_relief_strategy_memory_sb", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/RealtimeEventDowngradeOpt", ABManager.getInstance().getBooleanValue(true, "realtime_event_downgrade_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/commercialize/utils/FeedAdIdentifyOffsetMaxOpt", ABManager.getInstance().getIntValue(true, "feed_ad_identify_offset_max", 31744, 5));
        Keva.getRepo("ab_repo_cold_boot").storeFloat("com/ss/android/ugc/aweme/image/experiment/PrefetchBitmapMaxEvictionQueueSizeExp", ABManager.getInstance().getFloatValue(true, "img_prefetch_max_eviction_queue_multiple", 31744, 0.0f));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABFrescoDiskCacheAnrBugfix", ABManager.getInstance().getBooleanValue(true, "fresco_disk_cache_anr_bugfix", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedCacheTimelinessOpt", ABManager.getInstance().getIntValue(true, "feed_cacahe_timeliness_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/ApmSoloadPriorityAB", ABManager.getInstance().getIntValue(true, "apm_so_load_priority", 31744, -1));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/LowDeviceBootOptPlayConfigV1", ABManager.getInstance().getIntValue(true, "low_device_boot_opt_play_config_v1", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/search/experiment/SearchLongBarOptExperiment", ABManager.getInstance().getBooleanValue(true, "search_long_bar_entrance_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/ab/LiveInitConfigAnrFixAB", ABManager.getInstance().getBooleanValue(true, "live_init_config_anr_fix_ab", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/JatoFeatureReportUpload", ABManager.getInstance().getBooleanValue(true, "jato_feature_report_upload", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogCustomHeaderFlitterOpt", ABManager.getInstance().getBooleanValue(true, "applog_custom_header_flitter", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/ColdStartPathDelayOptSwitch", ABManager.getInstance().getIntValue(true, "cold_start_path_delay_opt_switch", 31744, 1));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/SrBitmapPreCacheExp", ABManager.getInstance().getBooleanValue(true, "sr_bitmap_cache_pre_enable", 31744, false));
        C385001Uv.LJ("ab_repo_cold_boot").LJIIIIZZ(ABManager.getInstance().getValueSafely(true, "live_init_architecture_delay_time_v2", 31744, C21254317zm.class, C01CJ.LIZ), "com/ss/android/ugc/aweme/feed/experiments/LiveInitArchitectureDelayTimeV2", "live_init_architecture_delay_time_v2");
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/FeedCacheNoWaitTopViewIdExp", ABManager.getInstance().getBooleanValue(true, "feed_cache_no_wait_top_view_id", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/PictureSrScaleLowerAB", ABManager.getInstance().getBooleanValue(true, "pic_sr_scale_lower", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/LiveEventIndexExperiment", ABManager.getInstance().getBooleanValue(true, "live_event_index", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/StringResOptAB", ABManager.getInstance().getIntValue(true, "string_res_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeString("com/ss/android/ugc/aweme/image/experiment/ABFrescoPreviewBlurHashMetadata", ABManager.getInstance().getStringValue(true, "fresco_preview_blur_hash_metadata", 31744, ""));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABFrescoUseInternalNetworkRequest", ABManager.getInstance().getBooleanValue(true, "fresco_use_internal_network_request", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/GodzillaOpt", ABManager.getInstance().getBooleanValue(true, "init_godzilla_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABDiskHasKeyOpt", ABManager.getInstance().getBooleanValue(true, "disk_has_key_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/JatoDisableGCAfterLaunch", ABManager.getInstance().getBooleanValue(true, "jato_disable_gc_block_after_launch", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/cache/experiment/FeedCacheServerRemove", ABManager.getInstance().getIntValue(true, "feed_cache_server_remove", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABFrescoImageStrategyCenter", ABManager.getInstance().getBooleanValue(true, "fresco_image_strategy_center_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeDouble("com/ss/android/ugc/aweme/experiment/AppLogSizePackLengthLimit", ABManager.getInstance().getDoubleValue(true, "applog_size_pack_length_limit", 31744, 1572864.0d));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABHeifBitmapOpt", ABManager.getInstance().getBooleanValue(true, "fresco_heif_bitmap_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/quick/presenter/FeedPresenterSkipBindOpt", ABManager.getInstance().getIntValue(true, "feed_presenter_skip_bind_opt", 31744, 0));
        Keva.getRepo("jx_boost_repo").storeBoolean("com/ss/android/ugc/aweme/jingxuan/core/experiment/JxBtmSdkPreloadOptExp", ABManager.getInstance().getBooleanValue(true, "jx_btm_sdk_preload_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/LazyLoadLegoTaskOpt", ABManager.getInstance().getBooleanValue(true, "lazy_load_lego_task_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/FeedCacheSupportMdl", ABManager.getInstance().getIntValue(true, "feed_cache_support_mdl", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/image/experiment/PictureIVVicThreadsAB", ABManager.getInstance().getIntValue(true, "pic_vvic_threads", 31744, 1));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/legoImp/task/block/strategy/StrategyBandwidthAB", ABManager.getInstance().getIntValue(true, "block_bandwidth_strategy_ab", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/juggle/ab/JuggleInterruptionEnable", ABManager.getInstance().getBooleanValue(true, "juggle_interruption_monitor_enable", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/deeplink/ab/material/MaterialAbEnableSetting", SettingsManager.getInstance().getBooleanValue("material_ab_ability_enable", true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/EnableLynxConfigLazyExperiment", ABManager.getInstance().getIntValue(true, "enable_lynx_config_lazy", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/MallDeeplinkFinderAB", ABManager.getInstance().getBooleanValue(true, "ec_enable_deeplink_prefetch", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/BootInflateExperiment", ABManager.getInstance().getIntValue(true, "boot_inflate_lego_opt_exp", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABFrescoDiskCacheAnrLogBugfix", ABManager.getInstance().getBooleanValue(true, "fresco_disk_cache_anr_log_bugfix", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/adaptation/FeedAdaptationVnPhotoFilter", ABManager.getInstance().getBooleanValue(true, "feed_adaptation_vn_photo_filter", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/net/experiment/FeedPriorityThreadV2Exp", ABManager.getInstance().getBooleanValue(true, "feed_thread_priority_core_v3", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/HeliosApplicationInfoOpt", ABManager.getInstance().getBooleanValue(true, "helios_application_info_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/commerce/sdk/ab/ECHybridSettingsFixLeakAB", ABManager.getInstance().getIntValue(true, "ec_opt_settings_fix_leak", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/plato/ab/FeedComponentIgnoreSortOpt", ABManager.getInstance().getIntValue(true, "feed_component_ignore_sort", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABNewHeifBitmapOptV3", ABManager.getInstance().getBooleanValue(true, "fresco_new_heif_bitmap_opt_v3", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/routemonitor/RouteManagerInitAsyncOpt", ABManager.getInstance().getBooleanValue(true, "route_manager_init_async_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/BstSdkLazyInitOpt", ABManager.getInstance().getIntValue(true, "bst_sdk_lazy_init_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/feed/experiments/LiveInitArchitectureOpt", ABManager.getInstance().getBooleanValue(true, "live_init_architecture_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogAsyncFlushOptExperiment", ABManager.getInstance().getIntValue(true, "applog_async_flush_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogOffLineFoldTypeHeader", ABManager.getInstance().getBooleanValue(true, "applog_offline_fold_type", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/bytedance/ies/ugc/nunki/pythia/FeedModuleDegradePythiaOptAB", ABManager.getInstance().getBooleanValue(true, "feed_module_degrade_pythia_opt_ab", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/WebViewProcessOpt", ABManager.getInstance().getBooleanValue(true, "tt_web_view_process_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/BdtrackerPackMultiQueryOpt", ABManager.getInstance().getBooleanValue(true, "bdtracker_pack_multi_query_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/SystemCacheOptExperiment", ABManager.getInstance().getIntValue(true, "system_cache_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/commerce/sdk/mall/ab/ECFirstScreenImageMonitorEnableAB", ABManager.getInstance().getBooleanValue(true, "ec_first_screen_image_monitor_enable", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogFullExceptionOptExperiment", ABManager.getInstance().getBooleanValue(true, "applog_full_exception_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/ab/LaunchApplicationCostOptAB", ABManager.getInstance().getIntValue(true, "launch_application_cost_opt_ab", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/QContextLifecycleLeakFix", ABManager.getInstance().getIntValue(true, "qcontext_lifecycle_leak_fix", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AntiFeedOptAB", ABManager.getInstance().getBooleanValue(true, "anti_feed_opt_ab", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/map/MapInitializerConfig", SettingsManager.getInstance().getBooleanValue("enable_map_boot_init_task", true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ApmCpuMergeAB", ABManager.getInstance().getBooleanValue(true, "apm_cpu_merge_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedLoadCacheV3TimeExperiment", ABManager.getInstance().getIntValue(true, "is_feed_load_cache_v3_time", 31744, 24));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/setting/SkinTaskJxAb", ABManager.getInstance().getIntValue(true, "skin_task_jx_ab", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/ApmFpsBigObjOptAB", ABManager.getInstance().getBooleanValue(true, "apm_fps_obj_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeString("com/ss/android/ugc/aweme/feed/cache/experiment/RequestFrequencyControlAB", ABManager.getInstance().getStringValue(true, "feed_cache_frequency_control", 31744, ""));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/SystemNotifyFeedRestoreOptAB", ABManager.getInstance().getBooleanValue(true, "system_notify_feed_restore", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/LiveWebviewPriorityAB", ABManager.getInstance().getBooleanValue(true, "live_webview_priority", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/BdtrackerReportDropRetryTimes", ABManager.getInstance().getIntValue(true, "bdtracker_report_drop_retry_times", 31744, 10));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnconsumedFeedCacheMultiFeedsConfig", ABManager.getInstance().getIntValue(true, "unconsumed_feed_cache_multi_feeds_config", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/commerce/sdk/mall/ab/MallImmerseOptAB", ABManager.getInstance().getIntValue(true, "ec_mall_immerse_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogMaxRequestTimesOpt", ABManager.getInstance().getIntValue(true, "applog_max_request_times", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeFloat("com/ss/android/ugc/aweme/experiment/SuperThreadPoolSampling", ABManager.getInstance().getFloatValue(true, "super_thread_pool_sampling", 31744, 0.0f));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedApiBodySwitch", ABManager.getInstance().getIntValue(true, "feed_api_body_switch", 31744, 1));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/legoImp/task/TimonSceneContextProducerReportEnable", SettingsManager.getInstance().getIntValue("timon_scene_context_producer_report_enable", 0));
        Keva.getRepo("ab_repo_cold_boot").storeString("com/ss/android/ugc/aweme/experiment/AnrSnapBoostDisableOptBlackListAB", ABManager.getInstance().getStringValue(true, "ANRSnapBoostOptAB_blacklist", 31744, ""));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/setting/ab/CleanRebootExperiment", ABManager.getInstance().getBooleanValue(true, "disk_deep_clean_reboot", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppLogGdidRetryInterval", ABManager.getInstance().getIntValue(true, "applog_gdid_retry_interval", 31744, 10000));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/feed/plato/business/experience/statistics/utils/AppLogEventObserverExecAsyncOpt", ABManager.getInstance().getBooleanValue(true, "enable_applog_event_observer_exec_async", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogPackTableSimple", ABManager.getInstance().getBooleanValue(true, "app_log_pack_table_simple", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/SmartRoutePreloadExperiment", ABManager.getInstance().getBooleanValue(true, "open_smartrouter_preload_opt", 31744, false));
        Keva.getRepo("launch_so_load_monitor_repo").storeInt("com/ss/android/ugc/aweme/experiment/LaunchSoLoadMonitorExperiment", ABManager.getInstance().getIntValue(true, "launch_so_load_monitor", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogTryWaitDidInitOptExperimentConfig", ABManager.getInstance().getBooleanValue(true, "enable_applog_try_did_init_opt", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/image/experiment/bugfix/ABLightenCustomCacheDownloadBugfix", ABManager.getInstance().getIntValue(true, "lighten_custom_cache_download_bugfix", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/DeviceRegisterInterceptorOpt", ABManager.getInstance().getBooleanValue(true, "device_register_interceptor_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeLong("com/ss/android/ugc/aweme/experiment/ProfileInstallerBaseArtLimitAB", ABManager.getInstance().getLongValue(true, "jato_profile_installer_baseart_limit", 31744, 0L));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/awemepushapi/settings/PushClickCallbackExperiment", ABManager.getInstance().getBooleanValue(true, "push_click_callback_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/plugin/experiment/PluginLiveAnrOptimizeOpt", ABManager.getInstance().getIntValue(true, "plugin_live_anr_optimize", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/settings/SearcDefaultAppMiraResSwitch", ABManager.getInstance().getBooleanValue(true, "search_default_res_whitelist_switch", 31744, true));
        C385001Uv.LJ("ab_repo_cold_boot").LJIIIIZZ(ABManager.getInstance().getValueSafely(true, "applog_event_forward", 31744, AppLogEventForwardConfig.class, C01CO.LIZ), "com/ss/android/ugc/aweme/experiment/AppLogEventForwardAB", "applog_event_forward");
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/search/experiment/SearchLongBarEntranceNewExperiment", ABManager.getInstance().getBooleanValue(true, "search_long_bar_entrance_new", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedRestoreOpenCacheConfig", ABManager.getInstance().getIntValue(true, "enable_feed_restore_open_cache", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/setting/ab/DiskDeepCleanUIExperiment", ABManager.getInstance().getIntValue(true, "disk_deep_clean_ui_new", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/AppTaskProviderANROptAB", ABManager.getInstance().getIntValue(true, "app_task_provider_anr_opt_ab", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/ChooseFirstFeedRemoveDataOpt", ABManager.getInstance().getIntValue(true, "choose_first_feed_remove_data_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/image/experiment/ABFrescoMaxEntrySizeOpt", ABManager.getInstance().getIntValue(true, "fresco_max_entry_size_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/AppLogSqliteSynchronousAB", ABManager.getInstance().getBooleanValue(true, "app_log_sqlite_synchronous_ab", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/legoImp/dex2oat/ab/LoadDexTimeoutAB", ABManager.getInstance().getIntValue(true, "load_dex_timeout_ab", 31744, 0));
        C385001Uv.LJ("ab_repo_cold_boot").LJIIIIZZ(SettingsManager.getInstance().getValueSafely("timon_combine_log_config", JsonObject.class, null), "com/ss/android/ugc/aweme/legoImp/task/TimonCombineLogConfig", "timon_combine_log_config");
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/JatoCpuSetBindAB", ABManager.getInstance().getBooleanValue(true, "jato_cpu_set_bind", 31744, true));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/JatoPrioProtectForOtherThreadAB", ABManager.getInstance().getBooleanValue(true, "jato_prio_protect_other_thread_exp", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/image/experiment/ABFrescoMultiUrlCacheOpt", ABManager.getInstance().getBooleanValue(true, "fresco_multi_url_cache_opt", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/FrescoDelayWriteDiskExperiment", ABManager.getInstance().getIntValue(true, "fresco_delay_write_disk", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnconsumedFeedCacheMultiCheckSavedAidConfig", ABManager.getInstance().getIntValue(true, "unconsumed_feed_cache_multi_check_saved_config", 31744, 1));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/experiment/FeedCacheChooseOpt", ABManager.getInstance().getIntValue(true, "feed_cacahe_choose_opt", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeLong("com/ss/android/ugc/aweme/experiment/AppLogWalOptExperiment", ABManager.getInstance().getLongValue(true, "applog_wal_opt", 31744, -1L));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnreadCacheChooseFirst", SettingsManager.getInstance().getIntValue("unread_choose_first", 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/experiment/BdtrackerMaxRequestOnceReport", ABManager.getInstance().getIntValue(true, "bdtracker_max_request_once_report", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/JatoGcBlockerSupportAPEXExpAB", ABManager.getInstance().getBooleanValue(true, "jato_gcblocker_support_apex", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/experiment/FixInitSkinTask", ABManager.getInstance().getBooleanValue(true, "fix_init_skin_task", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeInt("com/ss/android/ugc/aweme/search/experiment/SearchLongBarTimeoutDurationExperiment", ABManager.getInstance().getIntValue(true, "search_long_bar_timeout_duration", 31744, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
        Keva.getRepo("main_lego_task_optimize_enable").storeBoolean("com/ss/android/ugc/aweme/experiment/MainLegoTaskOptAB$MainLegoTaskOptExperiment", ABManager.getInstance().getBooleanValue(true, "main_lego_task_optimize_enable", 31744, false));
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("com/ss/android/ugc/aweme/net/experiment/FeedPriorityThreadV3Exp", ABManager.getInstance().getBooleanValue(true, "feed_thread_priority_update_v3", 31744, false));
    }

    public static void LIZLLL() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("keva_fast_binder_repo", 1);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeBoolean("keva_fast_binder_enable", ABManager.getInstance().getBooleanValue(true, "keva_fast_binder_enable", 31744, false));
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeBoolean("GSON_CACHE_OPT_AB", ABManager.getInstance().getBooleanValue(true, "gson_cache_opt", 31744, false));
    }

    public static void LIZJ() {
        try {
            C01LF c01lf = (C01LF) SettingsManager.getInstance().getValueSafely("smart_protector_config", C01LF.class, null);
            String string = "";
            JsonElement jsonElement = (JsonElement) SettingsManager.getInstance().getValueSafely("smart_protector_cloud_Exception", JsonElement.class, null);
            if (jsonElement != null) {
                string = jsonElement.toString();
            }
            if (c01lf != null) {
                C01CG c01cg = new C01CG();
                c01cg.LIZ = c01lf.LIZ;
                c01cg.LIZIZ = c01lf.LIZJ;
                c01cg.LIZJ = c01lf.LIZIZ;
                c01cg.LIZLLL = c01lf.LIZLLL;
                c01cg.LJ = c01lf.LJ;
                c01cg.LJFF = c01lf.LJFF;
                c01cg.LJI = c01lf.LJI;
                c01cg.LJII = c01lf.LJII;
                c01cg.LJIIIIZZ = c01lf.LJIIIIZZ;
                c01cg.LJIIIZ = c01lf.LJIIIZ;
                c01cg.LJIIJJI = c01lf.LJIIJ;
                c01cg.LJIIJ = string;
                c01cg.LJIIL = C191200hf.LIZ;
                C2370751HkU.LIZIZ().LJIIL(c01cg.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.boo2.col39", "saboo1pro35set1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJFF() {
        String string;
        String string2;
        String string3;
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        JsonObject jsonObjectLIZ = C01CM.LIZ();
        String str = "{}";
        if (jsonObjectLIZ == null || (string = jsonObjectLIZ.toString()) == null) {
            string = "{}";
        }
        repo.storeString("ecom_bcm_config", string);
        Keva repo2 = Keva.getRepo("ab_repo_cold_boot");
        JsonObject jsonObjectLIZ2 = C01CL.LIZ();
        if (jsonObjectLIZ2 == null || (string2 = jsonObjectLIZ2.toString()) == null) {
            string2 = "{}";
        }
        repo2.storeString("btm_sdk_config", string2);
        Keva repo3 = Keva.getRepo("ab_repo_cold_boot");
        JsonElement jsonElement = (JsonElement) SettingsManager.getInstance().getValueSafely("ecom_client_data_tracker_config", JsonObject.class, null);
        if (jsonElement != null && (string3 = jsonElement.toString()) != null) {
            str = string3;
        }
        repo3.storeString("ecom_client_data_tracker_config", str);
    }

    public static void LIZIZ() {
        Function2<Keva, Gson, Unit> function2 = new Function2<Keva, Gson, Unit>() { // from class: X.01IB
            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(Keva keva, Gson gson) {
                Keva keva2 = keva;
                Gson gson2 = gson;
                keva2.storeString("applist_config", GsonProtectorUtils.toJson(gson2, SettingsManager.getInstance().getValueSafely("timon_applist_control", C833860Wgf.class, C01IC.LIZ)));
                keva2.storeString("readphone_config", GsonProtectorUtils.toJson(gson2, SettingsManager.getInstance().getValueSafely("timon_read_phone_state", C352701Ik.class, C01ID.LIZ)));
                keva2.storeBoolean("readcalendar_config", Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("timon_read_calendar_v2", true)).booleanValue());
                return null;
            }
        };
        Lazy lazy = LaunchABCallOpt.LIZ;
        try {
            boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "launch_ab_call_opt_ab", 31744, false);
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("launch_ab_call_opt_repo", 1);
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("enable", booleanValue);
            if (booleanValue) {
                ABManager aBManager = ABManager.getInstance();
                C01IJ c01ij = C01IA.LIZ;
                C01IJ c01ij2 = (C01IJ) aBManager.getValueSafely(true, "scalpel_launch_auto_start_config", 31744, C01IJ.class, c01ij);
                if (c01ij2 != null && Intrinsics.areEqual(c01ij, c01ij2)) {
                    c01ij2 = null;
                }
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("scalpel_config", GsonUtil.getGson().toJson(c01ij2));
                Intrinsics.checkNotNull(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo);
                Gson gson = GsonUtil.getGson();
                Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
                function2.invoke(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, gson);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.lau21", "u", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Function2<Keva, Gson, Unit> function22 = new Function2<Keva, Gson, Unit>() { // from class: X.01EO
            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(Keva keva, Gson gson2) {
                Keva keva2 = keva;
                Gson gson3 = gson2;
                C461730Hwu c461730Hwu = UGLaunchGuessExperiment.LIZ;
                Intrinsics.checkNotNullParameter(keva2, "keva");
                Intrinsics.checkNotNullParameter(gson3, "gson");
                try {
                    ABManager aBManager2 = ABManager.getInstance();
                    C461730Hwu c461730Hwu2 = UGLaunchGuessExperiment.LIZ;
                    C461730Hwu c461730Hwu3 = (C461730Hwu) aBManager2.getValueSafely(true, "ug_launch_guess_experiment", 31744, C461730Hwu.class, c461730Hwu2);
                    if (c461730Hwu2 == c461730Hwu3) {
                        keva2.erase("key_ug_launch_guess");
                    } else {
                        keva2.storeString("key_ug_launch_guess", gson3.toJson(c461730Hwu3));
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.ug.exp.exp1.ugl4", "u", "java/lang/Throwable", ProfileManager.VERSION);
                }
                keva2.storeBoolean("key_feed_thread_priority", ABManager.getInstance().getBooleanValue(true, "feed_thread_priority_enable", 31744, false));
                Lazy lazy2 = LargeFontCommentHotSwitchAdaptSettings.LIZ;
                try {
                    keva2.storeBoolean("key_large_font_comment", SettingsManager.getInstance().getBooleanValue("large_font_comment_hot_switch_adapt", true));
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.u.aw.lar.set1.lar17", "u", "java/lang/Throwable", ProfileManager.VERSION);
                }
                keva2.storeBoolean("key_feed_thread_priority_v2", ABManager.getInstance().getBooleanValue(true, "feed_thread_priority_v2", 31744, false));
                return null;
            }
        };
        Lazy lazy2 = LaunchCostOptAB.LIZ;
        try {
            int intValue = ABManager.getInstance().getIntValue(true, "launch_cost_opt_ab", 31744, 0);
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("launch_cost_opt_ab_repo", 1);
            if ((intValue & 1) > 0) {
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.storeInt("config", intValue);
                Intrinsics.checkNotNull(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2);
                Gson gson2 = GsonUtil.getGson();
                Intrinsics.checkNotNullExpressionValue(gson2, "getGson(...)");
                function22.invoke(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2, gson2);
                return;
            }
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.clear();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ex.lau16", "u", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJ(Keva keva) {
        boolean z = C01CI.LIZ;
        ABManager aBManager = ABManager.getInstance();
        C337101Ck c337101Ck = C01CI.LIZLLL;
        C337101Ck c337101Ck2 = (C337101Ck) aBManager.getValueSafely(true, "NpthEnsureOptAB", 31744, C337101Ck.class, c337101Ck);
        if (c337101Ck2 != null) {
            c337101Ck = c337101Ck2;
        }
        keva.storeBoolean("key_npth_ensure_opt_enable", c337101Ck.LIZ);
        keva.storeInt("key_npth_ensure_opt_max_chche_size", c337101Ck.LIZIZ);
        keva.storeInt("key_npth_ensure_queue_limit_size", c337101Ck.LIZJ);
    }
}
