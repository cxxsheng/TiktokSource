package com.bytedance.android.livesdk.interactivity.api;

import X.InterfaceC1585630rFu;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class PublicScreenPluginService implements IPublicScreenPluginService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenPluginService
    public void loadInPublicScreenContext(InterfaceC1585630rFu publicScreenContext, RoomContext roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }
}
