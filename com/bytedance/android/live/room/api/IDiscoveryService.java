package com.bytedance.android.live.room.api;

import X.C067E;
import X.C0A1C;
import X.C1481430oXq;
import X.C1567205y7;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@ServiceLookup("com.bytedance.android.live.room.discovery.DiscoveryService")
/* loaded from: classes34.dex */
public interface IDiscoveryService extends IService {
    Class<? extends Widget> getAnchorPerfWidgetClass();

    TetrisDescriptor<? extends LayerContext> getDiscoveryDescriptor();

    Class<? extends LiveRecyclableWidget> getDrawerEntranceCommonWidget();

    C067E<? extends LayerContext> getDrawerEntranceDescriptor();

    Class<? extends LiveRecyclableWidget> getDrawerEntranceWidget();

    Class<? extends LiveRecyclableWidget> getHotSpotWidget();

    C067E<? extends LayerContext> getLandscapeDrawerEntranceDescriptor();

    Class<? extends LiveRecyclableWidget> getLiveSceneWidget();

    C067E<? extends LayerContext> getNetStatusDescriptor();

    Widget getNetStatusWidget();

    void handleOfficialInspectorRemindMsg(Context context, C1567205y7 c1567205y7, C1481430oXq c1481430oXq);

    void handleRoomTopMsg(C0A1C c0a1c, C1567205y7 c1567205y7, Function1<? super LayerDescriptor<C1567205y7>, Unit> function1);

    void onNetworkStatus(int i, DataCenter dataCenter);
}
