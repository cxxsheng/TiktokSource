package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17NP, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17NP {
    public static void LIZ() {
        ConcurrentHashMap<String, C669110Q6g> concurrentHashMap = UltraSettingsManager.LIZ;
        UltraSettingsManager.LIZIZ("livesdk_share_view_min_service_center_version", new C669110Q6g("livesdk_share_view_min_service_center_version", Reflection.getOrCreateKotlinClass(String.class), "支持ShareView的服务中枢的最低版本", "dangyingkai"));
        Class cls = Boolean.TYPE;
        UltraSettingsManager.LIZIZ("livesdk_share_view_trigger_service_center_load", new C669110Q6g("livesdk_share_view_trigger_service_center_load", Reflection.getOrCreateKotlinClass(cls), "ShareView是否会触发服务中枢的加载，即跳过服务中枢的延迟加载", "dangyingkai"));
        UltraSettingsManager.LIZIZ("livesdk_share_view_sharer_schema", new C669110Q6g("livesdk_share_view_sharer_schema", Reflection.getOrCreateKotlinClass(String.class), "独立运行的Sharer schema", "dangyingkai"));
        UltraSettingsManager.LIZIZ("livesdk_share_view_enable_standalone", new C669110Q6g("livesdk_share_view_enable_standalone", Reflection.getOrCreateKotlinClass(cls), "是否允许独立运行的Sharer", "dangyingkai"));
        UltraSettingsManager.LIZIZ("livesdk_share_view_force_enable_standalone", new C669110Q6g("livesdk_share_view_force_enable_standalone", Reflection.getOrCreateKotlinClass(cls), "强制使用独立运行的Sharer", "dangyingkai"));
        UltraSettingsManager.LIZIZ("aioLink_message_deserialize_double_switch", new C669110Q6g("aioLink_message_deserialize_double_switch", Reflection.getOrCreateKotlinClass(cls), "aiolink修复解析数字类型为double的开关", "lifengji"));
    }
}
