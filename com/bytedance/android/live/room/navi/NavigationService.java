package com.bytedance.android.live.room.navi;

import X.C067E;
import X.C06G7;
import X.C1640806Nv;
import X.C1689206ch;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1612340rwz;
import Y.ACListenerS41S0100000_3;
import android.view.View;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.GlobalElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.room.api.INavigationService;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.room.navi.landtoptool.LandscapeTopToolbarWidget;
import com.bytedance.android.live.room.navi.tetris.AudienceRoomNavigatorTetris;
import com.bytedance.android.live.room.navi.tetris.LandscapeRoomNavigatorTetris;
import com.bytedance.android.live.room.navi.tetris.desc.A11yInteractionShowDescriptor;
import com.bytedance.android.live.room.navi.userinfo_p.widget.LiveRoomUserInfoPlatformWidget;
import com.bytedance.android.live.room.navi.userinfo_p.widget.NewLiveRoomUserInfoPlatformWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdk.utils.landscape.LandscapePhoneInfoShowUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS74S0110000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class NavigationService implements INavigationService {
    public final String TAG = "NavigationService";

    @Override // com.bytedance.android.live.room.api.INavigationService
    public Class<? extends LiveRecyclableWidget> getNewLiveRoomUserInfoWidgetClass() {
        return NewLiveRoomUserInfoPlatformWidget.class;
    }

    @Override // com.bytedance.android.live.room.api.INavigationService
    public InterfaceC1612340rwz createAnchorInfoWidgetLifeCycle() {
        return new C1640806Nv();
    }

    @Override // com.bytedance.android.live.room.api.INavigationService
    public LayerDescriptor<? extends LayerContext> getAnchorPortraitRoomNavigatorTetrisDescriptor() {
        return new TetrisDescriptor<MiddlewareBaseLayerContext>() { // from class: X.06G4
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new C06HA();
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
                return layerContext2.getElementList().getPortraitRoomTopNavigator();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double anchorPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C1619206Fn.LIZJ(layerContext2) && C1619206Fn.LJIIIIZZ(layerContext2)) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(-1.0f, 52.0f);
                ElementConstraint.Side side = ElementConstraint.Side.TOP;
                elementConstraint.LJ(side, side, 0.0f);
                return elementConstraint;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.INavigationService
    public LayerDescriptor<? extends LayerContext> getAudiencePortraitRoomNavigatorTetrisDescriptor() {
        return new TetrisDescriptor<MiddlewareBaseLayerContext>() { // from class: X.06G0
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new AudienceRoomNavigatorTetris();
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
                return layerContext2.getElementList().getPortraitRoomTopNavigator();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audiencePortraitPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                boolean z;
                C06G2 liveLayerContextExt;
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (!C1619206Fn.LIZJ(layerContext2) && C1619206Fn.LJIIIIZZ(layerContext2)) {
                    z = true;
                } else {
                    z = false;
                }
                INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
                if (iNavigationProxyService != null && (liveLayerContextExt = iNavigationProxyService.getLiveLayerContextExt()) != null) {
                    liveLayerContextExt.LIZ(layerContext2, layerContext2.getElementList().getPortraitRoomTopNavigator(), z);
                }
                return z;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.android.live.core.tetris.layer.view.ElementConstraint LJIJI(com.bytedance.android.live.core.tetris.layer.LayerContext r6) {
                /*
                    Method dump skipped, instructions count: 265
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C06G0.LJIJI(com.bytedance.android.live.core.tetris.layer.LayerContext):com.bytedance.android.live.core.tetris.layer.view.ElementConstraint");
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.INavigationService
    public LayerDescriptor<? extends LayerContext> getLandA11yInteractionShowDescritor() {
        return new A11yInteractionShowDescriptor();
    }

    @Override // com.bytedance.android.live.room.api.INavigationService
    public LayerDescriptor<? extends LayerContext> getLandNaviTetrisDescriptor() {
        return new TetrisDescriptor<MiddlewareBaseLayerContext>() { // from class: X.06Fp
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new C06NA();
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
                return layerContext2.getElementList().getLandscapeNavigator();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                ITemplateContext templateContext;
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (!C1619206Fn.LJFF(layerContext2)) {
                    return false;
                }
                if (!LandscapeNewStyleUtils.LIZIZ() && (((templateContext = layerContext2.getTemplateContext()) == null || !templateContext.needHideOldElement(layerContext2.getElementList().getLandscapeMediaView())) && !LandscapeNewStyleUtils.isNewLandscapeInMedia(C1619206Fn.LJIIJ(layerContext2)))) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                float f;
                float f2;
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                boolean zIsShowTopPhoneInfoStyle = LandscapePhoneInfoShowUtils.isShowTopPhoneInfoStyle(Boolean.valueOf(C1619206Fn.LJII(layerContext2)));
                if (C1619206Fn.LJIIIZ(layerContext2)) {
                    return LJIJ(new ALambdaS74S0110000_3(layerContext2, zIsShowTopPhoneInfoStyle, 2));
                }
                ITemplateContext templateContext = layerContext2.getTemplateContext();
                if ((templateContext != null && templateContext.needHideOldElement(layerContext2.getElementList().getLandscapeMediaView())) || !LandscapeNewStyleUtils.isNewLandscapeInMedia(C1619206Fn.LJIIJ(layerContext2))) {
                    f = 10.0f;
                } else {
                    f = 12.0f;
                }
                if (C1619206Fn.LJI(layerContext2)) {
                    f2 = 0.0f;
                } else {
                    f2 = 8.0f;
                }
                if (zIsShowTopPhoneInfoStyle) {
                    f = 20.0f;
                }
                ElementConstraint elementConstraint = new ElementConstraint(0.0f, 3);
                ElementConstraint.Side side = ElementConstraint.Side.TOP;
                elementConstraint.LJ(side, side, f);
                ElementConstraint.Side side2 = ElementConstraint.Side.LEFT;
                elementConstraint.LJ(side2, side2, f2);
                return elementConstraint;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.INavigationService
    public LayerDescriptor<? extends LayerContext> getLandscapeRoomNavigatorTetrisDescriptor() {
        return new TetrisDescriptor<MiddlewareBaseLayerContext>() { // from class: X.06Ew
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new LandscapeRoomNavigatorTetris();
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
                return layerContext2.getElementList().getLandscapeRoomTopNavigator();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                boolean zLIZ = C06AF.LIZ(layerContext2);
                boolean zLJIIIIZZ = C1619206Fn.LJIIIIZZ(layerContext2);
                boolean zLIZLLL = C1619206Fn.LIZLLL(layerContext2);
                if (!zLIZ && !zLJIIIIZZ && !zLIZLLL) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                float f;
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                boolean zIsShowTopPhoneInfoStyle = LandscapePhoneInfoShowUtils.isShowTopPhoneInfoStyle(Boolean.valueOf(C1619206Fn.LJII(layerContext2)));
                if (LandscapeNewStyleUtils.LIZIZ()) {
                    return LJIJ(new ALambdaS74S0110000_3(layerContext2, zIsShowTopPhoneInfoStyle, 3));
                }
                ElementConstraint elementConstraint = new ElementConstraint(-1.0f, 52.0f);
                ElementConstraint.Side side = ElementConstraint.Side.TOP;
                if (zIsShowTopPhoneInfoStyle) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                elementConstraint.LJ(side, side, f);
                return elementConstraint;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audienceLandscapePriority(LayerContext layerContext) {
                InterfaceC1591810rPs roomDataContext;
                InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epDb;
                IDynamicStrategyContext value;
                PropertyOwner<C1594080rTX> propertyOwnerZK0;
                C1594080rTX c1594080rTX;
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(layerContext2.getDataCenter(), 0L)) != null && (interfaceC1702406epDb = roomDataContext.db()) != null && (value = interfaceC1702406epDb.getValue()) != null && (propertyOwnerZK0 = value.ZK0("live_component_strategy")) != null && (c1594080rTX = propertyOwnerZK0.c) != null && c1594080rTX.LIZIZ(0) == 101) {
                    return 0.1d;
                }
                return super.audienceLandscapePriority(layerContext2);
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.INavigationService
    public LayerDescriptor<? extends LayerContext> getLandscapeTopToolbarDescriptor() {
        return new C067E<MiddlewareBaseLayerContext>() { // from class: X.06Fo
            @Override // X.C06LK
            public final boolean loadAsync() {
                return false;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return LandscapeTopToolbarWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getLandscapeTopToolbar();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (!C1619206Fn.LIZJ(layerContext2) && C1619206Fn.LJFF(layerContext2)) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C1619206Fn.LJIIIZ(layerContext2)) {
                    return LayerIndex.INDEX_2;
                }
                return LayerIndex.INDEX_4;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                float f;
                float f2;
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                boolean zIsShowTopPhoneInfoStyle = LandscapePhoneInfoShowUtils.isShowTopPhoneInfoStyle(Boolean.valueOf(C1619206Fn.LJII(layerContext2)));
                float f3 = 12.0f;
                if (C1619206Fn.LJIIIZ(layerContext2)) {
                    ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
                    ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
                    elementConstraint.LIZJ(side, layerContext2.getElementList().getShadowPlayer(), side, 12.0f);
                    ElementConstraint.Side side2 = ElementConstraint.Side.TOP;
                    GlobalElementType shadowPlayer = layerContext2.getElementList().getShadowPlayer();
                    if (zIsShowTopPhoneInfoStyle) {
                        f2 = 16.0f;
                    } else {
                        f2 = 8.0f;
                    }
                    elementConstraint.LIZJ(side2, shadowPlayer, side2, f2);
                    return elementConstraint;
                }
                if (!C1619206Fn.LJ(layerContext2) && !C1619206Fn.LJI(layerContext2)) {
                    f = 14.0f;
                } else {
                    f = 0.0f;
                }
                ElementConstraint elementConstraint2 = new ElementConstraint(-2.0f, -2.0f);
                ElementConstraint.Side side3 = ElementConstraint.Side.RIGHT;
                elementConstraint2.LJ(side3, side3, f);
                ElementConstraint.Side side4 = ElementConstraint.Side.TOP;
                if (zIsShowTopPhoneInfoStyle) {
                    f3 = 20.0f;
                }
                elementConstraint2.LJ(side4, side4, f3);
                return elementConstraint2;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.INavigationService
    public Map<Integer, Class<? extends View>> getPreTetrisLayout() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d4032), null), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d4030), null));
    }

    @Override // com.bytedance.android.live.room.api.INavigationService
    public Class<? extends LiveRecyclableWidget> getUserInfoWidget() {
        InterfaceC1162704Zy<ITemplateContext> templateContext;
        ITemplateContext value;
        InterfaceC1162204Zt<IRoom> room;
        C06G7 micRoomService;
        Class<? extends LiveRecyclableWidget> micRoomOfficialInfoWidget = null;
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, null);
        if (interfaceC1591810rPsLJFF != null && (templateContext = interfaceC1591810rPsLJFF.getTemplateContext()) != null && (value = templateContext.getValue()) != null && value.canTemplateElementLoad("anchor_avatar")) {
            if (new SSettingKey<Boolean>() { // from class: X.06G5
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMiddlewareMicRoomService.class);
                InterfaceC1591810rPs interfaceC1591810rPsLJFF2 = C1689206ch.LJFF(0L, null);
                if (interfaceC1591810rPsLJFF2 != null) {
                    room = interfaceC1591810rPsLJFF2.getRoom();
                } else {
                    room = null;
                }
                INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
                if (iNavigationProxyService != null && (micRoomService = iNavigationProxyService.getMicRoomService()) != null) {
                    micRoomOfficialInfoWidget = micRoomService.getMicRoomOfficialInfoWidget();
                }
                if (room != null && room.getValue() != null && iMiddlewareMicRoomService != null && iMiddlewareMicRoomService.isMicRoom(room.getValue()) && micRoomOfficialInfoWidget != null) {
                    return micRoomOfficialInfoWidget;
                }
                return NewLiveRoomUserInfoPlatformWidget.class;
            }
            return NewLiveRoomUserInfoPlatformWidget.class;
        }
        return LiveRoomUserInfoPlatformWidget.class;
    }

    @Override // com.bytedance.android.live.room.api.INavigationService
    public View.OnClickListener getCloseClickListener(DataCenter dataCenter) {
        return new ACListenerS41S0100000_3(dataCenter, 88);
    }
}
