package com.bytedance.android.livesdk.interactivity;

import X.AnonymousClass0691;
import X.AnonymousClass0692;
import X.C07QV;
import X.C083B;
import X.C1461740o25;
import X.C1576350r0w;
import X.C1576610r1M;
import X.C1576630r1O;
import X.C1576880r1n;
import X.C1576920r1r;
import X.C1576980r1x;
import X.C1578470r4M;
import X.C1579260r5d;
import X.C1585590rFq;
import X.C1585640rFv;
import X.C1585850rGG;
import X.C1709906g2;
import X.C260300A1x;
import X.InterfaceC1162204Zt;
import X.InterfaceC1580710r7y;
import X.InterfaceC1584170rDY;
import X.InterfaceC1587280rIZ;
import X.InterfaceC1593290rSG;
import X.InterfaceC1593430rSU;
import X.InterfaceC1599400rc7;
import X.InterfaceC1602690rhQ;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.config.LIVE_PS_USE_BACKEND_TOP_MESSAGE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.IBarrageService;
import com.bytedance.android.livesdk.interactivity.api.IHighlightService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityDegradeService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityService;
import com.bytedance.android.livesdk.interactivity.api.IQuickCommentService;
import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InteractionInfoResult;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.api.utils.PSTopMessagePayload;
import com.bytedance.android.livesdk.interactivity.comment.ToolbarAndCommentShowCtrlManager;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.TextMessageAdjuster;
import com.bytedance.android.livesdk.interactivity.personalized.PersonalizedChannelUplinkManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.ExternalMessageInject;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS1008S0100000_22;
import kotlin.jvm.internal.ALambdaS151S0400000_32;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.ALambdaS366S0300000_32;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class InteractivityService implements IInteractivityService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityService
    public final void init() {
        registerInteractivityMessages();
    }

    public InteractivityService() {
        init();
    }

    private final void registerInteractivityMessages() {
        ExternalMessageInject externalMessageInjectLIZIZ = ExternalMessageInject.LIZIZ();
        InteractivityMessageType.Companion.getClass();
        externalMessageInjectLIZIZ.LIZJ(InteractivityMessageType.injectInfoList);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityService
    public InterfaceC1580710r7y createInteractivityContextForPreview(Context context, RoomContext roomContext, DataCenter dataCenter) {
        IBarrageService iBarrageService;
        InterfaceC1599400rc7 interfaceC1599400rc7CreateBarrageContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InteractivityContext interactivityContext = new InteractivityContext();
        if (AnonymousClass0691.LIZ.getValue().getEnable()) {
            if (C07QV.LIZ()) {
                interactivityContext.getDiggContext().LIZJ(AFLambdaS330S0000000_32.get$arr$(183));
            } else {
                interactivityContext.getDiggContext().LIZLLL(new C1709906g2());
            }
            if (new SSettingKey<Boolean>() { // from class: X.0OrB
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                InteractivityContextInitHelper.LIZLLL(roomContext, interactivityContext, interactivityContext.u1, dataCenter);
            }
        }
        if (AnonymousClass0692.LIZ().LJFF() && (iBarrageService = (IBarrageService) ServiceManager.getService(IBarrageService.class)) != null && (interfaceC1599400rc7CreateBarrageContext = iBarrageService.createBarrageContext()) != null) {
            interactivityContext.U00().LIZLLL(interfaceC1599400rc7CreateBarrageContext);
        }
        interactivityContext.u1.add(interactivityContext.Yk1().subscribe(new AActionS592S0100000_32(interactivityContext, 30)));
        return interactivityContext;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityService
    public InterfaceC1580710r7y createInteractivityContext(Context context, final RoomContext roomContext, final DataCenter dataCenter) throws Throwable {
        InterfaceC1702506eq interfaceC1702506eqZ21;
        InterfaceC1702506eq interfaceC1702506eqHd0;
        boolean z;
        ILiveRoomBackendUtils liveRoomBackendUtils;
        long roomId;
        ILiveRoomBackendUtils liveRoomBackendUtils2;
        ILiveRoomBackendUtils liveRoomBackendUtils3;
        long roomId2;
        boolean z2;
        Room value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        final InteractivityContext interactivityContext = new InteractivityContext();
        interactivityContext.QF0().LIZJ(new ALambdaS863S0100000_32(roomContext, CameraPositionSearchWaitTime.DEFAULT));
        interactivityContext.W60().LIZJ(new ALambdaS863S0100000_32(roomContext, 201));
        interactivityContext.qg0().LIZJ(new ALambdaS306S0300000_32(context, roomContext, dataCenter, 16));
        interactivityContext.FG().LIZJ(new ALambdaS528S0200000_3(roomContext, context, 29));
        WRDSManager wrdsManager = C1461740o25.LJFF(roomContext.getRoom().getValue().getRoomId(), roomContext);
        Intrinsics.checkNotNullParameter(wrdsManager, "wrdsManager");
        if (C07QV.LIZ()) {
            interactivityContext.U00().LIZJ(new ALambdaS863S0100000_32(wrdsManager, 203));
            interactivityContext.Qf().LIZ(new ALambdaS916S0100000_32(wrdsManager, 473));
            interactivityContext.G11().LIZJ(AFLambdaS330S0000000_32.get$arr$(193));
            interactivityContext.U40().LIZJ(new ALambdaS863S0100000_32(wrdsManager, 204));
            interactivityContext.ql().LIZJ(new ALambdaS863S0100000_32((IMessageManager) dataCenter.get("data_message_manager"), 205));
            interactivityContext.Pk().LIZJ(new ALambdaS863S0100000_32(wrdsManager, 206));
            interactivityContext.cl0().LIZJ(new ALambdaS863S0100000_32(wrdsManager, 207));
            Lazy lazy = PublicScreenABHelper.LIZ;
            if (PublicScreenABHelper.LIZIZ(DataCenterMiddlewareExKt.middlewareRoom(dataCenter))) {
                interactivityContext.LD0().LIZJ(AFLambdaS330S0000000_32.get$arr$(197));
            } else {
                interactivityContext.LD0().LIZJ(AFLambdaS330S0000000_32.get$arr$(198));
            }
        } else {
            interactivityContext.U00().LIZLLL(((IBarrageService) ServiceManager.LJIIJ(IBarrageService.class)).createBarrageContext());
            InterfaceC1599400rc7 value2 = interactivityContext.U00().getValue();
            if (value2 != null && (interfaceC1702506eqHd0 = value2.Hd0()) != null) {
                interfaceC1702506eqHd0.LIZLLL(C1579260r5d.LIZ(wrdsManager, AFLambdaS330S0000000_32.get$arr$(186)));
            }
            InterfaceC1599400rc7 value3 = interactivityContext.U00().getValue();
            if (value3 != null && (interfaceC1702506eqZ21 = value3.z21()) != null) {
                interfaceC1702506eqZ21.LIZLLL(C1579260r5d.LIZ(wrdsManager, AFLambdaS330S0000000_32.get$arr$(187)));
            }
            interactivityContext.Qf().LIZ(new ALambdaS916S0100000_32(wrdsManager, 472));
            interactivityContext.G11().LIZLLL(new C1576350r0w());
            interactivityContext.U40().LIZLLL(C1579260r5d.LIZ(wrdsManager, AFLambdaS330S0000000_32.get$arr$(189)));
            interactivityContext.ql().LIZLLL(new C1576980r1x((IMessageManager) dataCenter.get("data_message_manager")));
            interactivityContext.Pk().LIZLLL(C1579260r5d.LIZ(wrdsManager, AFLambdaS330S0000000_32.get$arr$(BuildConfig.VERSION_CODE)));
            interactivityContext.cl0().LIZLLL(C1579260r5d.LIZ(wrdsManager, AFLambdaS330S0000000_32.get$arr$(191)));
            Lazy lazy2 = PublicScreenABHelper.LIZ;
            if (PublicScreenABHelper.LIZIZ(DataCenterMiddlewareExKt.middlewareRoom(dataCenter))) {
                interactivityContext.LD0().LIZLLL(new C1576880r1n());
            } else {
                interactivityContext.LD0().LIZLLL(new C1576920r1r());
            }
        }
        if ((C1576630r1O.LIZ || C1576610r1M.LIZ) && ServiceManager.getService(IQuickCommentService.class) != null) {
            interactivityContext.Dr().LIZJ(new ALambdaS557S0200000_32(interactivityContext, dataCenter, 38));
        }
        Integer value4 = C083B.LIZ.getValue();
        if (value4 != null && value4.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1602690rhQ interfaceC1602690rhQCreateDegradeManager = null;
        if (z) {
            ToolbarAndCommentShowCtrlManager toolbarAndCommentShowCtrlManager = new ToolbarAndCommentShowCtrlManager();
            toolbarAndCommentShowCtrlManager.LJ();
            interactivityContext.yl0().LIZLLL(toolbarAndCommentShowCtrlManager);
        }
        if (C07QV.LIZ()) {
            interactivityContext.getDiggContext().LIZJ(AFLambdaS330S0000000_32.get$arr$(180));
            interactivityContext.ur().LIZJ(AFLambdaS330S0000000_32.get$arr$(181));
            interactivityContext.Fq().LIZJ(AFLambdaS330S0000000_32.get$arr$(182));
        } else {
            interactivityContext.getDiggContext().LIZLLL(new C1709906g2());
            interactivityContext.ur().LIZLLL(((IHighlightService) ServiceManager.LJIIJ(IHighlightService.class)).createHighlightContext());
            interactivityContext.Fq().LIZLLL(new C1585850rGG());
        }
        InterfaceC1702506eq interfaceC1702506eq = (InterfaceC1702506eq) interactivityContext.Z.LIZ(interactivityContext, InteractivityContext.v1[10]);
        C1585640rFv c1585640rFv = new C1585640rFv();
        c1585640rFv.LIZLLL = roomContext;
        c1585640rFv.LJ = context;
        c1585640rFv.LJFF = dataCenter;
        ALogger.d("PSOperatePanel", "init PSPanelItemManager");
        c1585640rFv.LJII = RxBus.LIZJ().LIZIZ(C1578470r4M.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1585640rFv, 474), 349), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(233), 349));
        interfaceC1702506eq.LIZLLL(c1585640rFv);
        final CompositeDisposable compositeDisposable = interactivityContext.u1;
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (liveRoomBackendUtils3 = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
            InterfaceC1162204Zt<Room> room = roomContext.getRoom();
            if (room != null && (value = room.getValue()) != null) {
                roomId2 = value.getRoomId();
            } else {
                roomId2 = 0;
            }
            ALambdaS151S0400000_32 aLambdaS151S0400000_32 = new ALambdaS151S0400000_32(roomContext, interactivityContext, compositeDisposable, dataCenter, 3);
            Function3<InteractionInfoResult, BackendGeneratedData, BackendItem, Unit> function3 = new Function3<InteractionInfoResult, BackendGeneratedData, BackendItem, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.InteractivityContextInitHelper$getInteractionInfo$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InteractionInfoResult interactionInfoResult, BackendGeneratedData backendGeneratedData, BackendItem backendItem) {
                    InteractionInfoResult interactionInfoResult2 = interactionInfoResult;
                    if (interactionInfoResult2 != null) {
                        InteractivityContextInitHelper.LIZ(interactionInfoResult2, interactivityContext, roomContext, dataCenter);
                    } else {
                        InteractivityContextInitHelper.LIZLLL(roomContext, interactivityContext, compositeDisposable, dataCenter);
                    }
                    return Unit.INSTANCE;
                }
            };
            BackendSwitchConfig value5 = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
            if (value5 != null && value5.getInteractionInfo()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils3, roomId2, roomContext, InteractionInfoResult.class, aLambdaS151S0400000_32, null, function3, null, null, compositeDisposable, z2, false, false, 3152, null);
        }
        CompositeDisposable disposable = interactivityContext.u1;
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        Boolean value6 = LIVE_PS_USE_BACKEND_TOP_MESSAGE.INSTANCE.getValue();
        IRoomModuleService iRoomModuleService2 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService2 != null && (liveRoomBackendUtils2 = iRoomModuleService2.getLiveRoomBackendUtils()) != null) {
            long roomId3 = roomContext.getRoom().getValue().getRoomId();
            Intrinsics.checkNotNull(value6);
            ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils2, roomId3, roomContext, PSTopMessagePayload.class, new ALambdaS863S0100000_32(value6, 202), null, new ALambdaS1008S0100000_22(interactivityContext, 1), null, null, disposable, value6.booleanValue(), false, false, 3152, null);
        }
        if (((Boolean) ((InterfaceC1702506eq) roomContext.l9.LIZ(roomContext, RoomContext.S9[35])).getValue()).booleanValue()) {
            CompositeDisposable disposable2 = interactivityContext.u1;
            Intrinsics.checkNotNullParameter(disposable2, "disposable");
            IRoomModuleService iRoomModuleService3 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService3 != null && (liveRoomBackendUtils = iRoomModuleService3.getLiveRoomBackendUtils()) != null) {
                Room value7 = roomContext.getRoom().getValue();
                if (value7 != null) {
                    roomId = value7.getRoomId();
                } else {
                    roomId = 0;
                }
                ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, roomId, roomContext, C260300A1x.class, new ALambdaS306S0300000_32(roomContext, interactivityContext, disposable2, 17), null, new ALambdaS366S0300000_32(interactivityContext, roomContext, disposable2, 1), null, null, disposable2, true, false, false, 3152, null);
            }
        }
        InterfaceC1702406ep<InterfaceC1602690rhQ> interfaceC1702406epJk1 = interactivityContext.jk1();
        IInteractivityDegradeService iInteractivityDegradeService = (IInteractivityDegradeService) ServiceManager.getService(IInteractivityDegradeService.class);
        if (iInteractivityDegradeService != null) {
            interfaceC1602690rhQCreateDegradeManager = iInteractivityDegradeService.createDegradeManager(roomContext);
        }
        interfaceC1702406epJk1.LIZLLL(interfaceC1602690rhQCreateDegradeManager);
        InterfaceC1602690rhQ value8 = interactivityContext.jk1().getValue();
        if (value8 != null) {
            value8.init();
        }
        Disposable disposableSubscribe = interactivityContext.Yk1().subscribe(new AActionS592S0100000_32(interactivityContext, 29));
        if (disposableSubscribe != null) {
            interactivityContext.u1.add(disposableSubscribe);
        }
        int i = C1585590rFq.LIZ;
        Boolean boolLIZ = InterfaceC1584170rDY.LIZJ.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        boolLIZ.booleanValue();
        if (PublicScreenABHelper.LJIIIIZZ(roomContext.isAnchor().getValue().booleanValue()).LJFF) {
            if (C07QV.LIZ()) {
                ((InterfaceC1702506eq) interactivityContext.h.LIZ(interactivityContext, InteractivityPlatformContext.f6564O[6])).LIZJ(new ALambdaS863S0100000_32(roomContext, 199));
            } else {
                InterfaceC1702506eq interfaceC1702506eq2 = (InterfaceC1702506eq) interactivityContext.h.LIZ(interactivityContext, InteractivityPlatformContext.f6564O[6]);
                PersonalizedChannelUplinkManager personalizedChannelUplinkManager = new PersonalizedChannelUplinkManager(roomContext);
                personalizedChannelUplinkManager.LIZ();
                interfaceC1702506eq2.LIZLLL(personalizedChannelUplinkManager);
                return interactivityContext;
            }
        }
        return interactivityContext;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityService
    public InterfaceC1587280rIZ createPublicScreenAdjuster(DataCenter dataCenter, RoomContext roomDataContext, InterfaceC1593430rSU iInteractUIContext, InterfaceC1593290rSG publicScreenContainer) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomDataContext, "roomDataContext");
        Intrinsics.checkNotNullParameter(iInteractUIContext, "iInteractUIContext");
        Intrinsics.checkNotNullParameter(publicScreenContainer, "publicScreenContainer");
        return new TextMessageAdjuster(dataCenter, roomDataContext, iInteractUIContext, publicScreenContainer);
    }
}
