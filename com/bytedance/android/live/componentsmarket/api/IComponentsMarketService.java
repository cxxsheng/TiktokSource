package com.bytedance.android.live.componentsmarket.api;

import X.AbstractC1642780sk5;
import X.C067E;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.componentsmarket.impl.ComponentsMarketService")
/* loaded from: classes34.dex */
public interface IComponentsMarketService extends IService {
    AbstractC1642780sk5 createDraggableCard(Context context, View view);

    LayerDescriptor<? extends LayerContext> getAnchorInfoTetrisDesc();

    Class<? extends LiveRecyclableWidget> getAnchorInfoWidget();

    LayerDescriptor<? extends LayerContext> getCloseRoomDescriptor();

    Tetris getCloseRoomTetris();

    C067E<? extends LayerContext> getLiveDetailWidgetDescriptor();

    LayerDescriptor<? extends LayerContext> getMediaTopAreaTetrisDesc();

    Tetris getTitleTetris();

    LayerDescriptor<? extends LayerContext> getTitleTetrisDesc();

    LayerDescriptor<? extends LayerContext> getUserListTetrisDesc();

    Class<? extends LiveRecyclableWidget> getUserListWidget();
}
