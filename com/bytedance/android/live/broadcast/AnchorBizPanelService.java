package com.bytedance.android.live.broadcast;

import X.C07H6;
import X.C07H7;
import X.C1567205y7;
import com.bytedance.android.live.broadcast.api.IAnchorBizPanelService;
import com.bytedance.android.live.broadcast.api.anchorbizpanel.OperateSource;
import com.bytedance.android.live.broadcast.api.anchorbizpanel.OperateType;
import com.bytedance.android.live.broadcast.panel.AnchorBizPanelTetris;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AnchorBizPanelService implements IAnchorBizPanelService {
    @Override // com.bytedance.android.live.broadcast.api.IAnchorBizPanelService
    public LayerDescriptor<? extends LayerContext> getAnchorBizPanelDescriptor() {
        return new TetrisDescriptor<C1567205y7>() { // from class: X.06Et
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new AnchorBizPanelTetris();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_4;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getAnchorBizPanel();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return new ElementConstraint(-1.0f, -1.0f);
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                DataCenter dataCenter = layerContext2.getDataCenter();
                if (dataCenter == null || !DataCenterExtensionsKt.isAnchor(dataCenter, false) || !DataCenterExtensionsKt.isPortrait(dataCenter, true) || DataCenterExtensionsKt.isBroadcastMedia(dataCenter)) {
                    return false;
                }
                Boolean value = new SSettingKey<Boolean>() { // from class: X.06Eu
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                if (!value.booleanValue() || C1797806uD.LIZ()) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.bytedance.android.live.broadcast.api.IAnchorBizPanelService
    public void operatePanel(OperateType type, OperateSource enterFrom) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int i = C07H6.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                RxBus.LIZJ().LIZ(new C07H7(1, enterFrom.getValue()));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        RxBus.LIZJ().LIZ(new C07H7(0, enterFrom.getValue()));
    }
}
