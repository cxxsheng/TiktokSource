package com.bytedance.android.live.componentsmarket.impl;

import X.AbstractC1642780sk5;
import X.C067E;
import X.C1479560oUp;
import X.C1567205y7;
import X.C1689606cl;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.componentsmarket.api.IComponentsMarketService;
import com.bytedance.android.live.componentsmarket.impl.components.anchorinfo.CommonMergeAnchorInfoWidget;
import com.bytedance.android.live.componentsmarket.impl.components.anchorinfo.MediaAnchorInfoWidget;
import com.bytedance.android.live.componentsmarket.impl.components.close.RoomCloseWidget;
import com.bytedance.android.live.componentsmarket.impl.components.title.TitleTetris;
import com.bytedance.android.live.componentsmarket.impl.components.titledetail.LiveTitleDetailWidget;
import com.bytedance.android.live.componentsmarket.impl.components.toparea.LiveMediaTopAreaDescriptor;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.AnchorRoomLoadOptConfig;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public class ComponentsMarketService implements IComponentsMarketService {
    public static final int $stable = 0;

    @Override // com.bytedance.android.live.componentsmarket.api.IComponentsMarketService
    public Class<? extends LiveRecyclableWidget> getUserListWidget() {
        return C1689606cl.class;
    }

    @Override // com.bytedance.android.live.componentsmarket.api.IComponentsMarketService
    public LayerDescriptor<? extends LayerContext> getAnchorInfoTetrisDesc() {
        return new C067E<C1567205y7>() { // from class: X.06GF
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return MediaAnchorInfoWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_6;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getAnchorInfoTetris();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return LJIJ(new ALambdaS887S0100000_3(layerContext2, 54));
            }
        };
    }

    @Override // com.bytedance.android.live.componentsmarket.api.IComponentsMarketService
    public LayerDescriptor<? extends LayerContext> getCloseRoomDescriptor() {
        return new TetrisDescriptor<C1567205y7>() { // from class: X.06Fw
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new RoomCloseWidget();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_2;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getCloseRoom();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audiencePortraitPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                ITemplateContext templateContext;
                ITemplateContext templateContext2;
                InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
                C078C value;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                RoomContext roomContextLIZIZ = layerContext2.LIZIZ();
                if ((roomContextLIZIZ == null || (interfaceC1162704ZyIl1 = roomContextLIZIZ.Il1()) == null || (value = interfaceC1162704ZyIl1.getValue()) == null || !value.bc()) && C1618306Fe.LJIIJ(layerContext2) && !C06AF.LIZ(layerContext2) && (templateContext = layerContext2.getTemplateContext()) != null && templateContext.needHideOldElement(layerContext2.getElementList().getPortraitMediaView()) && (templateContext2 = layerContext2.getTemplateContext()) != null && templateContext2.needHideOldElement(layerContext2.getElementList().getPortraitRoomTopNavigator())) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
                C078C value;
                RoomContext roomContextLIZIZ;
                InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl12;
                C078C value2;
                C1119704Jk c1119704JkKc;
                float fLJIIJJI;
                InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl13;
                C078C value3;
                C1119704Jk c1119704JkKc2;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                Ref.FloatRef floatRef = new Ref.FloatRef();
                floatRef.element = 8.0f;
                if ((LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && FoldScreenUtils.LJ()) || LiveInitSettingKeys.get_LIVE_PLAYER_LAYOUT_V1_ENABLE()) {
                    if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
                        floatRef.element = UtilityKotlinExtentionsKt.LJIIJJI(C1503405np.LIZ(layerContext2.LIZ)) + 8.0f;
                    }
                    if (OrientationUtils.isUIPhysicalLandscape() && (!PadConfigUtils.LIZLLL() || C04R7.LIZ.getValue().booleanValue())) {
                        floatRef.element = 8.0f;
                    }
                }
                RoomContext roomContextLIZIZ2 = layerContext2.LIZIZ();
                if (roomContextLIZIZ2 != null && (interfaceC1162704ZyIl1 = roomContextLIZIZ2.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && value.Yb() && (roomContextLIZIZ = layerContext2.LIZIZ()) != null && (interfaceC1162704ZyIl12 = roomContextLIZIZ.Il1()) != null && (value2 = interfaceC1162704ZyIl12.getValue()) != null && (c1119704JkKc = value2.kc(null, true)) != null && c1119704JkKc.LIZ > 0) {
                    RoomContext roomContextLIZIZ3 = layerContext2.LIZIZ();
                    if (roomContextLIZIZ3 != null && (interfaceC1162704ZyIl13 = roomContextLIZIZ3.Il1()) != null && (value3 = interfaceC1162704ZyIl13.getValue()) != null && (c1119704JkKc2 = value3.kc(null, true)) != null) {
                        fLJIIJJI = UtilityKotlinExtentionsKt.LJIIJJI(c1119704JkKc2.LIZ);
                    } else {
                        fLJIIJJI = 0.0f;
                    }
                    floatRef.element = fLJIIJJI + 8.0f;
                }
                return LJIJ(new ALambdaS476S0200000_3(floatRef, layerContext2, 6));
            }
        };
    }

    @Override // com.bytedance.android.live.componentsmarket.api.IComponentsMarketService
    public Tetris getCloseRoomTetris() {
        return new RoomCloseWidget();
    }

    @Override // com.bytedance.android.live.componentsmarket.api.IComponentsMarketService
    public C067E<? extends LayerContext> getLiveDetailWidgetDescriptor() {
        return new C067E<C1567205y7>() { // from class: X.068k
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return LiveTitleDetailWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_12;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getLiveDetail();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return C15961066q.LIZ();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                boolean z;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (AnchorRoomLoadOptConfig.openOpt() && C1618306Fe.LIZJ(layerContext2)) {
                    z = true;
                } else {
                    z = false;
                }
                return !z;
            }
        };
    }

    @Override // com.bytedance.android.live.componentsmarket.api.IComponentsMarketService
    public LayerDescriptor<? extends LayerContext> getMediaTopAreaTetrisDesc() {
        return new LiveMediaTopAreaDescriptor();
    }

    @Override // com.bytedance.android.live.componentsmarket.api.IComponentsMarketService
    public Tetris getTitleTetris() {
        return new TitleTetris();
    }

    @Override // com.bytedance.android.live.componentsmarket.api.IComponentsMarketService
    public LayerDescriptor<? extends LayerContext> getTitleTetrisDesc() {
        return new TetrisDescriptor<C1567205y7>() { // from class: X.06Fs
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new TitleTetris();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_6;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getTitleTetris();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return LJIJ(new ALambdaS887S0100000_3(layerContext2, 66));
            }
        };
    }

    @Override // com.bytedance.android.live.componentsmarket.api.IComponentsMarketService
    public LayerDescriptor<? extends LayerContext> getUserListTetrisDesc() {
        return new C067E<C1567205y7>() { // from class: X.06GG
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return C1689606cl.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_6;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getRightUserListTetris();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return LJIJ(new ALambdaS887S0100000_3(layerContext2, 68));
            }
        };
    }

    public ComponentsMarketService() {
        ServiceManager.registerService(IComponentsMarketService.class, this);
    }

    @Override // com.bytedance.android.live.componentsmarket.api.IComponentsMarketService
    public Class<? extends LiveRecyclableWidget> getAnchorInfoWidget() {
        if (new SSettingKey<Boolean>() { // from class: X.06GH
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return CommonMergeAnchorInfoWidget.class;
        }
        return MediaAnchorInfoWidget.class;
    }

    @Override // com.bytedance.android.live.componentsmarket.api.IComponentsMarketService
    public AbstractC1642780sk5 createDraggableCard(Context context, View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        return new C1479560oUp(context, cardView);
    }
}
