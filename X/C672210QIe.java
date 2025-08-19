package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.widget.StreamWidget;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.config.LIVE_CORE_USE_ADAPTED_RESOLUTION_ENABLE;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672210QIe extends StreamWidget implements Observer<KVData> {
    public final WidgetManager x;

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        this.dataCenter.lambda$put$1("data_room", ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom());
        this.dataCenter.observeForever("data_hamlet_avatar_status", this);
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, X.InterfaceC1450680nkF
    public final void p2() {
        InterfaceC1625206Hv interfaceC1625206Hv = this.n;
        if (interfaceC1625206Hv instanceof InterfaceC672270QIk) {
            Intrinsics.checkNotNull(interfaceC1625206Hv, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.IAudioWidget");
            ((InterfaceC672270QIk) interfaceC1625206Hv).p2();
        }
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, X.InterfaceC1450680nkF
    public final void vx() {
        InterfaceC1625206Hv interfaceC1625206Hv = this.n;
        if (interfaceC1625206Hv instanceof InterfaceC672270QIk) {
            Intrinsics.checkNotNull(interfaceC1625206Hv, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.IAudioWidget");
            ((InterfaceC672270QIk) interfaceC1625206Hv).p2();
        }
    }

    @Override // X.InterfaceC672480QJf
    public final void O9() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.i;
        if (interfaceC639450Ovs == null) {
            return;
        }
        C672100QHt c672100QHt = new C672100QHt(this.r, interfaceC639450Ovs);
        this.n = c672100QHt;
        c672100QHt.c = new C0QI7() { // from class: X.0QIp
            @Override // X.C0QI7
            public final void onCreated() {
                this.LIZ.d.notifyStreamReady();
            }
        };
        this.x.load(R.id.ulu, this.n, !C672390QIw.LIZ.getValue().booleanValue());
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget
    public final void th(InterfaceC639450Ovs liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        liveStream.enableEffect(false);
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, X.InterfaceC1450140njN
    public final void wC(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        super.wC(room);
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, X.InterfaceC1450680nkF
    public final void J2(C672130QHw event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1625206Hv interfaceC1625206Hv = this.n;
        if (interfaceC1625206Hv instanceof InterfaceC672270QIk) {
            Intrinsics.checkNotNull(interfaceC1625206Hv, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.IAudioWidget");
            ((InterfaceC672270QIk) interfaceC1625206Hv).J2(event);
        }
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, X.InterfaceC1450680nkF
    public final void T2(C672110QHu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1625206Hv interfaceC1625206Hv = this.n;
        if (interfaceC1625206Hv instanceof InterfaceC672270QIk) {
            Intrinsics.checkNotNull(interfaceC1625206Hv, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.IAudioWidget");
            ((InterfaceC672270QIk) interfaceC1625206Hv).T2(event);
        }
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget, X.InterfaceC1450680nkF
    public final void onPkStateChanged(LinkCrossRoomEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1625206Hv interfaceC1625206Hv = this.n;
        if (interfaceC1625206Hv instanceof InterfaceC672270QIk) {
            Intrinsics.checkNotNull(interfaceC1625206Hv, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.IAudioWidget");
            ((InterfaceC672270QIk) interfaceC1625206Hv).onPkStateChanged(event);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            if (Intrinsics.areEqual(key, "data_hamlet_avatar_status")) {
                Object data = kVData.getData();
                if (data instanceof Boolean) {
                    boolean zBooleanValue = ((Boolean) data).booleanValue();
                    ViewGroup viewGroup = this.containerView;
                    if (viewGroup != null) {
                        if (zBooleanValue) {
                            viewGroup.setVisibility(8);
                        } else {
                            viewGroup.setVisibility(0);
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.widget.StreamWidget
    public final C630620Ohd uh(C630620Ohd builder) {
        int i;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.LJJJI = true;
        builder.LIZJ = 1;
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        if (currentRoom != null && currentRoom.linkInitResult != null && currentRoom.linkMicScene == 10) {
            Boolean value = LIVE_CORE_USE_ADAPTED_RESOLUTION_ENABLE.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            builder.LJJJJJL = value.booleanValue();
            i = 4;
        } else {
            i = 5;
        }
        builder.LJIJ = i;
        return builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C672210QIe(StreamUrlExtra streamUrlExtra, String str, LiveMode liveMode, C0QK2 mBroadcastShellFragment, WidgetManager widgetManager) {
        super(streamUrlExtra, str, liveMode, mBroadcastShellFragment, null);
        Intrinsics.checkNotNullParameter(streamUrlExtra, "streamUrlExtra");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(mBroadcastShellFragment, "mBroadcastShellFragment");
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        this.x = widgetManager;
    }
}
