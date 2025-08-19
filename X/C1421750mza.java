package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.livehybrid.middleware.api.LiveHybridMethodLiveHybridMiddlewareProvider;
import com.bytedance.android.livesdk.livehybrid.middleware.api.LiveHybridMethodSoloKtvProvider;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421750mza extends AbstractC1421770mzc {
    public static final C1421750mza a = new C1421750mza();
    public static final List<AbstractC1421770mzc> b = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1421770mzc[]{ServiceManager.getService(LiveHybridMethodLiveHybridMiddlewareProvider.class), ServiceManager.getService(LiveHybridMethodSoloKtvProvider.class)});

    @Override // X.AbstractC1421770mzc
    public final void provideStatefulMethods(Map<String, BaseStatefulMethod.Provider> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        for (AbstractC1421770mzc abstractC1421770mzc : b) {
            if (abstractC1421770mzc != null) {
                abstractC1421770mzc.provideStatefulMethods(map);
            }
        }
    }
}
