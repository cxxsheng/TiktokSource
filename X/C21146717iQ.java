package X;

import com.bytedance.android.live.ai.api.model.RechargeCacheConfig;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17iQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21146717iQ {
    public static void LIZ() {
        ConcurrentHashMap<String, C669110Q6g> concurrentHashMap = UltraSettingsManager.LIZ;
        UltraSettingsManager.LIZIZ("cash_exchange_frequency_config", new C669110Q6g("cash_exchange_frequency_config", Reflection.getOrCreateKotlinClass(C21147117iU.class), "收益换钻石提示弹窗的配置，包括开关、频控(d)", "zengjie"));
        Class cls = Integer.TYPE;
        UltraSettingsManager.LIZIZ("live_exchange_dialog_frequency", new C669110Q6g("live_exchange_dialog_frequency", Reflection.getOrCreateKotlinClass(cls), "余额不足收益换钻石提示弹窗的频率优化", "daiqing.dq"));
        Class cls2 = Boolean.TYPE;
        UltraSettingsManager.LIZIZ("live_base_popup_manager_enable", new C669110Q6g("live_base_popup_manager_enable", Reflection.getOrCreateKotlinClass(cls2), "直播间气泡统一管理开关", "zengjie"));
        UltraSettingsManager.LIZIZ("live_wallet_info_request_time", new C669110Q6g("live_wallet_info_request_time", Reflection.getOrCreateKotlinClass(cls), "进房时，wallet/info接口请求的时间间隔，单位是分钟", "zengjie"));
        UltraSettingsManager.LIZIZ("live_lynx_exchange_dialog", new C669110Q6g("live_lynx_exchange_dialog", Reflection.getOrCreateKotlinClass(String.class), "lynx收益兑换面板", "zengjie"));
        UltraSettingsManager.LIZIZ("live_exchange_reason_map", new C669110Q6g("live_exchange_reason_map", Reflection.getOrCreateKotlinClass(Map.class), "doulite送礼余额不足兑换弹窗埋点gift_source转exchange_reason映射", "sunshichang"));
        UltraSettingsManager.LIZIZ("charge_protocol", new C669110Q6g("charge_protocol", Reflection.getOrCreateKotlinClass(String.class), "充值协议", "zengjie"));
        UltraSettingsManager.LIZIZ("live_purchase_safe_remind_schema", new C669110Q6g("live_purchase_safe_remind_schema", Reflection.getOrCreateKotlinClass(String.class), "充值协议", "sunshichang"));
        UltraSettingsManager.LIZIZ("live_incentives_experiment_enable", new C669110Q6g("live_incentives_experiment_enable", Reflection.getOrCreateKotlinClass(cls2), "直播激励屏蔽实验开关", "zengjie"));
        UltraSettingsManager.LIZIZ("live_lynx_exchange_dialog_shortcut", new C669110Q6g("live_lynx_exchange_dialog_shortcut", Reflection.getOrCreateKotlinClass(String.class), "快捷兑换迁移lynx收益兑换面板", "zengjie"));
        UltraSettingsManager.LIZIZ("live_recharge_panel_use_cache_data", new C669110Q6g("live_recharge_panel_use_cache_data", Reflection.getOrCreateKotlinClass(RechargeCacheConfig.class), "充值面板套餐缓存实验", "huangguoxiao"));
        UltraSettingsManager.LIZIZ("live_balance_cache_update", new C669110Q6g("live_balance_cache_update", Reflection.getOrCreateKotlinClass(C1427620n93.class), "前端充值链路优化-客户端钱包余额更新实验", "huangguoxiao"));
        UltraSettingsManager.LIZIZ("live_user_change_sync_disable", new C669110Q6g("live_user_change_sync_disable", Reflection.getOrCreateKotlinClass(cls2), "禁用直播间外切换登录态刷新余额缓存", "huangguoxiao"));
        UltraSettingsManager.LIZIZ("live_exchange_diamond_process_optimization", new C669110Q6g("live_exchange_diamond_process_optimization", Reflection.getOrCreateKotlinClass(C21185317oe.class), "doulite的兑换钻石流程优化", "sunshichang"));
        UltraSettingsManager.LIZIZ("live_open_treasure_box_schema", new C669110Q6g("live_open_treasure_box_schema", Reflection.getOrCreateKotlinClass(String.class), "宝箱toolbar打开宝石任务面板", "daiqing.dq"));
        UltraSettingsManager.LIZIZ("live_exchange_count_down_time_request_enable", new C669110Q6g("live_exchange_count_down_time_request_enable", Reflection.getOrCreateKotlinClass(cls2), "开关打开，进房会请求task_center/entrance接口，启动本地看播倒计时服务，用于礼物面板打开时，激励宝箱banner倒计时使用", "sunshichang"));
        UltraSettingsManager.LIZIZ("live_open_exchange_intro_schema", new C669110Q6g("live_open_exchange_intro_schema", Reflection.getOrCreateKotlinClass(String.class), "收益组合支付规则弹窗", "daiqing.dq"));
        UltraSettingsManager.LIZIZ("live_open_exchange_intro_scheme_tax_saving", new C669110Q6g("live_open_exchange_intro_scheme_tax_saving", Reflection.getOrCreateKotlinClass(String.class), "收益兑换命中节税链路时的规则弹窗", "zhouxinli"));
        UltraSettingsManager.LIZIZ("live_check_iac_financial_visable", new C669110Q6g("live_check_iac_financial_visable", Reflection.getOrCreateKotlinClass(cls2), "check 财经能力开关", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_recharge_banner_use_annix", new C669110Q6g("live_recharge_banner_use_annix", Reflection.getOrCreateKotlinClass(cls2), "充值banner使用anniex", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_recharge_banner_use_cache", new C669110Q6g("live_recharge_banner_use_cache", Reflection.getOrCreateKotlinClass(cls2), "充值banner增加缓存", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_recharge_google_iap_config", new C669110Q6g("live_recharge_google_iap_config", Reflection.getOrCreateKotlinClass(C965490b7g.class), "充值支持iap", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_recharge_trace_config", new C669110Q6g("live_recharge_trace_config", Reflection.getOrCreateKotlinClass(C21066117Pc.class), "充值全链路trace", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_custom_recharge_dynamic_config", new C669110Q6g("live_custom_recharge_dynamic_config", Reflection.getOrCreateKotlinClass(C21147717ia.class), "自定义充值面板动态化配置", "liuliang.22, zhouxinli"));
        UltraSettingsManager.LIZIZ("live_wallet_log_use_event_tracker_switch", new C669110Q6g("live_wallet_log_use_event_tracker_switch", Reflection.getOrCreateKotlinClass(cls2), "wallet log 使用 event tracker 上报开关", "liuliang"));
        Class cls3 = Long.TYPE;
        UltraSettingsManager.LIZIZ("live_recharge_one_step_preload_config", new C669110Q6g("live_recharge_one_step_preload_config", Reflection.getOrCreateKotlinClass(cls3), "一步提单接口预加载配置", "liuliang.22"));
        UltraSettingsManager.LIZIZ("live_recharge_panel_pad_ui_fix", new C669110Q6g("live_recharge_panel_pad_ui_fix", Reflection.getOrCreateKotlinClass(cls2), "充值面板 PAD UI 问题修复开关", "liuliang.22"));
        UltraSettingsManager.LIZIZ("live_recharge_panel_one_step_loading_block", new C669110Q6g("live_recharge_panel_one_step_loading_block", Reflection.getOrCreateKotlinClass(cls2), "一步提单预咨询 loading 是否屏蔽用户操作", "liuliang.22"));
        UltraSettingsManager.LIZIZ("livesdk_clientAI_preorder_enable", new C669110Q6g("livesdk_clientAI_preorder_enable", Reflection.getOrCreateKotlinClass(cls2), "充值端智能预下单", "liuliang.22"));
        UltraSettingsManager.LIZIZ("live_recharge_panel_setting_config", new C669110Q6g("live_recharge_panel_setting_config", Reflection.getOrCreateKotlinClass(C21147017iT.class), "充值面板右上角设置入口配置", "liuliang.22"));
        UltraSettingsManager.LIZIZ("live_recharge_panel_background_opt", new C669110Q6g("live_recharge_panel_background_opt", Reflection.getOrCreateKotlinClass(cls2), "充值体验优化-充值面板背景透明", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_withdraw_identify_v3", new C669110Q6g("live_withdraw_identify_v3", Reflection.getOrCreateKotlinClass(cls2), "是否启用实名3.0的开关", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("multiple_cert_deal", new C669110Q6g("multiple_cert_deal", Reflection.getOrCreateKotlinClass(C1435000nKx.class), "实名认证配置", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("douyin_certification_url", new C669110Q6g("douyin_certification_url", Reflection.getOrCreateKotlinClass(String.class), "实名认证链接", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("diamond_buy_use_revenue_network_api", new C669110Q6g("diamond_buy_use_revenue_network_api", Reflection.getOrCreateKotlinClass(cls2), "下单接口切换营收网络基建", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_incentive_balance_update_rate_limit", new C669110Q6g("live_incentive_balance_update_rate_limit", Reflection.getOrCreateKotlinClass(cls3), "抖音激励余额更新间隔频控（秒）", "zhouxinli"));
        UltraSettingsManager.LIZIZ("live_incentive_income_exchange_ui_style", new C669110Q6g("live_incentive_income_exchange_ui_style", Reflection.getOrCreateKotlinClass(cls), "抖音余额不足兑换界面的类型：0=对照组，1=兑换弹窗，2=兑换面板", "zhouxinli"));
        UltraSettingsManager.LIZIZ("live_incentive_income_exchange_panel_scheme", new C669110Q6g("live_incentive_income_exchange_panel_scheme", Reflection.getOrCreateKotlinClass(String.class), "抖音余额不足兑换面板的 URI", "zhouxinli"));
        UltraSettingsManager.LIZIZ("live_incentive_income_exchange_tax_saving", new C669110Q6g("live_incentive_income_exchange_tax_saving", Reflection.getOrCreateKotlinClass(cls), "抖音 lite 收益兑换节税新流程", "zhouxinli"));
        UltraSettingsManager.LIZIZ("live_show_income_exchange_reminder", new C669110Q6g("live_show_income_exchange_reminder", Reflection.getOrCreateKotlinClass(cls2), "换钻石兑换提醒优化开关", "zengjie"));
        UltraSettingsManager.LIZIZ("auto_exchange_switch_on_server", new C669110Q6g("auto_exchange_switch_on_server", Reflection.getOrCreateKotlinClass(cls2), "收益自动换钻石开关迁移服务端", "zengjie.ok"));
        UltraSettingsManager.LIZIZ("live_cash_exchange_enable", new C669110Q6g("live_cash_exchange_enable", Reflection.getOrCreateKotlinClass(cls2), "现金收益兑换钻石", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_flame_redeem_enable", new C669110Q6g("live_flame_redeem_enable", Reflection.getOrCreateKotlinClass(cls2), "火山火苗收益兑换钻石", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_wallet_open_cj_counter_opt", new C669110Q6g("live_wallet_open_cj_counter_opt", Reflection.getOrCreateKotlinClass(C19911212od.class), "收银台体验优化配置", "zengjie"));
        UltraSettingsManager.LIZIZ("live_recharge_recommend_dialog_url", new C669110Q6g("live_recharge_recommend_dialog_url", Reflection.getOrCreateKotlinClass(String.class), "充值推荐面板url", "zengjie"));
        UltraSettingsManager.LIZIZ("h5_dialog_exchange", new C669110Q6g("h5_dialog_exchange", Reflection.getOrCreateKotlinClass(String.class), "充值面板兑换钻石弹窗", "zengjie"));
        UltraSettingsManager.LIZIZ("live_disable_old_container_recharge", new C669110Q6g("live_disable_old_container_recharge", Reflection.getOrCreateKotlinClass(cls2), "收益兑换是否下线直播老容器", "zengjie"));
        UltraSettingsManager.LIZIZ("live_recharge_panel_adapt_fold_screen", new C669110Q6g("live_recharge_panel_adapt_fold_screen", Reflection.getOrCreateKotlinClass(cls2), "充值面板适配折叠屏", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_diamond_notice_config", new C669110Q6g("live_diamond_notice_config", Reflection.getOrCreateKotlinClass(C21103017bN.class), "充值面板消费提示", "huangguoxiao"));
        UltraSettingsManager.LIZIZ("live_coupon_list_schema", new C669110Q6g("live_coupon_list_schema", Reflection.getOrCreateKotlinClass(String.class), "充值面板优惠券列表页面", "zhangjiahao"));
        UltraSettingsManager.LIZIZ("live_recharge_fail_server_exception_code_list", new C669110Q6g("live_recharge_fail_server_exception_code_list", Reflection.getOrCreateKotlinClass(List.class), "充值面板接口报错使用server prompt code", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_recharge_security_confirm_retry_behavior", new C669110Q6g("live_recharge_security_confirm_retry_behavior", Reflection.getOrCreateKotlinClass(cls), "用户确认充值安全提示后，重试充值时使用的行为", "zhouxinli"));
        UltraSettingsManager.LIZIZ("live_recharge_dynamic_config", new C669110Q6g("live_recharge_dynamic_config", Reflection.getOrCreateKotlinClass(InterfaceC21147217iV.class), "充值面板动态化配置", "liuliang.22, zhouxinli"));
        UltraSettingsManager.LIZIZ("live_recharge_pk_msg_notice_time", new C669110Q6g("live_recharge_pk_msg_notice_time", Reflection.getOrCreateKotlinClass(cls3), "pk免密支付消息通延迟随机数", "sunshichang"));
        UltraSettingsManager.LIZIZ("live_recharge_pk_msg_notice_switch", new C669110Q6g("live_recharge_pk_msg_notice_switch", Reflection.getOrCreateKotlinClass(cls2), "pk免密支付消息通知开关", "sunshichang"));
        UltraSettingsManager.LIZIZ("live_recharge_pk_msg_left_time", new C669110Q6g("live_recharge_pk_msg_left_time", Reflection.getOrCreateKotlinClass(cls3), "pk免密支付触发倒计时", "sunshichang"));
        UltraSettingsManager.LIZIZ("live_recharge_pk_diamond_limit", new C669110Q6g("live_recharge_pk_diamond_limit", Reflection.getOrCreateKotlinClass(cls3), "pk免密支付最低充值钻石数量", "sunshichang"));
        UltraSettingsManager.LIZIZ("live_recharge_pk_no_password_switch", new C669110Q6g("live_recharge_pk_no_password_switch", Reflection.getOrCreateKotlinClass(cls2), "是否开启免密支付功能", "sunshichang"));
        UltraSettingsManager.LIZIZ("live_recharge_pk_diamond_upper_limit", new C669110Q6g("live_recharge_pk_diamond_upper_limit", Reflection.getOrCreateKotlinClass(cls3), "免密支付单笔充值上限，单位：钻石", "sunshichang"));
        UltraSettingsManager.LIZIZ("live_recharge_pk_auto_send_gift_new", new C669110Q6g("live_recharge_pk_auto_send_gift_new", Reflection.getOrCreateKotlinClass(cls2), "PK免密支付后自动送出礼物，使用SendGiftParamsNew", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_recharge_fansclub_no_password_config", new C669110Q6g("live_recharge_fansclub_no_password_config", Reflection.getOrCreateKotlinClass(InterfaceC21147417iX.class), "粉丝团免密支付实验，直接支付/支付并加团", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_recharge_support_one_step_pay", new C669110Q6g("live_recharge_support_one_step_pay", Reflection.getOrCreateKotlinClass(cls2), "抖极抖火一步提单配置", "liuliang"));
        UltraSettingsManager.LIZIZ("live_recharge_api_checker_enable", new C669110Q6g("live_recharge_api_checker_enable", Reflection.getOrCreateKotlinClass(cls2), "充值相关接口参数校验", "gaoshiqi"));
        UltraSettingsManager.LIZIZ("live_custom_recharge_one_step_config", new C669110Q6g("live_custom_recharge_one_step_config", Reflection.getOrCreateKotlinClass(InterfaceC21152717jO.class), "自定义充值一步提单配置", "liuliang.22"));
        UltraSettingsManager.LIZIZ("live_recharge_pk_no_passwd_mock", new C669110Q6g("live_recharge_pk_no_passwd_mock", Reflection.getOrCreateKotlinClass(cls2), "mock 充值面板 pk 免密场景", "liuliang.22"));
        UltraSettingsManager.LIZIZ("live_dylite_coupon_without_combined_pay_new", new C669110Q6g("live_dylite_coupon_without_combined_pay_new", Reflection.getOrCreateKotlinClass(cls2), "抖极充值面板有优惠券情况不展示组合支付开关", "liuliang.22"));
    }
}
