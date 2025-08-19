package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0yJN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class CallableC1856860yJN<V> implements Callable {
    public static final CallableC1856860yJN<V> a = new CallableC1856860yJN<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        IMLog2.LJIIJ(IMModuleTag.INIT, "start init UserActiveStatusManager", null);
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        UserActiveStatusManager.LJJIJ("initEnvironment", true, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager$initEnvironment$1$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        });
        return Unit.INSTANCE;
    }
}
