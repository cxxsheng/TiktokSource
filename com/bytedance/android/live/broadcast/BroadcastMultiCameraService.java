package com.bytedance.android.live.broadcast;

import X.C04YG;
import X.C067E;
import X.C06FY;
import X.C0BVO;
import X.C0QK2;
import X.C1567205y7;
import X.C1713006gX;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.broadcast.api.BroadcastLiveMultiCameraApi;
import com.bytedance.android.live.broadcast.api.IBroadcastMultiCameraService;
import com.bytedance.android.live.broadcast.api.model.multicamera.RTCInfo;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.AnchorSubInteractionFragment;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.widget.LiveMultiCameraStatusWidget;
import com.bytedance.android.live.broadcast.panel.ConnectSubDeviceDialog;
import com.bytedance.android.live.broadcast.panel.SwitchCameraViewDialog;
import com.bytedance.android.live.broadcast.widget.LiveMultiCameraServiceWidget;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.ssposter.util.QrCodeConfigHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.MonsterSingleTon;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS86S0400000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class BroadcastMultiCameraService implements IBroadcastMultiCameraService {
    public static volatile BroadcastMultiCameraService singletonServiceImplInstanceOfSPI;
    public ConnectSubDeviceDialog connectSubDeviceDialog;
    public SwitchCameraViewDialog switchCameraViewDialog;

    public static BroadcastMultiCameraService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (BroadcastMultiCameraService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new BroadcastMultiCameraService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public final ConnectSubDeviceDialog getConnectSubDeviceDialog() {
        return this.connectSubDeviceDialog;
    }

    public final SwitchCameraViewDialog getSwitchCameraViewDialog() {
        return this.switchCameraViewDialog;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastMultiCameraService
    public LayerDescriptor<? extends LayerContext> getLiveMultiCameraServiceWidgetDescriptor() {
        return new C06FY<C1567205y7>() { // from class: X.06DJ
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return LiveMultiCameraServiceWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double anchorPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 1.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return C06GQ.LIZ.getValue().LIZ();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                layerContext2.getElementList().getClass();
                return MiddlewareBaseLayerContext.MiddlewareElements.LLLZZ;
            }
        };
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastMultiCameraService
    public LayerDescriptor<? extends LayerContext> getLiveMultiCameraStatusWidgetDescriptor() {
        return new C067E<C1567205y7>() { // from class: X.06ED
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return LiveMultiCameraStatusWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_2;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double anchorPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 2.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                layerContext2.getElementList().getClass();
                return MiddlewareBaseLayerContext.MiddlewareElements.LLLZZIL;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(-2.0f, 22.0f);
                elementConstraint.LIZJ(ElementConstraint.Side.TOP, layerContext2.getElementList().getPortraitRoomTopNavigator(), ElementConstraint.Side.BOTTOM, 0.0f);
                elementConstraint.LJIIIIZZ(layerContext2.getElementList().getAnchorStatusPanelEntrance(), AFLambdaS355S0000000_3.get$arr$(3));
                return elementConstraint;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                DataCenter dataCenter = layerContext2.getDataCenter();
                if (dataCenter == null || !DataCenterExtensionsKt.isAnchor(dataCenter, false) || !DataCenterExtensionsKt.isPortrait(dataCenter, true) || !C1797806uD.LIZ() || !C06GQ.LIZ.getValue().LIZ()) {
                    return false;
                }
                if (C1618306Fe.LJIILLIIL(layerContext2) != LiveMode.VIDEO && C1618306Fe.LJIILLIIL(layerContext2) != LiveMode.SCREEN_RECORD) {
                    return false;
                }
                return true;
            }
        };
    }

    public BroadcastMultiCameraService() {
        ServiceManager.registerService(IBroadcastMultiCameraService.class, this);
    }

    public final void setConnectSubDeviceDialog(ConnectSubDeviceDialog connectSubDeviceDialog) {
        this.connectSubDeviceDialog = connectSubDeviceDialog;
    }

    public final void setSwitchCameraViewDialog(SwitchCameraViewDialog switchCameraViewDialog) {
        this.switchCameraViewDialog = switchCameraViewDialog;
    }

    public static IBroadcastMultiCameraService createIBroadcastMultiCameraServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBroadcastMultiCameraService.class, z);
        if (serviceFromMap != null) {
            return (IBroadcastMultiCameraService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastMultiCameraService
    public void switchToLocalCameraView(DataCenter dataCenter) {
        InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
        C0BVO value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) != null && (value = interfaceC1162704ZyPo1.getValue()) != null && dataCenter != null) {
            if (QrCodeConfigHelper.LIZIZ(value.LIZ()) && Intrinsics.areEqual(value.LJIIJJI(), value.LIZ())) {
                return;
            }
            dataCenter.lambda$put$1("data_switch_camera_view", new String[]{value.LIZ(), "本机"});
            value.LJFF(value.LIZ());
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastMultiCameraService
    public void showConnectSubDevicePanel(Context context, DataCenter dataCenter, Map<String, String> params) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        boolean zBooleanValue;
        Boolean bool;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_multi_camera_stauts_visiable", (String) Boolean.FALSE)) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            C1713006gX.LIZLLL().getClass();
            ((BroadcastLiveMultiCameraApi) LiveClient.get().getService(BroadcastLiveMultiCameraApi.class)).getDeviceViewList(Long.valueOf(roomId), !zBooleanValue).timeout(9L, TimeUnit.SECONDS, Observable.error(new RuntimeException("load time out"))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS86S0400000_6(this, (BroadcastMultiCameraService) context, (Context) dataCenter, (DataCenter) params, (Map<String, String>) 0), 2), new AConsumerS94S0100000_6((Function1) AFLambdaS355S0000000_3.get$arr$(2), 2));
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastMultiCameraService
    public Fragment getSubInteractionFragment(C0QK2 shellFragment, RTCInfo rTCInfo, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(shellFragment, "shellFragment");
        return new AnchorSubInteractionFragment(shellFragment, rTCInfo, l, l2);
    }
}
