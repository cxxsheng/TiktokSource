package X;

import com.bytedance.kmp.performance.IKPerformanceConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0FA7, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FA7 {
    public static final C0FA6 LIZ = new C0FA6(true, true);

    public static C0FA6 LIZ() {
        C0FA6 config;
        IKPerformanceConfig iKPerformanceConfig = (IKPerformanceConfig) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKPerformanceConfig.class));
        if (iKPerformanceConfig == null || (config = iKPerformanceConfig.getConfig()) == null) {
            config = LIZ;
        }
        Intrinsics.checkNotNullParameter(config, "config");
        return config;
    }
}
