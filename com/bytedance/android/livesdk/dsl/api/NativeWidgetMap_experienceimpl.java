package com.bytedance.android.livesdk.dsl.api;

import X.C06V1;
import X.C1625306Hw;
import X.C1676006aZ;
import X.C1780006rL;
import X.C300540BjV;
import com.bytedance.android.live.draggablecomponent.DraggableComponentServiceWidget;
import com.bytedance.android.live.room.discovery.AnchorPerfMonitorWidget;
import com.bytedance.android.live.room.discovery.LiveSceneWidget;
import com.bytedance.android.live.room.discovery.NetSpeedMonitorWidget;
import com.bytedance.android.live.room.discovery.TopLeftActivityBannerWidget;
import com.bytedance.android.live.room.discovery.drawer.NewLiveDrawerEntranceWidget;
import com.bytedance.android.live.room.discovery.drawer.template.LiveDrawerEntranceCommonWidget;
import com.bytedance.android.live.tetris.ExpPushServiceWidget;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes34.dex */
public class NativeWidgetMap_experienceimpl {
    public static Map<String, Class> collectWidgetClassMap() {
        HashMap map = new HashMap();
        map.put("DraggableComponentServiceWidget", DraggableComponentServiceWidget.class);
        map.put("AnchorPerfMonitorWidget", AnchorPerfMonitorWidget.class);
        map.put("LiveAnchorTogetherWidget", C1676006aZ.class);
        map.put("LiveHashtagWidget", C300540BjV.class);
        map.put("LiveHotSpotWidget", C1780006rL.class);
        map.put("LiveSceneWidget", LiveSceneWidget.class);
        map.put("NetSpeedMonitorWidget", NetSpeedMonitorWidget.class);
        map.put("TopLeftActivityBannerWidget", TopLeftActivityBannerWidget.class);
        map.put("NewLiveDrawerEntranceWidget", NewLiveDrawerEntranceWidget.class);
        map.put("VSRoomLandscapeLiveDrawerEntranceWidget", C1625306Hw.class);
        map.put("LiveDrawerEntranceCommonWidget", LiveDrawerEntranceCommonWidget.class);
        map.put("OfficialInspectorWidget", C06V1.class);
        map.put("ExpPushServiceWidget", ExpPushServiceWidget.class);
        return map;
    }
}
