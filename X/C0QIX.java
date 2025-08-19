package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0QIX, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QIX {
    public static void LIZ() {
        ConcurrentHashMap<String, C669110Q6g> concurrentHashMap = UltraSettingsManager.LIZ;
        Class cls = Boolean.TYPE;
        UltraSettingsManager.LIZIZ("aiolink_call_js_on_computation_thread", new C669110Q6g("aiolink_call_js_on_computation_thread", Reflection.getOrCreateKotlinClass(cls), "AioLink JS调用切子线程", ""));
        UltraSettingsManager.LIZIZ("live_service_center_reuse", new C669110Q6g("live_service_center_reuse", Reflection.getOrCreateKotlinClass(cls), "上下滑中枢复用", ""));
        UltraSettingsManager.LIZIZ("live_service_center_aiolink_async", new C669110Q6g("live_service_center_aiolink_async", Reflection.getOrCreateKotlinClass(cls), "通信切子线程", ""));
        UltraSettingsManager.LIZIZ("live_redpacket_service_lazy_load", new C669110Q6g("live_redpacket_service_lazy_load", Reflection.getOrCreateKotlinClass(cls), "红包服务懒加载", ""));
        UltraSettingsManager.LIZIZ("aiolink_worker_thread_white_list", new C669110Q6g("aiolink_worker_thread_white_list", Reflection.getOrCreateKotlinClass(List.class), "aioLink 子线程执行白名单", ""));
        UltraSettingsManager.LIZIZ("revenue_hybrid_card_mem_leak_setting", new C669110Q6g("revenue_hybrid_card_mem_leak_setting", Reflection.getOrCreateKotlinClass(cls), "hybridDialog泄漏开关", "lifengji"));
        UltraSettingsManager.LIZIZ("revenue_network_request_backpressure_config", new C669110Q6g("revenue_network_request_backpressure_config", Reflection.getOrCreateKotlinClass(C0QF7.class), "营收网络请求背压错误配置", "lifengji"));
        UltraSettingsManager.LIZIZ("revenue_service_center_exit_timeout", new C669110Q6g("revenue_service_center_exit_timeout", Reflection.getOrCreateKotlinClass(Long.TYPE), "服务中枢强制退出等待时长", ""));
        UltraSettingsManager.LIZIZ("revenue_service_center_schema", new C669110Q6g("revenue_service_center_schema", Reflection.getOrCreateKotlinClass(String.class), "服务中枢 schema", "lifengji"));
        UltraSettingsManager.LIZIZ("revenue_service_urls", new C669110Q6g("revenue_service_urls", Reflection.getOrCreateKotlinClass(List.class), "服务js url", ""));
    }
}
