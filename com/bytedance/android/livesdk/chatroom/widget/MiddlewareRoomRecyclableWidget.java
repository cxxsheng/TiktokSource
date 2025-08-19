package com.bytedance.android.livesdk.chatroom.widget;

import X.AbstractC1443570nYm;
import X.C04YE;
import X.C068R;
import X.C1627510sLS;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class MiddlewareRoomRecyclableWidget extends LiveRecyclableWidget implements C068R {
    public C1627510sLS dataContext;
    public IRoomContextService dataService;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final IRoomContextService getDataService() {
        return this.dataService;
    }

    public C1627510sLS getRoomContext() {
        return this.dataContext;
    }

    public IRoomContextService getRoomContextService() {
        return this.dataService;
    }

    public MiddlewareRoomContext getMiddlewareRoomContext() {
        C1627510sLS c1627510sLS = this.dataContext;
        if (c1627510sLS instanceof MiddlewareRoomContext) {
            return (MiddlewareRoomContext) c1627510sLS;
        }
        return null;
    }

    public final void setDataService(IRoomContextService iRoomContextService) {
        this.dataService = iRoomContextService;
    }

    public final void runWithRoomEntered(final Function1<? super IRoom, Unit> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        runWithRoomEntered(new C04YE() { // from class: X.061R
            @Override // X.C04YE, io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                Function1<IRoom, Unit> function1 = consumer;
                Intrinsics.checkNotNull(obj);
                function1.invoke(obj);
            }
        });
    }

    @Override // X.C068R
    public void setRoomContext(MiddlewareRoomContext middlewareRoomContext) {
        this.dataContext = middlewareRoomContext;
        this.dataService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
    }

    public final void runWithRoomEntered(C04YE<IRoom> consumer) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162704Zy<IRoom> interactionDataPrepared;
        Observable<AbstractC1443570nYm<IRoom>> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1162704Zy<IRoom> interactionDataPrepared2;
        IRoom value;
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        C1627510sLS c1627510sLS = this.dataContext;
        if (c1627510sLS == null) {
            return;
        }
        IRoomContextService iRoomContextService = this.dataService;
        if (iRoomContextService != null && (roomDataContext2 = iRoomContextService.getRoomDataContext(c1627510sLS)) != null && (interactionDataPrepared2 = roomDataContext2.getInteractionDataPrepared()) != null && (value = interactionDataPrepared2.getValue()) != null) {
            consumer.accept(value);
            return;
        }
        IRoomContextService iRoomContextService2 = this.dataService;
        if (iRoomContextService2 == null || (roomDataContext = iRoomContextService2.getRoomDataContext(c1627510sLS)) == null || (interactionDataPrepared = roomDataContext.getInteractionDataPrepared()) == null || (observableOnValueChanged = interactionDataPrepared.onValueChanged()) == null || (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) == null) {
            return;
        }
        interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(consumer, (C04YE<Room>) 109), 452));
    }
}
