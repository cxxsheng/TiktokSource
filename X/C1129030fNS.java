package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fNS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129030fNS {
    public static final Map<String, InterfaceC1129060fNV> LIZ = new LinkedHashMap();

    public static void LIZIZ(AbstractC1127610fLA floatLayerConfig) {
        Intrinsics.checkNotNullParameter(floatLayerConfig, "floatLayerConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerFloatConfig +");
        sb.append(floatLayerConfig.getName());
        C1102220egD.LIZJ("FloatLayerConfigManager", StringBuilderCache.release(sb));
        Map<String, InterfaceC1129060fNV> map = LIZ;
        floatLayerConfig.getType();
        map.put(LIZ("pendant", floatLayerConfig.getName()), floatLayerConfig);
    }

    public static String LIZ(String floatType, String floatName) {
        Intrinsics.checkNotNullParameter(floatType, "floatType");
        Intrinsics.checkNotNullParameter(floatName, "floatName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(floatType);
        sb.append('_');
        sb.append(floatName);
        return StringBuilderCache.release(sb);
    }
}
