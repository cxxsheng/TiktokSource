package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0sIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1625480sIB {
    public static final Map<String, String> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put("card_context_init", "卡片管控框架资源初始化");
        linkedHashMap.put("card_context_release", "卡片管控框架资源释放");
        linkedHashMap.put("card_manager_intercept_show_card", "卡片展示请求被拦截");
        linkedHashMap.put("card_manager_request_show_card", "卡片请求展示");
        linkedHashMap.put("card_manager_intercept_dismiss_card", "卡片销毁请求被拦截");
        linkedHashMap.put("card_manager_request_dismiss_card", "卡片请求销毁");
        linkedHashMap.put("card_action_scheduler_execute", "卡片操作任务调度开始执行");
        linkedHashMap.put("card_action_scheduler_fail_by_null_card", "卡片操作任务调度失败");
        linkedHashMap.put("show_debounce_ps_intercept", "重复展示卡片操作");
        linkedHashMap.put("dismiss_debounce_ps_intercept", "重复销毁卡片操作");
        linkedHashMap.put("suspend_debounce_ps_intercept", "重复挂起卡片操作");
        linkedHashMap.put("card_show_action_interrupt", "卡片展示流程被中断");
        linkedHashMap.put("card_dismiss_action_interrupt", "卡片销毁流程被中断");
        linkedHashMap.put("card_hide_action_interrupt", "卡片隐藏流程被中断");
        linkedHashMap.put("card_wait_action_interrupt", "卡片挂起流程被中断");
        linkedHashMap.put("card_processor_handle_fail", "卡片处理流程流转失败");
        linkedHashMap.put("card_show_action_start", "开始执行卡片展示流程");
        linkedHashMap.put("card_dismiss_action_start", "开始执行卡片销毁流程");
        linkedHashMap.put("card_hide_action_start", "开始执行卡片隐藏流程");
        linkedHashMap.put("card_wait_action_start", "开始执行卡片挂起流程");
        linkedHashMap.put("intercept_show_ps_count_limit", "卡片展示前被拦截，达到栈溢出阈值");
        linkedHashMap.put("intercept_show_ps_condition_unsatisfied", "卡片展示前被拦截，业务条件不满足");
        linkedHashMap.put("intercept_show_ps_error", "卡片展示前被拦截，拦截策略的rx执行error");
        linkedHashMap.put("intercept_show_ps_intercept", "卡片展示前被业务策略拦截了");
        linkedHashMap.put("pk_ps_loser_ondefeat_result_unknown", "被击败的卡片没有匹配的策略执行后续逻辑");
        linkedHashMap.put("pk_ps_give_up_showing", "pk失败，放弃展示");
        linkedHashMap.put("pk_ps_wait_with_time_out", "pk失败，挂起等待下次展示");
        linkedHashMap.put("pk_ps_result_unknown", "pk失败，没有匹配的策略执行后续逻辑");
        linkedHashMap.put("attach_container_ps_fail_by_null_container", "加载卡片内容失败，管控容器未准备");
        linkedHashMap.put("card_container_load", "卡片管控容器加载卡片内容完毕");
        linkedHashMap.put("card_container_loaded", "卡片内容已经加载过了，可以直接展示");
        linkedHashMap.put("hide_card_ps_fail_by_null_container", "隐藏卡片内容失败，管控容器未准备");
        linkedHashMap.put("transition_anim_ps_fail_by_null_container", "卡片进出场动画执行失败，管控容器未准备");
        linkedHashMap.put("detach_container_ps_fail_by_null_container", "卸载卡片内容失败，管控容器未准备");
        linkedHashMap.put("log_card_records_ps_process", "打印卡片列表");
        linkedHashMap.put("notify_card_show_process", "通知挂起卡片继续展示");
        linkedHashMap.put("mark_end_ps_action_end", "处理卡片流程结束");
        linkedHashMap.put("card_ability_lifecycle_show", "卡片内容展示，回调onShow");
        linkedHashMap.put("card_ability_lifecycle_hide", "卡片内容隐藏，回调onHide");
        linkedHashMap.put("card_ability_lifecycle_error", "卡片生命周期流转失败");
        linkedHashMap.put("card_ability_impl_null", "卡片能力提供者为空");
        linkedHashMap.put("card_context_get_null", "获取卡片上下文失败");
    }
}
