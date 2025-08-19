package com.bytedance.android.livesdk.chatroom.widget;

import X.C04YE;
import X.C04YG;
import X.C068P;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class RoomRecyclableWidget extends LiveRecyclableWidget implements C068P {
    public RoomContext dataContext;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public RoomContext getRoomContext() {
        return getDataContext();
    }

    public final RoomContext getDataContext() {
        DataCenter dataCenter;
        if (this.dataContext == null && (dataCenter = this.dataCenter) != null && Intrinsics.areEqual(dataCenter.get("data_current_is_preview", (String) Boolean.FALSE), Boolean.TRUE)) {
            return C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        }
        return this.dataContext;
    }

    public final void setDataContext(RoomContext roomContext) {
        this.dataContext = roomContext;
    }

    @Override // X.C068P
    public void setRoomContext(RoomContext roomContext) {
        this.dataContext = roomContext;
    }

    public final void runWithRoomEntered(final Function1<? super Room, Unit> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        runWithRoomEntered(new C04YE() { // from class: X.061T
            @Override // X.C04YE, io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                Function1<Room, Unit> function1 = consumer;
                Intrinsics.checkNotNull(obj);
                function1.invoke(obj);
            }
        });
    }

    public final void runWithRoomEntered(C04YE<Room> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && Intrinsics.areEqual(dataCenter.get("data_current_is_preview", (String) Boolean.FALSE), Boolean.TRUE)) {
            setRoomContext(C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2));
        }
        RoomContext dataContext = getDataContext();
        if (dataContext == null) {
            return;
        }
        Room value = dataContext.getInteractionDataPrepared().getValue();
        if (value != null) {
            consumer.accept(value);
        } else {
            ((InterfaceC918970Zue) dataContext.getInteractionDataPrepared().onValueChanged().as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(consumer, (C04YE<Room>) 112), 456));
        }
    }
}
