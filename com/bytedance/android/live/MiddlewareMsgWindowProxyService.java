package com.bytedance.android.live;

import X.C0ZPJ;
import X.InterfaceC1626210sJM;
import X.InterfaceC1626260sJR;
import X.InterfaceC1626390sJe;
import X.InterfaceC1626400sJf;
import X.InterfaceC1636606Mf;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.dsl.DSLContainerDynamicProxy;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.room.api.ITetrisDSLComponent;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class MiddlewareMsgWindowProxyService implements IMsgWindowProxyService {
    @Override // com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService
    public InterfaceC1626390sJe getDSGuideUtils() {
        return new InterfaceC1626390sJe() { // from class: X.0sJa
        };
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService
    public InterfaceC1636606Mf getDSLContainerDynamicProxy() {
        return new InterfaceC1636606Mf() { // from class: X.06Md
            @Override // X.InterfaceC1636606Mf
            public final ITetrisDSLComponent LIZ(MiddlewareBaseLayerContext layerContext, String tag, Tetris provider) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(provider, "provider");
                InterfaceC1636306Mc interfaceC1636306Mc = DSLContainerDynamicProxy.LJFF;
                if (interfaceC1636306Mc != null) {
                    return interfaceC1636306Mc.LIZ(layerContext, tag, provider);
                }
                return null;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService
    public InterfaceC1626210sJM getLiveRoomBackendUtils() {
        return new InterfaceC1626210sJM() { // from class: X.0QFD
            @Override // X.InterfaceC1626210sJM
            public final Long getApiStartTimestamp(long j) {
                ILiveRoomBackendUtils liveRoomBackendUtils;
                IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                if (iRoomModuleService != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
                    return Long.valueOf(liveRoomBackendUtils.getApiStartTimestamp(j));
                }
                return null;
            }

            @Override // X.InterfaceC1626210sJM
            public final void LIZ(long j, DataCenter dataCenter, Class cls, Function0 function0, Function3 function3, CompositeDisposable compositeDisposable, boolean z, boolean z2) {
                ILiveRoomBackendUtils liveRoomBackendUtils;
                IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                if (iRoomModuleService != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
                    MiddlewareRoomContext.y8.getClass();
                    ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, j, C04YF.LIZ(0L, dataCenter), cls, function0, null, function3, null, null, compositeDisposable, z, z2, false, 2048, null);
                }
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService
    public InterfaceC1626260sJR getLiveRoomEventParamUtils() {
        return new InterfaceC1626260sJR() { // from class: X.0oEn
            @Override // X.InterfaceC1626260sJR
            public final String LIZ() {
                return LiveRoomEventParamUtils.getLiveRoomEnterFromMerge();
            }

            @Override // X.InterfaceC1626260sJR
            public final String LIZIZ() {
                return LiveRoomEventParamUtils.getLiveRoomActionType();
            }

            @Override // X.InterfaceC1626260sJR
            public final String LIZJ() {
                return LiveRoomEventParamUtils.getIsOtherChannel();
            }

            @Override // X.InterfaceC1626260sJR
            public final String LIZLLL() {
                return LiveRoomEventParamUtils.getLiveRoomEnterMethod();
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService
    public InterfaceC1626400sJf getOpenPlatformAnchorService() {
        return new InterfaceC1626400sJf() { // from class: X.0sJb
        };
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService
    public C0ZPJ getVSRoomLog() {
        return new C0ZPJ() { // from class: X.0Zcv
            @Override // X.C0ZPJ
            public final Map<String, String> LIZ(IRoom room) {
                Intrinsics.checkNotNullParameter(room, "room");
                return VSRoomLog.LJJIL.buildVSRoomLog(room).LIZIZ();
            }
        };
    }
}
