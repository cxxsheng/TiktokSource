package X;

import com.bytedance.libcore.perfconfig.ScalpelPerfConfigItem;
import com.bytedance.libcore.perfconfig.ScalpelPerfDataConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jAU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274750jAU {
    public static final ScalpelPerfConfigItem LIZ = new ScalpelPerfConfigItem(Long.MAX_VALUE, Long.MAX_VALUE);

    public static final void LIZ(ScalpelPerfDataConfig scalpelPerfDataConfig, ScalpelPerfDataConfig config) {
        Intrinsics.checkNotNullParameter(scalpelPerfDataConfig, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        scalpelPerfDataConfig.setMainThreadConfig(new ScalpelPerfConfigItem(config.getMainThreadConfig().getMinWallTime(), config.getMainThreadConfig().getMinCpuTime()));
        scalpelPerfDataConfig.setSubThreadConfig(new ScalpelPerfConfigItem(config.getSubThreadConfig().getMinWallTime(), config.getSubThreadConfig().getMinCpuTime()));
        scalpelPerfDataConfig.setExtra(config.getExtra());
    }
}
