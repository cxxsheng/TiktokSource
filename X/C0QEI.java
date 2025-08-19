package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0QEI, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QEI {
    public static void LIZ() {
        ConcurrentHashMap<String, C669110Q6g> concurrentHashMap = UltraSettingsManager.LIZ;
        Class cls = Boolean.TYPE;
        UltraSettingsManager.LIZIZ("live_linkmic_api_fetch_use_uplink", new C669110Q6g("live_linkmic_api_fetch_use_uplink", Reflection.getOrCreateKotlinClass(cls), "连麦api请求是否用上行uplink发送", ""));
        UltraSettingsManager.LIZIZ("live_check_linker_interval", new C669110Q6g("live_check_linker_interval", Reflection.getOrCreateKotlinClass(Integer.TYPE), "连线id上传轮训间隔", ""));
        UltraSettingsManager.LIZIZ("live_check_linker_enable", new C669110Q6g("live_check_linker_enable", Reflection.getOrCreateKotlinClass(cls), "是否开启上报，默认开启", ""));
        UltraSettingsManager.LIZIZ("link_rev_connect_config", new C669110Q6g("link_rev_connect_config", Reflection.getOrCreateKotlinClass(C20961516te.class), "建联超时等配置", ""));
        UltraSettingsManager.LIZIZ("live_msg_channel_setting", new C669110Q6g("live_msg_channel_setting", Reflection.getOrCreateKotlinClass(C0QEN.class), "消息多通道开关", ""));
        UltraSettingsManager.LIZIZ("update_room_by_invite_result", new C669110Q6g("update_room_by_invite_result", Reflection.getOrCreateKotlinClass(cls), "使用invite回包的room更新inviteParams", ""));
        UltraSettingsManager.LIZIZ("live_stream_enable_sei_sign", new C669110Q6g("live_stream_enable_sei_sign", Reflection.getOrCreateKotlinClass(cls), "是否启用SEI帧签名", ""));
        UltraSettingsManager.LIZIZ("show_link_cross_room_reset_stacktrace", new C669110Q6g("show_link_cross_room_reset_stacktrace", Reflection.getOrCreateKotlinClass(cls), "LinkCrossRoomDataHolder reset 时是否 alog 打印 stacktrace", ""));
        UltraSettingsManager.LIZIZ("live_turn_on_opt_enable", new C669110Q6g("live_turn_on_opt_enable", Reflection.getOrCreateKotlinClass(cls), "开启RTC超时leave channel", ""));
        UltraSettingsManager.LIZIZ("live_revenue_interact_forward_stream_opt_enable", new C669110Q6g("live_revenue_interact_forward_stream_opt_enable", Reflection.getOrCreateKotlinClass(cls), "跨房推流优化开关", ""));
        UltraSettingsManager.LIZIZ("live_monitor_livecore_resolution_enable", new C669110Q6g("live_monitor_livecore_resolution_enable", Reflection.getOrCreateKotlinClass(cls), "pk及多人主播连线监控裁剪分辨率开关", ""));
        UltraSettingsManager.LIZIZ("live_pk_monitor_rtc_resolution_enable", new C669110Q6g("live_pk_monitor_rtc_resolution_enable", Reflection.getOrCreateKotlinClass(cls), "pk及多人主播连线监控推流分辨率开关", ""));
        UltraSettingsManager.LIZIZ("live_core_reset_params_leave_channel", new C669110Q6g("live_core_reset_params_leave_channel", Reflection.getOrCreateKotlinClass(cls), "下麦时重置LiveCore参数新方式", ""));
        UltraSettingsManager.LIZIZ("enable_rtc_chorus_optimic", new C669110Q6g("enable_rtc_chorus_optimic", Reflection.getOrCreateKotlinClass(cls), "开启rtc副唱优化", ""));
        UltraSettingsManager.LIZIZ("live_link_sdk_enable_switch", new C669110Q6g("live_link_sdk_enable_switch", Reflection.getOrCreateKotlinClass(cls), "LiveLinkSDK兜底开关", ""));
        UltraSettingsManager.LIZIZ("live_link_sdk_multi_supported_scenes", new C669110Q6g("live_link_sdk_multi_supported_scenes", Reflection.getOrCreateKotlinClass(Object[].class), "直播连麦场景接入LiveLinkSDK", ""));
        UltraSettingsManager.LIZIZ("multi_link_audience_rtc_render_yuv_opt", new C669110Q6g("multi_link_audience_rtc_render_yuv_opt", Reflection.getOrCreateKotlinClass(cls), "多人场景嘉宾侧RTC渲染YUV优化", ""));
        UltraSettingsManager.LIZIZ("live_rev_kibana_log_debug", new C669110Q6g("live_rev_kibana_log_debug", Reflection.getOrCreateKotlinClass(cls), "营收kibanaLogDebug开关", ""));
        UltraSettingsManager.LIZIZ("live_rev_scene_merge", new C669110Q6g("live_rev_scene_merge", Reflection.getOrCreateKotlinClass(cls), "scene合并", ""));
    }
}
