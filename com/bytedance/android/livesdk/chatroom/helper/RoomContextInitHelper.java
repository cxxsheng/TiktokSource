package com.bytedance.android.livesdk.chatroom.helper;

import X.AbstractC1591800rPr;
import X.C06GV;
import X.C06H3;
import X.C06MR;
import X.C06UT;
import X.C06XV;
import X.C07A5;
import X.C07LB;
import X.C07QV;
import X.C1461740o25;
import X.C1479200oUF;
import X.C1486650ogG;
import X.C1566205xx;
import X.C1579260r5d;
import X.C1591070rOg;
import X.C1591370rPA;
import X.C1591380rPB;
import X.C1591790rPq;
import X.C1591820rPt;
import X.C1597480rZ1;
import X.C1622200sCt;
import X.C1627350sLC;
import X.C1627510sLS;
import X.C1689906co;
import X.C1756906nc;
import X.C1797806uD;
import X.C183Q;
import X.C18B2;
import X.C265150AKo;
import X.C312280C5v;
import X.C314170CDc;
import X.C635910OqA;
import X.C639420Ovp;
import X.C787200Unb;
import X.C951570alE;
import X.InterfaceC1456140nt3;
import X.InterfaceC1458510nws;
import X.InterfaceC1591830rPu;
import X.InterfaceC1639350seY;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC1936107bQ;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.room.api.panel.IPanelService;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.InteractionWidgetPosTransformer;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.dsl.DSLContainerDynamicProxy;
import com.bytedance.android.livesdk.chatroom.progressbar.utils.LivePlaybackContext;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.dynamic.IDynamicService;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitor.PublicScreenTraceMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.InputConstantNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.InputDescNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.InputValueNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeIndicatorNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeValueNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomIndicatorNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatConstantNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatDescNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.service.monitor.EventName;
import com.bytedance.android.livesdk.interactivity.service.monitor.MonitorEvent;
import com.bytedance.android.livesdk.interactivity.service.monitor.UploadMode;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS277S0300000_2;
import kotlin.jvm.internal.ALambdaS278S0300000_3;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS836S0100000_5;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS90S0210000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes27.dex */
public final class RoomContextInitHelper {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(final RoomContext roomContext, final Context context, final DataCenter dataCenter, final boolean z) {
        IUserServiceV2 iUserServiceV2;
        Object objCreateUserContext;
        C1627510sLS c1627510sLS;
        IPanelService iPanelService;
        C1627510sLS c1627510sLSCreatePanelManager;
        Room room;
        ShortTermIndicatorConfig shortTermIndicatorConfig;
        Map<Integer, C265150AKo> map;
        Intrinsics.checkNotNullParameter(roomContext, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (C07QV.LIZ()) {
            roomContext.zl1().LIZJ(new ALambdaS863S0100000_32(dataCenter, 79));
        } else {
            roomContext.zl1().LIZLLL(dataCenter);
        }
        C1627350sLC c1627350sLC = new C1627350sLC();
        if (new SSettingKey<Boolean>() { // from class: X.0OoE
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && new SSettingKey<Boolean>() { // from class: X.0rPo
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (room = (Room) dataCenter.get("data_room", (String) null)) != null && (shortTermIndicatorConfig = room.shortTermIndicatorConfig) != null && (map = shortTermIndicatorConfig.LIZIZ) != null) {
            c1627350sLC.f = map;
        }
        roomContext.Om1().LIZJ(new ALambdaS863S0100000_32(c1627350sLC, 78));
        roomContext.Nm1().LIZJ(new ALambdaS557S0200000_32(context, roomContext, 11));
        if (!C06UT.LIZ()) {
            LIZJ(roomContext, dataCenter);
        }
        roomContext.gm1().LIZJ(AFLambdaS299S0000000_3.get$arr$(87));
        C951570alE c951570alE = roomContext.o3;
        KProperty<?>[] kPropertyArr = MiddlewareRoomContext.z8;
        ((InterfaceC1702506eq) c951570alE.LIZ(roomContext, kPropertyArr[71])).LIZJ(new ALambdaS557S0200000_32(roomContext, dataCenter, 12));
        if ((PlatformExpUtils.LIZJ().LJIIJ() || C1597480rZ1.LIZ.LIZ()) && !PlatformExpUtils.LIZIZ()) {
            ((InterfaceC1702506eq) roomContext.Z5.LIZ(roomContext, kPropertyArr[174])).LIZJ(new ALambdaS528S0200000_3(dataCenter, roomContext, 14));
        }
        roomContext.bn1().LIZJ(AFLambdaS330S0000000_32.get$arr$(64));
        roomContext.nm1().LIZJ(AFLambdaS299S0000000_3.get$arr$(89));
        if (!z && C1622200sCt.LIZ(dataCenter)) {
            roomContext.Wm1().LIZJ(new ALambdaS278S0300000_3(context, roomContext, dataCenter, 3));
            roomContext.nl1().LIZJ(new ALambdaS834S0100000_3(roomContext, 82));
            roomContext.Vm1().LIZJ(new ALambdaS834S0100000_3(roomContext, 83));
        } else if (NewCommonSlotOpt.LIZIZ()) {
            roomContext.ml1().LIZJ(new ALambdaS90S0210000_32(context, dataCenter, z, 0));
            roomContext.nl1().LIZJ(new ALambdaS834S0100000_3(roomContext, 72));
            roomContext.Vm1().LIZJ(new ALambdaS834S0100000_3(roomContext, 73));
        }
        IAnimationScheduler.LLJILJIL.getClass();
        if (IAnimationScheduler.Companion.LIZJ()) {
            ((InterfaceC1702506eq) roomContext.H2.LIZ(roomContext, kPropertyArr[67])).LIZJ(new ALambdaS834S0100000_3(dataCenter, 74));
        }
        ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).installKtvContext(dataCenter);
        if (C1689906co.LIZ().booleanValue()) {
            ((InterfaceC1702506eq) roomContext.b1.LIZ(roomContext, kPropertyArr[46])).LIZJ(new ALambdaS834S0100000_3(dataCenter, 75));
        }
        roomContext.xm1().LIZJ(AFLambdaS302S0000000_6.get$arr$(218));
        ((InterfaceC1702506eq) roomContext.G4.LIZ(roomContext, kPropertyArr[101])).LIZJ(new ALambdaS836S0100000_5(roomContext, 2));
        if (C07QV.LIZ()) {
            roomContext.in1().LIZJ(new ALambdaS837S0100000_6(dataCenter, 183));
            roomContext.hn1().LIZJ(new ALambdaS837S0100000_6(dataCenter, 184));
            roomContext.qn1().LIZJ(AFLambdaS330S0000000_32.get$arr$(60));
            ((InterfaceC1702506eq) roomContext.h5.LIZ(roomContext, kPropertyArr[128])).LIZJ(AFLambdaS299S0000000_3.get$arr$(86));
        } else {
            roomContext.in1().LIZLLL(new C312280C5v(dataCenter));
            roomContext.hn1().LIZLLL(new C314170CDc(dataCenter));
            roomContext.qn1().LIZLLL(new DelegateWidgetLoadTaskScheduler());
            InterfaceC1702506eq interfaceC1702506eq = (InterfaceC1702506eq) roomContext.h5.LIZ(roomContext, kPropertyArr[128]);
            C06H3 c06h3LJIIL = C1756906nc.LJIIL();
            interfaceC1702506eq.LIZLLL(c06h3LJIIL != null ? c06h3LJIIL.LIZJ() : null);
        }
        roomContext.go1().LIZLLL(new C639420Ovp());
        if (C1797806uD.LIZ() && z) {
            InterfaceC1702406ep<InterfaceC1456140nt3> interfaceC1702406epXn1 = roomContext.Xn1();
            ViewModel viewModelProvideStatusPanelContext = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).fetchAnchorStatusPanelService().provideStatusPanelContext(context, dataCenter);
            Intrinsics.checkNotNull(viewModelProvideStatusPanelContext, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.api.IAnchorPerfMonitor");
            interfaceC1702406epXn1.LIZLLL(viewModelProvideStatusPanelContext);
        }
        AnchorMainPostOptUtils.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.helper.RoomContextInitHelper$initialize$21
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    roomContext.dl1().LIZJ(new ALambdaS834S0100000_3(dataCenter, 76));
                    if (C06GV.LIZ.getValue().booleanValue() && dataCenter.get("data_live_mode", (String) LiveMode.VIDEO) != LiveMode.SCREEN_RECORD) {
                        roomContext.cl1().LIZJ(new ALambdaS834S0100000_3(dataCenter, 77));
                    }
                }
                C1479200oUF c1479200oUF = C1479200oUF.LIZ;
                c1479200oUF.startRecord("interactivity_context_init");
                roomContext.Sl1().LIZJ(new ALambdaS278S0300000_3(context, roomContext, dataCenter, 1));
                RoomContext roomContext2 = roomContext;
                ((InterfaceC1702506eq) roomContext2.k.LIZ(roomContext2, MiddlewareRoomContext.z8[2])).LIZJ(new ALambdaS278S0300000_3(roomContext, dataCenter, context, 2));
                C06XV.LIZ(context, roomContext, dataCenter);
                c1479200oUF.LIZ("interactivity_context_init");
            }
        }, "interactivityContext", false);
        if (C07QV.LIZ()) {
            roomContext.jo1().LIZJ(new ALambdaS863S0100000_32(roomContext, 80));
        } else {
            roomContext.jo1().LIZLLL(C1579260r5d.LIZ(C1461740o25.LJFF(roomContext.getRoom().getValue().getRoomId(), roomContext), AFLambdaS330S0000000_32.get$arr$(62)));
        }
        ((InterfaceC1702506eq) roomContext.F8.LIZ(roomContext, RoomContext.S9[5])).LIZLLL(C1579260r5d.LIZ(C1461740o25.LJFF(roomContext.getRoom().getValue().getRoomId(), roomContext), AFLambdaS328S0000000_30.get$arr$(380)));
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Olz
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        AnchorMainPostOptUtils.postWithConfig(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.helper.RoomContextInitHelper$initialize$25
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean d = false;

            @Override // java.lang.Runnable
            public final void run() {
                C1479200oUF c1479200oUF = C1479200oUF.LIZ;
                c1479200oUF.startRecord("strategy_context_init");
                IDynamicStrategyService iDynamicStrategyService = (IDynamicStrategyService) ServiceManager.getService(IDynamicStrategyService.class);
                if (iDynamicStrategyService != null) {
                    RoomContext roomContext2 = roomContext;
                    DataCenter dataCenter2 = dataCenter;
                    roomContext2.Cl1().LIZJ(new ALambdaS528S0200000_3(iDynamicStrategyService, dataCenter2, 9));
                    ((InterfaceC1702506eq) roomContext2.r6.LIZ(roomContext2, MiddlewareRoomContext.z8[193])).LIZJ(new ALambdaS528S0200000_3(dataCenter2, roomContext2, 10));
                }
                c1479200oUF.LIZ("strategy_context_init");
                IDynamicService iDynamicService = (IDynamicService) ServiceManager.getService(IDynamicService.class);
                if (iDynamicService != null) {
                    iDynamicService.initRoomContext(context, roomContext, dataCenter, this.d);
                }
            }
        }, "dynamicStrategy", value.booleanValue());
        InterfaceC1702406ep<InterfaceC1591830rPu> interfaceC1702406epTl1 = roomContext.Tl1();
        InteractivityMonitor interactivityMonitor = new InteractivityMonitor(System.currentTimeMillis());
        if (interactivityMonitor.LJI) {
            C1591370rPA c1591370rPA = C1591370rPA.LIZIZ;
            EventName eventName = EventName.PublicScreenRoomStatMonitorEvent;
            c1591370rPA.getClass();
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            c1591370rPA.LIZ = eventName;
            UploadMode uploadMode = UploadMode.ROOM_QUIT;
            C1591790rPq c1591790rPq = new C1591790rPq(eventName, uploadMode);
            c1591790rPq.LJ(PSRoomStatValueNode.TotalMsgCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.TotalEnqueueCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.TotalShowCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.TotalScrollCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.TotalFoldCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.TotalFloatCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.TotalOvertimeDrop.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.TotalOverlimitDrop.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.HistoryMessageFetchCostTime.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.ReceiveHistoryMsgCostTime.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.ReceiveRealtimeMsgCostTime.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.ReceiveBackendTopMsgCostTime.getValueNodeName(), true);
            c1591790rPq.LIZLLL(PSRoomIndicatorNode.PortraitCommentPanelShowDelay.getIndicatorName(), true);
            c1591790rPq.LIZLLL(PSRoomIndicatorNode.LandscapeCommentPanelShowDelay.getIndicatorName(), true);
            c1591790rPq.LIZLLL(PSRoomIndicatorNode.PortraitAdminDanmakuShowDelay.getIndicatorName(), true);
            c1591790rPq.LIZLLL(PSRoomIndicatorNode.PortraitPrivilegeDanmakuShowDelay.getIndicatorName(), true);
            c1591790rPq.LIZLLL(PSRoomIndicatorNode.PortraitLongClickCommentPanelShowDelay.getIndicatorName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.ChatMessageReceiveCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.ChatMessageShowCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.GiftMessageReceiveCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.GiftMessageShowCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.SystemMessageReceiveCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.SystemMessageShowCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.LandscapeDanmakuReceiveCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.LandscapeDanmakuShowCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.PortraitDanmakuReceiveCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.PortraitDanmakuShowCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.PaidDanmakuReceiveCount.getValueNodeName(), true);
            c1591790rPq.LJ(PSRoomStatValueNode.PaidDanmakuShowCount.getValueNodeName(), true);
            c1591790rPq.LIZIZ(PSRoomStatConstantNode.FirstMessageShowDelay.getNodeName(), true);
            c1591790rPq.LIZJ(PSRoomStatDescNode.PublicScreenShowStatus.getDescName(), "component_not_load", true);
            c1591790rPq.LIZJ(PSRoomStatDescNode.PublicScreenReceiveFirstMessageType.getDescName(), null, true);
            c1591790rPq.LIZ(new AbstractC1591800rPr() { // from class: X.0rPK
                public final int LIZ = 8000;
                public final int LIZIZ = 5000;
                public final int LIZJ = ReportExperiment.REPORT_RANDOM_MAX;
                public final int LIZLLL = 3000;
                public final int LJ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

                @Override // X.AbstractC1591800rPr
                public final void LIZ(MonitorEvent event) {
                    String str;
                    Long longOrNull;
                    IRoom value2;
                    InterfaceC1591810rPs roomDataContext;
                    InterfaceC1162204Zt<IRoom> room2;
                    Intrinsics.checkNotNullParameter(event, "event");
                    String key = PSRoomStatConstantNode.FirstMessageShowDelay.getNodeName();
                    event.getClass();
                    Intrinsics.checkNotNullParameter(key, "key");
                    C1591900rQ1 c1591900rQ1 = event.LIZIZ().get(key);
                    if (c1591900rQ1 != null && (str = c1591900rQ1.LIZIZ) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                        long jLongValue = longOrNull.longValue();
                        if (jLongValue >= C1591480rPL.LIZ.getValue().LIZ()) {
                            int i = this.LIZ;
                            if (jLongValue < i) {
                                i = this.LIZIZ;
                                if (jLongValue < i) {
                                    i = this.LIZJ;
                                    if (jLongValue < i) {
                                        i = this.LIZLLL;
                                        if (jLongValue < i) {
                                            i = this.LJ;
                                            if (jLongValue < i) {
                                                i = 0;
                                            }
                                        }
                                    }
                                }
                            }
                            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room2 = roomDataContext.getRoom()) != null) {
                                value2 = room2.getValue();
                            } else {
                                value2 = null;
                            }
                            C944720aaB c944720aaBLIZ = com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor.LIZ(InteractivityMonitor.Event.PublicScreenFirstShowError, value2, null);
                            c944720aaBLIZ.LIZJ(String.valueOf(i));
                            c944720aaBLIZ.LJIIIZ(jLongValue);
                            c944720aaBLIZ.LIZ().LIZ();
                        }
                    }
                }
            });
            c1591790rPq.LIZ(new AbstractC1591800rPr() { // from class: X.0rPI
                public final float LIZ = 1.0f;
                public final float LIZIZ = 0.3f;
                public final float LIZJ = 0.2f;
                public final float LIZLLL = 0.1f;

                /* JADX WARN: Removed duplicated region for block: B:17:0x005b A[PHI: r4
                  0x005b: PHI (r4v2 float) = (r4v1 float), (r4v5 float), (r4v6 float), (r4v7 float) binds: [B:10:0x0047, B:12:0x004d, B:14:0x0053, B:16:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.AbstractC1591800rPr
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.bytedance.android.livesdk.interactivity.service.monitor.MonitorEvent r10) throws org.json.JSONException {
                    /*
                        r9 = this;
                        java.lang.String r0 = "event"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode r0 = com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode.TotalMsgCount
                        java.lang.String r0 = r0.getValueNodeName()
                        java.lang.Long r3 = r10.LIZJ(r0)
                        com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode r0 = com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode.TotalShowCount
                        java.lang.String r0 = r0.getValueNodeName()
                        java.lang.Long r5 = r10.LIZJ(r0)
                        if (r3 == 0) goto La8
                        if (r5 == 0) goto La8
                        X.0rPL r0 = X.C1591480rPL.LIZ
                        java.lang.Object r0 = r0.getValue()
                        X.0IQY r0 = (X.C0IQY) r0
                        float r4 = r0.LIZIZ()
                        long r6 = r3.longValue()
                        r1 = 0
                        int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                        if (r0 <= 0) goto La8
                        long r6 = r5.longValue()
                        float r8 = (float) r6
                        long r6 = r3.longValue()
                        float r0 = (float) r6
                        float r8 = r8 / r0
                        int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                        if (r0 > 0) goto La8
                        float r6 = r9.LIZ
                        r4 = 0
                        int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                        if (r0 == 0) goto L5b
                        float r4 = r9.LIZLLL
                        int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                        if (r0 <= 0) goto L5b
                        float r4 = r9.LIZJ
                        int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                        if (r0 <= 0) goto L5b
                        float r4 = r9.LIZIZ
                        int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                        if (r0 > 0) goto L5c
                    L5b:
                        r6 = r4
                    L5c:
                        org.json.JSONObject r7 = new org.json.JSONObject
                        r7.<init>()
                        java.lang.String r4 = "show_rate"
                        java.lang.String r0 = java.lang.String.valueOf(r8)
                        r7.put(r4, r0)
                        java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
                        com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                        com.bytedance.android.livesdk.chatroom.IRoomContextService r0 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r0
                        r4 = 0
                        if (r0 == 0) goto La9
                        X.0rPs r0 = r0.getRoomDataContext(r4, r1)
                        if (r0 == 0) goto La9
                        X.04Zt r0 = r0.getRoom()
                        if (r0 == 0) goto La9
                        java.lang.Object r1 = r0.getValue()
                        com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r1
                    L87:
                        com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor$Event r0 = com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor.Event.PublicScreenRoomExposureError
                        X.0aaB r1 = com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor.LIZ(r0, r1, r4)
                        java.lang.String r0 = java.lang.String.valueOf(r6)
                        r1.LIZJ(r0)
                        r1.LJIIJ(r7)
                        java.lang.String r0 = "show_message"
                        r1.LJIIIIZZ(r5, r0)
                        java.lang.String r0 = "total_message"
                        r1.LJIIIIZZ(r3, r0)
                        com.bytedance.android.live.core.monitor.LiveMonitor r0 = r1.LIZ()
                        r0.LIZ()
                    La8:
                        return
                    La9:
                        r1 = r4
                        goto L87
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1591450rPI.LIZ(com.bytedance.android.livesdk.interactivity.service.monitor.MonitorEvent):void");
                }
            });
            C1591820rPt.LJI(c1591790rPq.LJFF());
            C1591380rPB c1591380rPB = C1591380rPB.LIZIZ;
            EventName eventName2 = EventName.PublicScreenRealtimeMonitorEvent;
            c1591380rPB.getClass();
            Intrinsics.checkNotNullParameter(eventName2, "eventName");
            c1591380rPB.LIZ = eventName2;
            C1591790rPq c1591790rPq2 = new C1591790rPq(eventName2, UploadMode.LOOP);
            c1591790rPq2.LJ(PSRealtimeValueNode.MsgCount.getValueNodeName(), true);
            c1591790rPq2.LJ(PSRealtimeValueNode.EnqueueCount.getValueNodeName(), true);
            c1591790rPq2.LJ(PSRealtimeValueNode.ShowCount.getValueNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.SelfMsgShowDelayAvg.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.SelfCommentSendSuccessDelayAvg.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.SelfCommentShowDelayAvg.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.ScrollShowDelayAvg.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.ScrollDispatchAndShowDelayAvg.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.BindAvgConsume.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.AsyncRendConsume.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.MessageRendTextConsume.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.MessageRendTextSuccessRate.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.FloatShowDelayAvg.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.ChatMessageShowDelay.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.GiftMessageShowDelay.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.SystemMessageShowDelay.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.OtherMessageShowDelay.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.PortraitDanmakuShowDelay.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.HighPriorityShowDelay.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.NormalPriorityShowDelay.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.LowPriorityShowDelay.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.LandscapeDanmakuShowDelay.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.LandscapeDanmakuDispatchAndShowDelay.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.LandscapeChatDanmakuShowDelay.getIndicatorNodeName(), true);
            c1591790rPq2.LIZLLL(PSRealtimeIndicatorNode.LandscapeGiftDanmakuShowDelay.getIndicatorNodeName(), true);
            c1591790rPq2.LIZ(new AbstractC1591800rPr() { // from class: X.0rPJ
                public final float LIZ = 1.0f;
                public final float LIZIZ = 0.1f;
                public final float LIZJ = 0.05f;

                /* JADX WARN: Removed duplicated region for block: B:15:0x0055 A[PHI: r1
                  0x0055: PHI (r1v2 float) = (r1v1 float), (r1v9 float), (r1v10 float) binds: [B:10:0x0047, B:12:0x004d, B:14:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.AbstractC1591800rPr
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.bytedance.android.livesdk.interactivity.service.monitor.MonitorEvent r10) throws org.json.JSONException {
                    /*
                        r9 = this;
                        java.lang.String r0 = "event"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeValueNode r0 = com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeValueNode.ShowCount
                        java.lang.String r0 = r0.getValueNodeName()
                        java.lang.Long r6 = r10.LIZJ(r0)
                        com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeValueNode r0 = com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeValueNode.MsgCount
                        java.lang.String r0 = r0.getValueNodeName()
                        java.lang.Long r5 = r10.LIZJ(r0)
                        X.0rPL r0 = X.C1591480rPL.LIZ
                        java.lang.Object r0 = r0.getValue()
                        X.0IQY r0 = (X.C0IQY) r0
                        float r8 = r0.LIZJ()
                        if (r5 == 0) goto La2
                        if (r6 == 0) goto La2
                        long r1 = r5.longValue()
                        r3 = 0
                        int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                        if (r0 <= 0) goto La2
                        long r0 = r6.longValue()
                        float r2 = (float) r0
                        long r0 = r5.longValue()
                        float r7 = (float) r0
                        float r2 = r2 / r7
                        int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                        if (r0 > 0) goto La2
                        float r7 = r9.LIZ
                        r1 = 0
                        int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                        if (r0 == 0) goto L55
                        float r1 = r9.LIZJ
                        int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                        if (r0 <= 0) goto L55
                        float r1 = r9.LIZIZ
                        int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                        if (r0 > 0) goto L56
                    L55:
                        r7 = r1
                    L56:
                        org.json.JSONObject r8 = new org.json.JSONObject
                        r8.<init>()
                        java.lang.String r1 = "show_rate"
                        java.lang.String r0 = java.lang.String.valueOf(r2)
                        r8.put(r1, r0)
                        java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
                        com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                        com.bytedance.android.livesdk.chatroom.IRoomContextService r0 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r0
                        r2 = 0
                        if (r0 == 0) goto La3
                        X.0rPs r0 = r0.getRoomDataContext(r2, r3)
                        if (r0 == 0) goto La3
                        X.04Zt r0 = r0.getRoom()
                        if (r0 == 0) goto La3
                        java.lang.Object r1 = r0.getValue()
                        com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r1
                    L81:
                        com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor$Event r0 = com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor.Event.PublicScreenRealtimeExposureError
                        X.0aaB r1 = com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor.LIZ(r0, r1, r2)
                        java.lang.String r0 = java.lang.String.valueOf(r7)
                        r1.LIZJ(r0)
                        r1.LJIIJ(r8)
                        java.lang.String r0 = "show_count"
                        r1.LJIIIIZZ(r6, r0)
                        java.lang.String r0 = "total_count"
                        r1.LJIIIIZZ(r5, r0)
                        com.bytedance.android.live.core.monitor.LiveMonitor r0 = r1.LIZ()
                        r0.LIZ()
                    La2:
                        return
                    La3:
                        r1 = r2
                        goto L81
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1591460rPJ.LIZ(com.bytedance.android.livesdk.interactivity.service.monitor.MonitorEvent):void");
                }
            });
            C1591820rPt.LJI(c1591790rPq2.LJFF());
            C1591070rOg c1591070rOg = C1591070rOg.LIZIZ;
            EventName eventName3 = EventName.InputPanelMonitorEvent;
            c1591070rOg.getClass();
            Intrinsics.checkNotNullParameter(eventName3, "eventName");
            c1591070rOg.LIZ = eventName3;
            C1591790rPq c1591790rPq3 = new C1591790rPq(eventName3, uploadMode);
            c1591790rPq3.LJ(InputValueNode.ClickComment.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.ClickSend.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.DialogPopup.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.SendChat.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.SendAudio.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.SendAdminDanmaku.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.SendPrivilegeDanmaku.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.SendChatSuccess.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.SendAudioSuccess.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.SendAdminDanmakuSuccess.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.SendPrivilegeDanmakuSuccess.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.PortraitClickSendCount.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.PortraitChatApiTriggerCount.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.PortraitChatApiSuccessCount.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.PortraitSelfChatShowCount.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.LandscapeClickSendCount.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.LandscapeChatApiTriggerCount.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.LandscapeChatApiSuccessCount.getValueNodeName(), true);
            c1591790rPq3.LJ(InputValueNode.LandscapeSelfChatShowCount.getValueNodeName(), true);
            c1591790rPq3.LIZIZ(InputConstantNode.InputLoadTime.getNodeName(), true);
            c1591790rPq3.LIZIZ(InputConstantNode.InputPrepareViewTime.getNodeName(), true);
            c1591790rPq3.LIZIZ(InputConstantNode.InputShowCostTime.getNodeName(), true);
            c1591790rPq3.LIZJ(InputDescNode.CommentInterceptReason.getDescNodeName(), null, true);
            c1591790rPq3.LIZJ(InputDescNode.SendInterceptReason.getDescNodeName(), null, true);
            c1591790rPq3.LIZJ(InputDescNode.LastSubTab.getDescNodeName(), null, true);
            C1591820rPt.LJI(c1591790rPq3.LJFF());
            PublicScreenTraceMonitor monitor = PublicScreenTraceMonitor.LIZ;
            Intrinsics.checkNotNullParameter(monitor, "monitor");
            if (interactivityMonitor.LJI && !((ArrayList) interactivityMonitor.LIZLLL).contains(monitor)) {
                ((ArrayList) interactivityMonitor.LIZLLL).add(monitor);
            }
        }
        InterfaceC1702406ep<InterfaceC1591830rPu> interfaceC1702406epTl12 = roomContext.Tl1();
        if (PublicScreenABHelper.LJJIIJZLJL.LIZ) {
            C1591820rPt.LIZ = interfaceC1702406epTl12;
        }
        interfaceC1702406epTl1.LIZLLL(interactivityMonitor);
        if (C07QV.LIZ()) {
            if (C635910OqA.LIZ()) {
                roomContext.Al1().LIZJ(AFLambdaS330S0000000_32.get$arr$(63));
            }
        } else if (C635910OqA.LIZ()) {
            roomContext.Al1().LIZLLL(new C18B2());
        }
        roomContext.kl1().LIZJ(new ALambdaS528S0200000_3(dataCenter, roomContext, 11));
        ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).initFloatingBannerManager(context, roomContext, dataCenter);
        C951570alE c951570alE2 = roomContext.W5;
        KProperty<?>[] kPropertyArr2 = MiddlewareRoomContext.z8;
        ((InterfaceC1702506eq) c951570alE2.LIZ(roomContext, kPropertyArr2[172])).LIZJ(new ALambdaS528S0200000_3(dataCenter, roomContext, 12));
        ((InterfaceC1702506eq) roomContext.Y5.LIZ(roomContext, kPropertyArr2[173])).LIZJ(new ALambdaS528S0200000_3(dataCenter, roomContext, 13));
        ((InterfaceC1702506eq) roomContext.f6252t.LIZ(roomContext, kPropertyArr2[11])).LIZLLL(C1579260r5d.LIZ(C1461740o25.LJFF(roomContext.getRoom().getValue().getRoomId(), roomContext), AFLambdaS312S0000000_15.get$arr$(126)));
        InterfaceC1702506eq interfaceC1702506eq2 = (InterfaceC1702506eq) roomContext.v.LIZ(roomContext, kPropertyArr2[13]);
        LivePlaybackContext livePlaybackContext = new LivePlaybackContext(dataCenter, roomContext);
        livePlaybackContext.al1();
        interfaceC1702506eq2.LIZLLL(livePlaybackContext);
        ILoginGuideService iLoginGuideService = (ILoginGuideService) ServiceManager.getService(ILoginGuideService.class);
        C07LB c07lbCreateAutoLoginGuideLauncher = iLoginGuideService != null ? iLoginGuideService.createAutoLoginGuideLauncher(dataCenter) : null;
        if ((c07lbCreateAutoLoginGuideLauncher instanceof ViewModel) && c07lbCreateAutoLoginGuideLauncher != null) {
            ((InterfaceC1702506eq) roomContext.B6.LIZ(roomContext, kPropertyArr2[203])).LIZLLL(c07lbCreateAutoLoginGuideLauncher);
        }
        ((InterfaceC1702506eq) roomContext.H4.LIZ(roomContext, kPropertyArr2[102])).LIZJ(AFLambdaS299S0000000_3.get$arr$(88));
        ((InterfaceC1702506eq) roomContext.z6.LIZ(roomContext, kPropertyArr2[201])).LIZJ(new ALambdaS834S0100000_3(roomContext, 78));
        roomContext.gl1().LIZJ(new ALambdaS834S0100000_3(dataCenter, 79));
        roomContext.em1().LIZJ(new ALambdaS834S0100000_3(dataCenter, 80));
        if (C787200Unb.LIZ()) {
            AnchorMainPostOptUtils.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.helper.RoomContextInitHelper$initialize$37
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure;
                    RoomContext roomContext2 = roomContext;
                    Context context2 = context;
                    DataCenter dataCenter2 = dataCenter;
                    try {
                        roomContext2.Bl1().LIZJ(new ALambdaS547S0200000_22(context2, dataCenter2, 90));
                        if (C787200Unb.LIZIZ()) {
                            DSLContainerDynamicProxy.LJFF = C06MR.LIZ;
                            roomContext2.eo1().LIZJ(new ALambdaS834S0100000_3(dataCenter2, 81));
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.ch.h.RoomContextInitHelper$initialize$37", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        SafetyGuard.ensureNotReachHere(thM1869exceptionOrNullimpl, "SliceLoadError");
                    }
                }
            }, "dsl-manager", false);
        }
        ((InterfaceC1702506eq) roomContext.L9.LIZ(roomContext, RoomContext.S9[59])).LIZJ(new ALambdaS861S0100000_30(roomContext, 662));
        if (!roomContext.pm1().hasValue() && (iPanelService = (IPanelService) ServiceManager.getService(IPanelService.class)) != null && (c1627510sLSCreatePanelManager = iPanelService.createPanelManager(roomContext)) != null) {
            roomContext.pm1().LIZLLL(c1627510sLSCreatePanelManager);
        }
        if (!UserSetting.LIZIZ() || roomContext.en1().hasValue() || (iUserServiceV2 = (IUserServiceV2) ServiceManager.getService(IUserServiceV2.class)) == null || (objCreateUserContext = iUserServiceV2.createUserContext(dataCenter, roomContext)) == null) {
            return;
        }
        if ((objCreateUserContext instanceof C1627510sLS) && (c1627510sLS = (C1627510sLS) objCreateUserContext) != null) {
            C183Q.LIZ(C07A5.class, c1627510sLS);
        }
        roomContext.en1().LIZLLL(objCreateUserContext);
    }

    @JvmStatic
    public static final void LIZJ(RoomContext roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomContext, "<this>");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1479200oUF c1479200oUF = C1479200oUF.LIZ;
        c1479200oUF.startRecord("revenue_room_ready");
        InterfaceC1936107bQ value = roomContext.to1().getValue();
        if (value != null) {
            ((InterfaceC1702506eq) roomContext.i.LIZ(roomContext, MiddlewareRoomContext.z8[0])).LIZJ(new ALambdaS528S0200000_3(dataCenter, value, 15));
            InterfaceC1702506eq interfaceC1702506eq = (InterfaceC1702506eq) roomContext.D8.LIZ(roomContext, RoomContext.S9[3]);
            InterfaceC1458510nws interfaceC1458510nwsLIZ = C1486650ogG.LIZ(value, InterfaceC1639350seY.class);
            Intrinsics.checkNotNull(interfaceC1458510nwsLIZ);
            InteractionWidgetPosTransformer interactionWidgetPosTransformer = new InteractionWidgetPosTransformer((InterfaceC1639350seY) interfaceC1458510nwsLIZ, dataCenter);
            interactionWidgetPosTransformer.LIZ();
            interfaceC1702506eq.LIZLLL(interactionWidgetPosTransformer);
        }
        c1479200oUF.LIZ("revenue_room_ready");
    }

    public static void LIZIZ(Context context, RoomContext roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomContext, "<this>");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        roomContext.mo1().LIZJ(new ALambdaS277S0300000_2(roomContext, dataCenter, context, 0));
        roomContext.to1().LIZJ(new ALambdaS833S0100000_2(roomContext, 70));
    }
}
