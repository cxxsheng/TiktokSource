package com.bytedance.android.live.room.api.draggablecomponent;

import X.C06O3;
import X.C06O6;
import X.C1627510sLS;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.live.draggablecomponent.DraggableComponentService")
/* loaded from: classes34.dex */
public interface IDraggableComponentService extends IService {
    LayerDescriptor<? extends LayerContext> getDraggableComponentSvDesc();

    LayerDescriptor<? extends LayerContext> getDraggableComponentTetrisDesc();

    C06O3<C06O6> getWindowContainer();

    C1627510sLS initContext(DataCenter dataCenter, RoomContext roomContext);
}
