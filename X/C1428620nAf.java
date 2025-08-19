package X;

import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.BaseObservableState;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428620nAf extends BaseObservableState<IRoom> implements Observer<KVData> {
    public final DataCenter e;

    @Override // X.AbstractC1428660nAj
    public final InterfaceC1428390nAI LJ() {
        return IStateObservingService.ObservableState.CurrentRoom.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseObservableState
    public final void LJIIIZ() {
        this.e.removeObserver(this);
    }

    @Override // X.AbstractC1428660nAj
    public final Object LIZIZ() {
        Object obj = this.e.get("data_room", (String) null);
        if (obj == null) {
            return ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        }
        return obj;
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
        LJIIIIZZ(data);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1428620nAf(DataCenter dataCenter) {
        super(false);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.e = dataCenter;
        dataCenter.observeForever("data_room", this);
    }
}
