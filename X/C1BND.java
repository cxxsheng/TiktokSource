package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.gateway.DefaultTabGatewayStrategy;
import com.ss.android.ugc.aweme.gateway.ITabGatewayStrategy;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BND, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BND implements ITabGatewayStrategy {
    public static final C1BND LIZIZ = new C1BND();
    public final /* synthetic */ ITabGatewayStrategy LIZ;

    @Override // com.ss.android.ugc.aweme.gateway.ITabGatewayStrategy
    public final boolean LIZ(TabRouteConfig tabRouteConfig, String tabId, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabRouteConfig, "tabRouteConfig");
        return this.LIZ.LIZ(tabRouteConfig, tabId, z);
    }

    public C1BND() {
        ITabGatewayStrategy iTabGatewayStrategyLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITabGatewayStrategy.class, false);
        if (serviceFromMap != null) {
            iTabGatewayStrategyLIZIZ = (ITabGatewayStrategy) serviceFromMap;
        } else {
            iTabGatewayStrategyLIZIZ = DefaultTabGatewayStrategy.LIZIZ();
        }
        this.LIZ = iTabGatewayStrategyLIZIZ;
    }
}
