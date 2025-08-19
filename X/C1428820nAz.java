package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* renamed from: X.0nAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428820nAz extends BaseDataObsProvider<JsonObject> {
    public final List<Disposable> b;

    @Override // com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider, com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final String key() {
        return IStateObservingService.ObservableState.CurrentLiveMultiTabInfo.INSTANCE.getKeyString();
    }

    @Override // X.InterfaceC1428420nAL
    public final void onRelease() {
        Iterator it = CollectionsKt___CollectionsKt.toList(this.b).iterator();
        while (it.hasNext()) {
            ((Disposable) it.next()).dispose();
        }
        ((ArrayList) this.b).clear();
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final Object LIZJ() {
        JsonObject jsonObject;
        JsonObject jsonObject2;
        JsonElement jsonObject3;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162704Zy<JsonObject> interfaceC1162704ZyVl1;
        InterfaceC1162704Zy<JsonObject> interfaceC1162704ZyXl1;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1162704ZyXl1 = roomContextLIZLLL.xl1()) == null || (jsonObject = interfaceC1162704ZyXl1.getValue()) == null) {
            jsonObject = new JsonObject();
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 == null || (interfaceC1162704ZyVl1 = roomContextLIZLLL2.vl1()) == null || (jsonObject2 = interfaceC1162704ZyVl1.getValue()) == null) {
            jsonObject2 = new JsonObject();
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL3.b7.LIZ(roomContextLIZLLL3, MiddlewareRoomContext.z8[229])) == null || (jsonObject3 = (JsonElement) interfaceC1162304Zu.getValue()) == null) {
            jsonObject3 = new JsonObject();
        }
        JsonObject jsonObject4 = new JsonObject();
        jsonObject4.add("matchInfo", jsonObject);
        jsonObject4.add("tabInfo", jsonObject2);
        jsonObject4.add("lastMatchInfo", jsonObject3);
        return jsonObject4;
    }

    public C1428820nAz() {
        InterfaceC1162704Zy<JsonObject> interfaceC1162704ZyVl1;
        Observable<AbstractC1443570nYm<JsonObject>> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<JsonObject> interfaceC1162704ZyXl1;
        Observable<AbstractC1443570nYm<JsonObject>> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162704Zy<JsonObject> interfaceC1162704ZyXl12;
        Observable<AbstractC1443570nYm<JsonObject>> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyXl12 = roomContextLIZLLL.xl1()) != null && (observableOnValueChanged3 = interfaceC1162704ZyXl12.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 777), 339))) != null) {
            arrayList.add(disposableSubscribe3);
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162704ZyXl1 = roomContextLIZLLL2.xl1()) != null && (observableOnValueChanged2 = interfaceC1162704ZyXl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 778), 339))) != null) {
            arrayList.add(disposableSubscribe2);
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1162704ZyVl1 = roomContextLIZLLL3.vl1()) != null && (observableOnValueChanged = interfaceC1162704ZyVl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 779), 339))) != null) {
            arrayList.add(disposableSubscribe);
        }
    }
}
