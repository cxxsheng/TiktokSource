package X;

import com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428610nAe extends BaseDataObsProvider<Room> implements Observer<KVData> {
    public final DataCenter b;

    @Override // com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider, com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final String key() {
        return IStateObservingService.ObservableState.CurrentRoom.LIZIZ.getKeyString();
    }

    @Override // X.InterfaceC1428420nAL
    public final void onRelease() {
        this.b.removeObserver(this);
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final Object LIZJ() {
        Object obj = this.b.get("data_room", (String) null);
        if (obj == null) {
            return ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        }
        return obj;
    }

    public C1428610nAe(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        dataCenter.observeForever("data_room", this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Object data;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            data = kVData.getData();
        } else {
            data = null;
        }
        LJII(data);
    }
}
