package com.bytedance.android.livesdk.interactivity.api;

import X.InterfaceC1407480mcZ;
import X.InterfaceC1585630rFu;
import X.InterfaceC915710ZpO;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.DiggService")
/* loaded from: classes25.dex */
public interface IDiggService extends IBaseDiggService {
    Class<? extends LiveRecyclableWidget> getDiggWidgetClass();

    InterfaceC915710ZpO getFakeDiggView(Context context);

    void loadInPublicScreenContext(InterfaceC1585630rFu interfaceC1585630rFu, RoomContext roomContext, DataCenter dataCenter);

    InterfaceC1407480mcZ provideDiggBarrageLauncher(Context context, ViewGroup viewGroup);

    void sendDiggMessage(Room room, int i);
}
