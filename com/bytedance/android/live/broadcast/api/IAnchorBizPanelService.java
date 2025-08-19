package com.bytedance.android.live.broadcast.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.anchorbizpanel.OperateSource;
import com.bytedance.android.live.broadcast.api.anchorbizpanel.OperateType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;

/* loaded from: classes34.dex */
public interface IAnchorBizPanelService extends IService {
    LayerDescriptor<? extends LayerContext> getAnchorBizPanelDescriptor();

    void operatePanel(OperateType operateType, OperateSource operateSource);
}
