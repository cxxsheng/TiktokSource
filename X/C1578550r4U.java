package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0r4U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578550r4U extends RoomRecyclableWidget implements Observer<KVData> {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.a.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_room_channel_show_invite_dialog", this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        C1578530r4S c1578530r4S;
        DataCenter dataCenter;
        Context context;
        RoomContext roomContext;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 1396550935 && key.equals("cmd_room_channel_show_invite_dialog") && (c1578530r4S = (C1578530r4S) kVData.getData()) != null && (dataCenter = this.dataCenter) != null && DataCenterExtensionsKt.isPortrait(dataCenter, true) && (context = getContext()) != null && (roomContext = getRoomContext()) != null && (interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(roomContext)) != null) {
            C1578620r4b.LIZIZ(context, roomContext, interfaceC1579000r5DLIZIZ, dataCenter).LIZLLL(c1578530r4S.LIZJ, c1578530r4S.LIZIZ);
        }
    }
}
