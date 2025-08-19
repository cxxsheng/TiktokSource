package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BNC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BNC {
    public static final Map<String, TabRouteConfig> LIZ = new LinkedHashMap();

    public static boolean LIZ(Bundle bundle, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return LIZIZ(tabId, C1BQP.LJII(bundle));
    }

    public static boolean LIZIZ(String tabId, TabRouteConfig tabRouteConfig) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabRouteConfig, "tabRouteConfig");
        boolean zLIZ = C1BND.LIZIZ.LIZ(tabRouteConfig, tabId, true);
        C1BN2 c1bn2 = C1BN2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkRouteAndSaveParams canRouteToTab: result=");
        sb.append(zLIZ);
        sb.append(", tabId=");
        sb.append(tabId);
        c1bn2.LIZLLL("TabGatewayManager", StringBuilderCache.release(sb));
        if (zLIZ) {
            LIZ.put(tabId, tabRouteConfig);
        }
        return zLIZ;
    }

    public static boolean LIZJ(String tabId, TabRouteConfig tabRouteConfig) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabRouteConfig, "tabRouteConfig");
        boolean zLIZ = C1BND.LIZIZ.LIZ(tabRouteConfig, tabId, false);
        C1BN2 c1bn2 = C1BN2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkRouteParams: result=");
        sb.append(zLIZ);
        sb.append(", tabId=");
        sb.append(tabId);
        c1bn2.LIZLLL("TabGatewayManager", StringBuilderCache.release(sb));
        return zLIZ;
    }
}
