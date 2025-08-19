package com.bytedance.android.live.room.discovery;

import X.C067E;
import X.C06GI;
import X.C1481430oXq;
import X.C1567205y7;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1780006rL;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.IDiscoveryService;
import com.bytedance.android.live.room.discovery.AnchorPerfMonitorWidget;
import com.bytedance.android.live.room.discovery.NetSpeedMonitorWidget;
import com.bytedance.android.live.room.discovery.PortraitDiscoveryTetris;
import com.bytedance.android.live.room.discovery.drawer.NewLiveDrawerEntranceWidget;
import com.bytedance.android.live.room.discovery.drawer.template.LiveDrawerEntranceCommonWidget;
import com.bytedance.android.live.room.discovery.inspector.OfficialInspectorManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_APM_MONITOR_V2;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class DiscoveryService implements IDiscoveryService {
    public OfficialInspectorManager officialInspectorManager;
    public final C06GI signalStatusEvent = new C06GI();

    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    public Class<? extends Widget> getAnchorPerfWidgetClass() {
        return AnchorPerfMonitorWidget.class;
    }

    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    public Class<? extends LiveRecyclableWidget> getDrawerEntranceCommonWidget() {
        return LiveDrawerEntranceCommonWidget.class;
    }

    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    public Class<? extends LiveRecyclableWidget> getDrawerEntranceWidget() {
        return NewLiveDrawerEntranceWidget.class;
    }

    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    public Class<? extends LiveRecyclableWidget> getHotSpotWidget() {
        return C1780006rL.class;
    }

    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    public Class<? extends LiveRecyclableWidget> getLiveSceneWidget() {
        return LiveSceneWidget.class;
    }

    public final C06GI getSignalStatusEvent() {
        return this.signalStatusEvent;
    }

    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    public TetrisDescriptor<? extends LayerContext> getDiscoveryDescriptor() {
        return new TetrisDescriptor<C1567205y7>() { // from class: X.06Fb
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new PortraitDiscoveryTetris();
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
                return layerContext2.getElementList().getPortraitRow2ndDiscovery();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double anchorPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 1.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audiencePortraitPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 1.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                C1618306Fe.LIZIZ(layerContext2, layerContext2.getElementList().getPortraitRow2ndDiscovery(), C1618306Fe.LJIIJ(layerContext2));
                return C1618306Fe.LJIIJ(layerContext2);
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                boolean z;
                float f;
                ILiveRoomService iLiveRoomService;
                ITemplateContext templateContext;
                Room roomLJIJ;
                Room roomLJIJ2;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                ITemplateContext templateContext2 = layerContext2.getTemplateContext();
                if (templateContext2 != null && templateContext2.canUseTemplate()) {
                    return LJIJ(new ALambdaS887S0100000_3(layerContext2, 107));
                }
                Room roomLJIJ3 = C1618306Fe.LJIJ(layerContext2);
                if (roomLJIJ3 != null && roomLJIJ3.isMediaRoom()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && (((roomLJIJ = C1618306Fe.LJIJ(layerContext2)) != null && roomLJIJ.isMergeVSRoom()) || ((roomLJIJ2 = C1618306Fe.LJIJ(layerContext2)) != null && roomLJIJ2.isVsRoom()))) {
                    ElementConstraint elementConstraint = new ElementConstraint(-2.0f, 22.0f);
                    elementConstraint.LIZJ(ElementConstraint.Side.LEFT, layerContext2.getElementList().getVsAnchorInfo(), ElementConstraint.Side.RIGHT, 6.0f);
                    elementConstraint.LIZJ(ElementConstraint.Side.TOP, layerContext2.getElementList().getPortraitRoomTopNavigator(), ElementConstraint.Side.BOTTOM, 2.0f);
                    return elementConstraint;
                }
                if (PadConfigUtils.LIZJ()) {
                    f = 20.0f;
                } else {
                    f = 12.0f;
                }
                if (C1689906co.LIZ().booleanValue() && C1618306Fe.LJIIJ(layerContext2) && (iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class)) != null && iLiveRoomService.isDrawerEnable(C1618306Fe.LJIJ(layerContext2)) && (!C06AF.LIZIZ(layerContext2) || ((templateContext = layerContext2.getTemplateContext()) != null && templateContext.needHideOldElement(layerContext2.getElementList().getPortraitMediaView())))) {
                    ElementConstraint elementConstraint2 = new ElementConstraint(0.0f, 22.0f);
                    ElementConstraint.Side side = ElementConstraint.Side.LEFT;
                    elementConstraint2.LJ(side, side, f);
                    elementConstraint2.LIZJ(ElementConstraint.Side.TOP, layerContext2.getElementList().getPortraitRoomTopNavigator(), ElementConstraint.Side.BOTTOM, 0.0f);
                    elementConstraint2.LIZJ(ElementConstraint.Side.RIGHT, layerContext2.getElementList().getDrawerEntrance(), side, 10.0f);
                    return elementConstraint2;
                }
                if (C06AF.LIZ(layerContext2) && C1618106Fc.LIZ.getValue().booleanValue()) {
                    ElementConstraint elementConstraint3 = new ElementConstraint(240.0f, 22.0f);
                    ElementConstraint.Side side2 = ElementConstraint.Side.LEFT;
                    elementConstraint3.LJ(side2, side2, f);
                    elementConstraint3.LIZJ(ElementConstraint.Side.TOP, layerContext2.getElementList().getPortraitRoomTopNavigator(), ElementConstraint.Side.BOTTOM, 0.0f);
                    return elementConstraint3;
                }
                ElementConstraint elementConstraint4 = new ElementConstraint(-1.0f, 22.0f);
                ElementConstraint.Side side3 = ElementConstraint.Side.LEFT;
                elementConstraint4.LJ(side3, side3, f);
                elementConstraint4.LIZJ(ElementConstraint.Side.TOP, layerContext2.getElementList().getPortraitRoomTopNavigator(), ElementConstraint.Side.BOTTOM, 0.0f);
                return elementConstraint4;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    public C067E<? extends LayerContext> getDrawerEntranceDescriptor() {
        return new C067E<C1567205y7>() { // from class: X.06Fd
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return NewLiveDrawerEntranceWidget.class;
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
                return layerContext2.getElementList().getDrawerEntrance();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audienceLandscapePriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 1.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audiencePortraitPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 1.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(0.0f, 3);
                ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
                elementConstraint.LJ(side, side, 0.0f);
                elementConstraint.LIZJ(ElementConstraint.Side.TOP, layerContext2.getElementList().getPortraitRoomTopNavigator(), ElementConstraint.Side.BOTTOM, 0.0f);
                return elementConstraint;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                ITemplateContext templateContext;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                boolean z = false;
                if (!C1618306Fe.LJFF(layerContext2)) {
                    if (C1618306Fe.LJIILIIL(layerContext2) && !C1618306Fe.LJIILJJIL(layerContext2)) {
                        C1618306Fe.LIZIZ(layerContext2, layerContext2.getElementList().getDrawerEntrance(), false);
                    } else {
                        if (C1618306Fe.LJIIJ(layerContext2) && ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).isDrawerEnable(C1618306Fe.LJIJ(layerContext2)) && (!C1619206Fn.LIZIZ(layerContext2) || ((templateContext = layerContext2.getTemplateContext()) != null && templateContext.needHideOldElement(layerContext2.getElementList().getPortraitMediaView())))) {
                            z = true;
                        }
                        C1618306Fe.LIZIZ(layerContext2, layerContext2.getElementList().getDrawerEntrance(), z);
                        return z;
                    }
                }
                return false;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    public C067E<? extends LayerContext> getLandscapeDrawerEntranceDescriptor() {
        return new C067E<C1567205y7>() { // from class: X.06Fi
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return C1625306Hw.class;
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
                return layerContext2.getElementList().getVsLandscapeDrawerEntrance();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return LJIJ(new ALambdaS887S0100000_3(layerContext2, 109));
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                boolean z;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C1618306Fe.LJII(layerContext2) && C06AF.LIZJ(layerContext2) && ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).isDrawerEnable(C1618306Fe.LJIJ(layerContext2)) && C1618306Fe.LIZ(layerContext2) && !C1618306Fe.LJFF(layerContext2)) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canLoad: ");
                sb.append(z);
                ALogger.i("VSRoomLandscapeDrawerEntranceDescriptor", StringBuilderCache.release(sb));
                return z;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    public Widget getNetStatusWidget() {
        return new NetSpeedMonitorWidget();
    }

    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    public C067E<? extends LayerContext> getNetStatusDescriptor() {
        if (LIVE_ANCHOR_APM_MONITOR_V2.INSTANCE.getValue().booleanValue()) {
            return new C067E<C1567205y7>() { // from class: X.06BU
                @Override // X.C06LK
                public final boolean loadAsync() {
                    return true;
                }

                @Override // X.C06LK
                public final Class<? extends Widget> LIZIZ() {
                    return AnchorPerfMonitorWidget.class;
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
                    return layerContext2.getElementList().getNetSpeedMonitor();
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
                public final double anchorPriority(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return 1.1d;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final boolean LJIILL(LayerContext layerContext) {
                    C1567205y7 layerContext2 = (C1567205y7) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    if (C06AF.LIZ(layerContext2) && !C1797806uD.LIZ()) {
                        if (C1618306Fe.LJIILLIIL(layerContext2) == LiveMode.VIDEO || C1618306Fe.LJIILLIIL(layerContext2) == LiveMode.SCREEN_RECORD || C1618306Fe.LJIILLIIL(layerContext2) == LiveMode.MEDIA) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                public final ElementConstraint LJIJI(LayerContext layerContext) {
                    MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    ElementConstraint elementConstraint = new ElementConstraint(-2.0f, 22.0f);
                    ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
                    elementConstraint.LJ(side, side, 12.0f);
                    elementConstraint.LIZJ(ElementConstraint.Side.TOP, layerContext2.getElementList().getPortraitRoomTopNavigator(), ElementConstraint.Side.BOTTOM, 0.0f);
                    return elementConstraint;
                }
            };
        }
        return new C067E<C1567205y7>() { // from class: X.06BV
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return NetSpeedMonitorWidget.class;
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
                return layerContext2.getElementList().getNetSpeedMonitor();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double anchorPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 1.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C06AF.LIZ(layerContext2)) {
                    if (C1618306Fe.LJIILLIIL(layerContext2) == LiveMode.VIDEO || C1618306Fe.LJIILLIIL(layerContext2) == LiveMode.SCREEN_RECORD || C1618306Fe.LJIILLIIL(layerContext2) == LiveMode.MEDIA) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(-1.0f, 22.0f);
                ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
                elementConstraint.LJ(side, side, 12.0f);
                elementConstraint.LIZJ(ElementConstraint.Side.TOP, layerContext2.getElementList().getPortraitRoomTopNavigator(), ElementConstraint.Side.BOTTOM, 0.0f);
                return elementConstraint;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    public void onNetworkStatus(int i, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()));
        C06GI c06gi = this.signalStatusEvent;
        c06gi.LIZ = i;
        if (c1631206KdLIZ != null) {
            c1631206KdLIZ.LIZIZ(c06gi);
        }
    }

    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    public void handleOfficialInspectorRemindMsg(Context context, C1567205y7 liveLayerContext, C1481430oXq c1481430oXq) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveLayerContext, "liveLayerContext");
        OfficialInspectorManager.Companion.LIZ(context, liveLayerContext, c1481430oXq);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044 A[RETURN] */
    @Override // com.bytedance.android.live.room.api.IDiscoveryService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleRoomTopMsg(X.C0A1C r12, X.C1567205y7 r13, kotlin.jvm.functions.Function1<? super com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor<X.C1567205y7>, kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.DiscoveryService.handleRoomTopMsg(X.0A1C, X.05y7, kotlin.jvm.functions.Function1):void");
    }
}
