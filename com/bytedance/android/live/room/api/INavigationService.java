package com.bytedance.android.live.room.api;

import X.InterfaceC1612340rwz;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;

@ServiceLookup("com.bytedance.android.live.room.navi.NavigationService")
/* loaded from: classes34.dex */
public interface INavigationService extends IService {
    InterfaceC1612340rwz createAnchorInfoWidgetLifeCycle();

    LayerDescriptor<? extends LayerContext> getAnchorPortraitRoomNavigatorTetrisDescriptor();

    LayerDescriptor<? extends LayerContext> getAudiencePortraitRoomNavigatorTetrisDescriptor();

    View.OnClickListener getCloseClickListener(DataCenter dataCenter);

    LayerDescriptor<? extends LayerContext> getLandA11yInteractionShowDescritor();

    LayerDescriptor<? extends LayerContext> getLandNaviTetrisDescriptor();

    LayerDescriptor<? extends LayerContext> getLandscapeRoomNavigatorTetrisDescriptor();

    LayerDescriptor<? extends LayerContext> getLandscapeTopToolbarDescriptor();

    Class<? extends LiveRecyclableWidget> getNewLiveRoomUserInfoWidgetClass();

    Map<Integer, Class<? extends View>> getPreTetrisLayout();

    Class<? extends LiveRecyclableWidget> getUserInfoWidget();
}
