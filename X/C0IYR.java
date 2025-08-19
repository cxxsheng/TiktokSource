package X;

import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncData;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService;
import com.bytedance.sync.SyncSDK;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IYR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IYR implements BdpHostSyncService {
    public final CopyOnWriteArrayList<Function1<BdpHostSyncData, Unit>> a = new CopyOnWriteArrayList<>();
    public volatile Map<String, String> b = MapsKt__MapsKt.emptyMap();

    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService
    public final void subscribeTopic(String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService
    public final void unSubscribeTopic(String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService
    public final Map<String, String> getCommonParams() {
        return this.b;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService
    public final void registerListener(Function1<? super BdpHostSyncData, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.addIfAbsent(listener);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService
    public final void unregisterListener(Function1<? super BdpHostSyncData, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.remove(listener);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService
    public final void updateCommonParams(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.b = params;
        SyncSDK.trySyncDataFromServer();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService
    public final void handleByteSyncData(BdpHostSyncData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<Function1<BdpHostSyncData, Unit>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().invoke(data);
        }
    }
}
