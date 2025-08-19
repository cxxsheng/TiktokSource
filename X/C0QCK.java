package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0QCK, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QCK {
    public static void LIZ() {
        ConcurrentHashMap<String, C669110Q6g> concurrentHashMap = UltraSettingsManager.LIZ;
        Class cls = Boolean.TYPE;
        UltraSettingsManager.LIZIZ("link_kmp_widget_fix_pure", new C669110Q6g("link_kmp_widget_fix_pure", Reflection.getOrCreateKotlinClass(cls), "KMP加载修复方案纯净版", ""));
        UltraSettingsManager.LIZIZ("link_kmp_widget_fix_leak", new C669110Q6g("link_kmp_widget_fix_leak", Reflection.getOrCreateKotlinClass(cls), "KMP widget泄漏修改", ""));
    }
}
