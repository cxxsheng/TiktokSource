package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0sr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647140sr7 {
    public static void LIZ() {
        ConcurrentHashMap<String, C669110Q6g> concurrentHashMap = UltraSettingsManager.LIZ;
        Class cls = Boolean.TYPE;
        UltraSettingsManager.LIZIZ("enable_initial_props_setting_cache", new C669110Q6g("enable_initial_props_setting_cache", Reflection.getOrCreateKotlinClass(cls), "InitialProps读取setting缓存开关", ""));
        UltraSettingsManager.LIZIZ("revenue_text_piece_parse_opt", new C669110Q6g("revenue_text_piece_parse_opt", Reflection.getOrCreateKotlinClass(cls), "营收的富文本解析耗时优化", ""));
    }
}
