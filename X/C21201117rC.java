package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17rC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21201117rC {
    public static void LIZ() {
        ConcurrentHashMap<String, C669110Q6g> concurrentHashMap = UltraSettingsManager.LIZ;
        Class cls = Boolean.TYPE;
        UltraSettingsManager.LIZIZ("live_gift_use_kmp_gift_dialog", new C669110Q6g("live_gift_use_kmp_gift_dialog", Reflection.getOrCreateKotlinClass(cls), "安卓是否使用Kmp礼物面板", "lifengji"));
        UltraSettingsManager.LIZIZ("live_gift_resource_downloader_enable", new C669110Q6g("live_gift_resource_downloader_enable", Reflection.getOrCreateKotlinClass(InterfaceC21215417tV.class), "新的资源下载器", "zhaozhuo"));
        UltraSettingsManager.LIZIZ("gift_resource_find_opt", new C669110Q6g("gift_resource_find_opt", Reflection.getOrCreateKotlinClass(InterfaceC21128917fY.class), "是否启动资源查找效率优化", "zhaozhuo"));
        UltraSettingsManager.LIZIZ("live_gift_asset_delete_optimize_config", new C669110Q6g("live_gift_asset_delete_optimize_config", Reflection.getOrCreateKotlinClass(InterfaceC264390AHq.class), "不用进直播间也能进行资源删除优化", "chenjiaxin.lucky"));
        UltraSettingsManager.LIZIZ("live_gift_clean_strategy_config", new C669110Q6g("live_gift_clean_strategy_config", Reflection.getOrCreateKotlinClass(InterfaceC21141917he.class), "礼物资源清理配置", "chenjiaxin.lucky"));
        UltraSettingsManager.LIZIZ("live_gift_asset_clean_in_room_config", new C669110Q6g("live_gift_asset_clean_in_room_config", Reflection.getOrCreateKotlinClass(InterfaceC1621620sBx.class), "直播间内手动清理缓存配置", "wanghaodong.321"));
        UltraSettingsManager.LIZIZ("live_gift_download_main_thread_enable", new C669110Q6g("live_gift_download_main_thread_enable", Reflection.getOrCreateKotlinClass(cls), "打开礼物面板调用切换至主线程", "chenjiaxin"));
        UltraSettingsManager.LIZIZ("live_effect_download_logic_support_dynamic", new C669110Q6g("live_effect_download_logic_support_dynamic", Reflection.getOrCreateKotlinClass(cls), "主播侧和lottie资源也支持downloadtype", "chenjiaxin.lucky"));
        UltraSettingsManager.LIZIZ("live_cancel_asset_download_exist_room", new C669110Q6g("live_cancel_asset_download_exist_room", Reflection.getOrCreateKotlinClass(cls), "退房是否取消资源下载", "chenjiaxin"));
        UltraSettingsManager.LIZIZ("live_clear_download_listener_exist_room", new C669110Q6g("live_clear_download_listener_exist_room", Reflection.getOrCreateKotlinClass(cls), "退房是否移除监听", "chenjiaxin"));
        UltraSettingsManager.LIZIZ("live_gift_list_and_asset_add_header", new C669110Q6g("live_gift_list_and_asset_add_header", Reflection.getOrCreateKotlinClass(cls), "礼物列表和资源列表添加header", "chenjiaxin.lucky"));
        UltraSettingsManager.LIZIZ("live_asset_clean_config_enable", new C669110Q6g("live_asset_clean_config_enable", Reflection.getOrCreateKotlinClass(InterfaceC1651240sxj.class), "是否开启礼物资源清理", "chenjiaxin"));
        UltraSettingsManager.LIZIZ("live_gift_asset_cdn_opt", new C669110Q6g("live_gift_asset_cdn_opt", Reflection.getOrCreateKotlinClass(InterfaceC1641890sie.class), "礼物和资源列表域名优化", "zhaozhuo"));
        UltraSettingsManager.LIZIZ("live_download_asset_config", new C669110Q6g("live_download_asset_config", Reflection.getOrCreateKotlinClass(InterfaceC1652530szo.class), "礼物资源下载配置", "chenjiaxin"));
        UltraSettingsManager.LIZIZ("live_gift_deep_clean_download_downgrade_enable", new C669110Q6g("live_gift_deep_clean_download_downgrade_enable", Reflection.getOrCreateKotlinClass(cls), "礼物资源下载降级", "chenjiaxin"));
        UltraSettingsManager.LIZIZ("live_asset_service_opt_config", new C669110Q6g("live_asset_service_opt_config", Reflection.getOrCreateKotlinClass(InterfaceC21214317tK.class), "AssetService性能优化", "zhaozhuo"));
        UltraSettingsManager.LIZIZ("live_gift_show_now_config", new C669110Q6g("live_gift_show_now_config", Reflection.getOrCreateKotlinClass(InterfaceC1643410sl6.class), "礼物立见配置", "chenjiaxin"));
        UltraSettingsManager.LIZIZ("live_gift_new_combo_and_tray_style_config", new C669110Q6g("live_gift_new_combo_and_tray_style_config", Reflection.getOrCreateKotlinClass(InterfaceC1638070scU.class), "连送效果优化", "yaozu"));
        UltraSettingsManager.LIZIZ("live_gift_tray_group_mode_server_control", new C669110Q6g("live_gift_tray_group_mode_server_control", Reflection.getOrCreateKotlinClass(cls), "大礼物托盘聚合模式使用服务端字段控制", "wanghaodong.321"));
        UltraSettingsManager.LIZIZ("live_gift_list_paging_config", new C669110Q6g("live_gift_list_paging_config", Reflection.getOrCreateKotlinClass(InterfaceC1652580szt.class), "礼物列表分页配置", "wanghaodong.321"));
        UltraSettingsManager.LIZIZ("live_gift_buff_and_diy_card_config", new C669110Q6g("live_gift_buff_and_diy_card_config", Reflection.getOrCreateKotlinClass(InterfaceC21218017tv.class), "buff卡和diy卡规范化配置", "chenhao.z"));
        UltraSettingsManager.LIZIZ("gift_assets_frequent_call_opt", new C669110Q6g("gift_assets_frequent_call_opt", Reflection.getOrCreateKotlinClass(InterfaceC1643440sl9.class), "礼物assets高频调用优化", ""));
        UltraSettingsManager.LIZIZ("gift_panel_frequent_call_opt", new C669110Q6g("gift_panel_frequent_call_opt", Reflection.getOrCreateKotlinClass(InterfaceC21201517rG.class), "礼物面板高频调用优化", ""));
        UltraSettingsManager.LIZIZ("gift_panel_sync_load_widget", new C669110Q6g("gift_panel_sync_load_widget", Reflection.getOrCreateKotlinClass(cls), "GiftPanelWidget改成同步加载", ""));
        UltraSettingsManager.LIZIZ("gift_panel_init_state_opt_config", new C669110Q6g("gift_panel_init_state_opt_config", Reflection.getOrCreateKotlinClass(InterfaceC21218217tx.class), "礼物面板state初始化优化配置", ""));
        UltraSettingsManager.LIZIZ("gift_panel_async_load_annie_card", new C669110Q6g("gift_panel_async_load_annie_card", Reflection.getOrCreateKotlinClass(cls), "礼物面板异步加载Lynx组件", ""));
        UltraSettingsManager.LIZIZ("gift_page_list_cache_enable", new C669110Q6g("gift_page_list_cache_enable", Reflection.getOrCreateKotlinClass(cls), "礼物GiftPageList缓存", ""));
        UltraSettingsManager.LIZIZ("recharge_open_gift_panel_not_refresh_list", new C669110Q6g("recharge_open_gift_panel_not_refresh_list", Reflection.getOrCreateKotlinClass(cls), "充值面板返回礼物面板不刷新礼物列表", ""));
        UltraSettingsManager.LIZIZ("gift_panel_async_task_config", new C669110Q6g("gift_panel_async_task_config", Reflection.getOrCreateKotlinClass(InterfaceC21218417tz.class), "礼物面板任务异步化配置", ""));
        UltraSettingsManager.LIZIZ("gift_panel_mutate_external_opt", new C669110Q6g("gift_panel_mutate_external_opt", Reflection.getOrCreateKotlinClass(InterfaceC1651700syT.class), "礼物面板mutateExternal优化", ""));
        UltraSettingsManager.LIZIZ("gift_panel_default_select_animation_opt", new C669110Q6g("gift_panel_default_select_animation_opt", Reflection.getOrCreateKotlinClass(cls), "礼物面板默认选中动画优化", ""));
        UltraSettingsManager.LIZIZ("gift_panel_open_animation_opt", new C669110Q6g("gift_panel_open_animation_opt", Reflection.getOrCreateKotlinClass(cls), "礼物面板打开动画优化", ""));
        UltraSettingsManager.LIZIZ("live_assets_manager_read_setting_optimize", new C669110Q6g("live_assets_manager_read_setting_optimize", Reflection.getOrCreateKotlinClass(cls), "AssetsManager读取Setting优化实验开关", "ouzhiqian"));
        UltraSettingsManager.LIZIZ("live_gift_multi_asset_fast_play_enable", new C669110Q6g("live_gift_multi_asset_fast_play_enable", Reflection.getOrCreateKotlinClass(cls), "礼物面板资源排序优化开关", "chenfuqiagn"));
        UltraSettingsManager.LIZIZ("gift_h265_resource_enable", new C669110Q6g("gift_h265_resource_enable", Reflection.getOrCreateKotlinClass(cls), "是否开启礼物265资源", "chenfuqiang"));
        UltraSettingsManager.LIZIZ("live_gift_265_super_resource_enable", new C669110Q6g("live_gift_265_super_resource_enable", Reflection.getOrCreateKotlinClass(cls), "是否开启超分", "chenjiaxin"));
        Class cls2 = Integer.TYPE;
        UltraSettingsManager.LIZIZ("live_asset_cancel_download_storage_pool", new C669110Q6g("live_asset_cancel_download_storage_pool", Reflection.getOrCreateKotlinClass(cls2), "礼物资源超低存储场景阈值，-1为未命中", "zhaozhuo"));
        UltraSettingsManager.LIZIZ("live_enable_gift_full_link_monitor", new C669110Q6g("live_enable_gift_full_link_monitor", Reflection.getOrCreateKotlinClass(cls), "金主送礼接入Trace", "zhaozhuo"));
        UltraSettingsManager.LIZIZ("live_gift_monitro_send_gift_action", new C669110Q6g("live_gift_monitro_send_gift_action", Reflection.getOrCreateKotlinClass(cls), "送礼action接入Trace", "yaozu"));
        UltraSettingsManager.LIZIZ("live_gift_enable_receiver_full_link", new C669110Q6g("live_gift_enable_receiver_full_link", Reflection.getOrCreateKotlinClass(cls), "收礼人收礼链路接入Trace", "zhaozhuo"));
        UltraSettingsManager.LIZIZ("live_gift_send_play_now_config", new C669110Q6g("live_gift_send_play_now_config", Reflection.getOrCreateKotlinClass(InterfaceC1641840siZ.class), "金主送礼特效立见", "zhaozhuo"));
        UltraSettingsManager.LIZIZ("enable_record_download_info", new C669110Q6g("enable_record_download_info", Reflection.getOrCreateKotlinClass(cls), "启用 记录特效下载顺序，用于礼物下载顺序、限速优化 测试验证", "chenfuqiang"));
        UltraSettingsManager.LIZIZ("live_gift_enable_assets_download_cache_key", new C669110Q6g("live_gift_enable_assets_download_cache_key", Reflection.getOrCreateKotlinClass(cls), "礼物资源检查是否添加缓存key", "ouzhiqian"));
        UltraSettingsManager.LIZIZ("live_gift_panel_stutter_opt_config", new C669110Q6g("live_gift_panel_stutter_opt_config", Reflection.getOrCreateKotlinClass(InterfaceC21110517ca.class), "礼物面板卡顿优化", "shihongjie"));
        UltraSettingsManager.LIZIZ("live_effects_update_increment", new C669110Q6g("live_effects_update_increment", Reflection.getOrCreateKotlinClass(cls), "effects接口增量下发开关", "wujinglei"));
        UltraSettingsManager.LIZIZ("live_get_asset_file_size_opt", new C669110Q6g("live_get_asset_file_size_opt", Reflection.getOrCreateKotlinClass(cls), "获取下载礼物资源大小优化", "zhaozhuo"));
        UltraSettingsManager.LIZIZ("live_gift_image_format_use_webp", new C669110Q6g("live_gift_image_format_use_webp", Reflection.getOrCreateKotlinClass(cls), "礼物图片格式", "zhaozhuo.119"));
        UltraSettingsManager.LIZIZ("live_gift_resource_check_anr_opt", new C669110Q6g("live_gift_resource_check_anr_opt", Reflection.getOrCreateKotlinClass(cls), "礼物资源查找anr优化", "zhaozhuo.119"));
        UltraSettingsManager.LIZIZ("live_support_pk_effect_gift", new C669110Q6g("live_support_pk_effect_gift", Reflection.getOrCreateKotlinClass(cls), "支持pk跟流礼物开关", "zhouenjie"));
        UltraSettingsManager.LIZIZ("live_asset_cache_detele_new_strategy", new C669110Q6g("live_asset_cache_detele_new_strategy", Reflection.getOrCreateKotlinClass(cls), "是否启用礼物特效资源缓存删除新策略", "wangting"));
        UltraSettingsManager.LIZIZ("live_asset_enterroom_download_status", new C669110Q6g("live_asset_enterroom_download_status", Reflection.getOrCreateKotlinClass(cls2), "0为默认状态，1为对照组，2为实验组", "zhaozhuo"));
        UltraSettingsManager.LIZIZ("live_gift_guest_pre_download_enable", new C669110Q6g("live_gift_guest_pre_download_enable", Reflection.getOrCreateKotlinClass(cls), "是否开启人脸预加载飞麦", "chenjiaxin.lucky"));
        UltraSettingsManager.LIZIZ("enable_assets_delete_time_limit", new C669110Q6g("enable_assets_delete_time_limit", Reflection.getOrCreateKotlinClass(cls), "是否开启资源删除的频控", "lujingming"));
        UltraSettingsManager.LIZIZ("live_get_disk_available_size_opt", new C669110Q6g("live_get_disk_available_size_opt", Reflection.getOrCreateKotlinClass(cls), "获取磁盘可用存储空间", "zhaozhuo"));
        UltraSettingsManager.LIZIZ("live_gift_buff_show_now", new C669110Q6g("live_gift_buff_show_now", Reflection.getOrCreateKotlinClass(cls), "是否开启buff卡的礼物立见，只有这个buff卡对应的主礼物参与了礼物立见，这个开关才生效", "chenjiaxin"));
        UltraSettingsManager.LIZIZ("live_gift_harmony_gift_panel_config", new C669110Q6g("live_gift_harmony_gift_panel_config", Reflection.getOrCreateKotlinClass(InterfaceC21218617u1.class), "鸿蒙礼物面板", "yaozu"));
        UltraSettingsManager.LIZIZ("live_gift_harmony_buff_pre_check", new C669110Q6g("live_gift_harmony_buff_pre_check", Reflection.getOrCreateKotlinClass(cls), "鸿蒙礼物面板", "yaozu"));
        UltraSettingsManager.LIZIZ("live_gift_harmony_support_gift", new C669110Q6g("live_gift_harmony_support_gift", Reflection.getOrCreateKotlinClass(List.class), "鸿蒙礼物面板", "yaozu"));
        UltraSettingsManager.LIZIZ("live_gift_harmony_support_gift_by_id", new C669110Q6g("live_gift_harmony_support_gift_by_id", Reflection.getOrCreateKotlinClass(List.class), "鸿蒙礼物面板支持的礼物id", "wanghaodong.321"));
        UltraSettingsManager.LIZIZ("live_harmony_gift_panel_not_show_now_gift_id", new C669110Q6g("live_harmony_gift_panel_not_show_now_gift_id", Reflection.getOrCreateKotlinClass(List.class), "鸿蒙礼物面板非立见礼物", "wanghaodong.321"));
        UltraSettingsManager.LIZIZ("live_harmony_prefetch_gift_assets_id_list", new C669110Q6g("live_harmony_prefetch_gift_assets_id_list", Reflection.getOrCreateKotlinClass(List.class), "预请求AssetModel", "wanghaodong.321"));
        UltraSettingsManager.LIZIZ("live_harmony_sync_all_assets", new C669110Q6g("live_harmony_sync_all_assets", Reflection.getOrCreateKotlinClass(cls), "预请求AssetModel", "wanghaodong.321"));
        UltraSettingsManager.LIZIZ("send_gift_notfans_dialog_isopen", new C669110Q6g("send_gift_notfans_dialog_isopen", Reflection.getOrCreateKotlinClass(cls), "粉丝团礼物时非粉丝团成员是否弹起引导加团弹窗", "yaozu"));
        UltraSettingsManager.LIZIZ("live_send_lynx_red_envelope_url", new C669110Q6g("live_send_lynx_red_envelope_url", Reflection.getOrCreateKotlinClass(String.class), "发红包页面迁移lynx Schema", "Fengguangyuan"));
        UltraSettingsManager.LIZIZ("live_gift_harmony_enable_prop", new C669110Q6g("live_gift_harmony_enable_prop", Reflection.getOrCreateKotlinClass(cls), "鸿蒙礼物支持道具", "yaozu"));
        UltraSettingsManager.LIZIZ("gift_core_interface_request_param_validation_check_list", new C669110Q6g("gift_core_interface_request_param_validation_check_list", Reflection.getOrCreateKotlinClass(Map.class), "礼物核心接口请求参数校验列表，关闭功能下发空列表即可", "taojiayi"));
        UltraSettingsManager.LIZIZ("live_gift_harmony_big_gift_dialog", new C669110Q6g("live_gift_harmony_big_gift_dialog", Reflection.getOrCreateKotlinClass(String.class), "鸿蒙大礼物连送弹窗", "taojiayi"));
        UltraSettingsManager.LIZIZ("harmony_enable_gift_combo_new_style", new C669110Q6g("harmony_enable_gift_combo_new_style", Reflection.getOrCreateKotlinClass(cls), "鸿蒙是否使用新连送样式", "taojiayi"));
    }
}
