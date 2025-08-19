package com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.room;

import X.AbstractC1132304Og;
import X.C04I5;
import X.C04I8;
import X.C04IA;
import X.C04IB;
import X.C04IH;
import X.C04IW;
import X.C04IX;
import X.C04J0;
import X.C04J2;
import X.C04J8;
import X.C04JD;
import X.C04K2;
import X.C04K7;
import X.C04LK;
import X.C04MX;
import X.C04NQ;
import X.C04OO;
import X.C04Q4;
import X.C04QA;
import X.C078C;
import X.C1114804Hn;
import X.C1114904Ho;
import X.C1115004Hp;
import X.C1115104Hq;
import X.C1115204Hr;
import X.C1115404Ht;
import X.C1115504Hu;
import X.C1115604Hv;
import X.C1115704Hw;
import X.C1115904Hy;
import X.C1116004Hz;
import X.C1116204Ib;
import X.C1116304Ic;
import X.C1116604If;
import X.C1117104Ik;
import X.C1120404Jr;
import X.C1121504Kc;
import X.C1121604Kd;
import X.C1121704Ke;
import X.C1131504Ny;
import X.C1132404Oh;
import X.C1136104Ps;
import X.C1136204Pt;
import X.InterfaceC1116404Id;
import X.InterfaceC1119404Jh;
import X.InterfaceC1120004Jn;
import X.InterfaceC1122804Kp;
import X.InterfaceC282640Avj;
import Y.AObjectS142S0100000_2;
import Y.AObjectS295S0100000_2;
import Y.AObjectS64S0200000_2;
import Y.AObserverS236S0100000_2;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.commonui.LIVE_READ_PREVIEW_LOTTERY_PARAMS_ENABLE;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.live.profile.api.IProfileService;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.room.api.ILiveExperienceProxyService;
import com.bytedance.android.live.room.discovery.drawer.behavior.LiveMoreEntranceClientAiModeHelper;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.event.PreloadRoomReadyEvent;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.stats.ToolbarLoadTimeStatsVM;
import com.bytedance.android.livesdk.config.LIVE_ROOM_ENABLE_INTERCEPT_CLOSE_ROOM;
import com.bytedance.android.livesdk.dislike.tip.RoomOptimizeRecommendTipHelper;
import com.bytedance.android.livesdk.feedback.LiveRoomFeedbackWidget;
import com.bytedance.android.livesdk.interactivity.api.IDiggService;
import com.bytedance.android.livesdk.live.LivePlayItemHelper;
import com.bytedance.android.livesdk.locallife.LiveLocalLifeDataViewModel;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.room.LiveScope;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.LiveRoomNewState;
import com.bytedance.android.livesdk.room.state.RoomDataType;
import com.bytedance.android.livesdk.room.state.RoomStateChangeLifecycle;
import com.bytedance.android.livesdk.room.state.WidgetLevel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.skin.SkinPreloader;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.EnterOptimizeUtil;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.RoomFlowOpt;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IToolbarHandler;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.service.ILiveCellularService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.util.LiveEnterRoomControllerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.CompletableSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public final class AbsRoomEngine implements IRoomLifecycleObserver {
    public final InterfaceC1122804Kp a;
    public final C1116204Ib b;
    public final RoomFlowOpt c;
    public final C04J2 d;
    public final C1132404Oh e;
    public long f;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "LivePlayFragment";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
    }

    public final InterfaceC1116404Id LIZIZ() {
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            return (InterfaceC1116404Id) c1116204Ib.LIZ(InterfaceC1116404Id.class);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
        DataCenter dataCenter;
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null && (dataCenter = c1116204Ib.LJIIZILJ) != null) {
            dataCenter.lambda$put$1("widget_load_start_time", Long.valueOf(SystemClock.elapsedRealtime()));
        }
        if (this.d != null) {
            SkinPreloader.fetchSkinList(false, true);
            if (C04NQ.LIZ == null) {
                synchronized (C04NQ.class) {
                    if (C04NQ.LIZ == null) {
                        C04NQ.LIZ = new C04NQ();
                    }
                }
            }
            C04NQ c04nq = C04NQ.LIZ;
            SystemClock.elapsedRealtime();
            c04nq.getClass();
        }
    }

    public final void LIZJ(RoomStateChangeLifecycle roomStateChangeLifecycle) throws Throwable {
        if (roomStateChangeLifecycle != null) {
            ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(this, 78);
            if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_VISIBLE) {
                aLambdaS833S0100000_2.invoke();
            }
            ALambdaS833S0100000_2 aLambdaS833S0100000_22 = new ALambdaS833S0100000_2(this, 79);
            if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_IN_VISIBLE) {
                aLambdaS833S0100000_22.invoke();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        C1116604If c1116604If;
        DataCenter dataCenter;
        DataCenter dataCenter2;
        Intrinsics.checkNotNullParameter(room, "room");
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null && (dataCenter2 = c1116204Ib.LJIIZILJ) != null) {
            dataCenter2.lambda$put$1("room_preload_finsih_time", Long.valueOf(System.currentTimeMillis()));
        }
        C1116204Ib c1116204Ib2 = this.b;
        if (c1116204Ib2 != null && (dataCenter = c1116204Ib2.LJIIZILJ) != null) {
            dataCenter.lambda$put$1("data_room_preload", room);
        }
        LiveRoomNewState liveRoomNewState = LiveRoomNewState.ROOM_DATA_READY;
        liveRoomNewState.setExtraContainerData(new C04JD(Boolean.FALSE, RoomDataType.PRE_LOAD));
        transition(liveRoomNewState);
        RxBus.LIZJ().LIZ(new PreloadRoomReadyEvent(room));
        C1116204Ib c1116204Ib3 = this.b;
        if (c1116204Ib3 != null && (c1116604If = c1116204Ib3.LJJIFFI) != null) {
            c1116604If.LJFF = Boolean.TRUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C04J5 r8) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.room.AbsRoomEngine.LIZLLL(X.04J5):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.room.AbsRoomEngine.LJ(java.lang.String):void");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        C1116604If c1116604If;
        InterfaceC282640Avj interfaceC282640AvjParentPage;
        InterfaceC282640Avj realAction;
        C04K2 c04k2G7;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        IRoomLifecycleObserver.DefaultImpls.LIZ(room, enterExtra);
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            c1116204Ib.LJIILJJIL = Long.valueOf(System.currentTimeMillis());
            c1116204Ib.LIZJ = Long.valueOf(room.getRoomId());
            c1116204Ib.LJIJ = room;
        }
        LiveRoomNewState liveRoomNewState = LiveRoomNewState.ROOM_DATA_READY;
        liveRoomNewState.setExtraContainerData(new C04JD(Boolean.valueOf(enterExtra.LIZ), RoomDataType.ALL_ROOM));
        transition(liveRoomNewState);
        IAutoPageChangeManager iAutoPageChangeManagerLIZ = C04IB.LIZ(this.b);
        if (iAutoPageChangeManagerLIZ != null) {
            iAutoPageChangeManagerLIZ.reset();
        }
        InterfaceC1116404Id interfaceC1116404IdLIZIZ = LIZIZ();
        if (interfaceC1116404IdLIZIZ != null && (interfaceC282640AvjParentPage = interfaceC1116404IdLIZIZ.parentPage()) != null && (realAction = interfaceC282640AvjParentPage.getRealAction()) != null && (c04k2G7 = realAction.g7()) != null) {
            c04k2G7.LJIJI(room);
        }
        C1116204Ib c1116204Ib2 = this.b;
        if (c1116204Ib2 != null && (c1116604If = c1116204Ib2.LJJIFFI) != null) {
            c1116604If.LJI = Boolean.TRUE;
        }
    }

    public final void LIZ(ContainerLifecycle containerLifecycle, C04J0 c04j0) throws Throwable {
        if (containerLifecycle != null) {
            C04QA.LIZJ(containerLifecycle, new ALambdaS527S0200000_2(this, c04j0, 13));
        }
        if (containerLifecycle != null) {
            ALambdaS527S0200000_2 aLambdaS527S0200000_2 = new ALambdaS527S0200000_2(this, c04j0, 14);
            if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE) {
                aLambdaS527S0200000_2.invoke();
            }
            C04QA.LIZ(containerLifecycle, new ALambdaS833S0100000_2(this, 73));
            C04QA.LJIIIIZZ(containerLifecycle, new ALambdaS833S0100000_2(this, 74));
            C04QA.LJII(containerLifecycle, new ALambdaS527S0200000_2(c04j0, this, 15));
            C04QA.LJI(containerLifecycle, new ALambdaS527S0200000_2(this, c04j0, 16));
            C04QA.LJIIIZ(containerLifecycle, new ALambdaS833S0100000_2(this, 75));
            C04QA.LIZLLL(containerLifecycle, new ALambdaS833S0100000_2(this, 76));
            ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(this, 77);
            if (containerLifecycle == ContainerLifecycle.ON_BACK_PRESSED) {
                aLambdaS833S0100000_2.invoke();
            }
            ALambdaS527S0200000_2 aLambdaS527S0200000_22 = new ALambdaS527S0200000_2(this, c04j0, 8);
            if (containerLifecycle == ContainerLifecycle.ON_SET_USER_VISIBLE_HINT) {
                aLambdaS527S0200000_22.invoke();
            }
            ALambdaS527S0200000_2 aLambdaS527S0200000_23 = new ALambdaS527S0200000_2(this, c04j0, 9);
            if (containerLifecycle == ContainerLifecycle.ON_PAGE_SCROLL_STATE_CHANGED_CALL_BACK) {
                aLambdaS527S0200000_23.invoke();
            }
            ALambdaS833S0100000_2 aLambdaS833S0100000_22 = new ALambdaS833S0100000_2(this, 71);
            if (containerLifecycle == ContainerLifecycle.ON_STOP_ROOM_WITHOUT_RELEASE_PLAYER) {
                aLambdaS833S0100000_22.invoke();
            }
            ALambdaS833S0100000_2 aLambdaS833S0100000_23 = new ALambdaS833S0100000_2(this, 72);
            if (containerLifecycle == ContainerLifecycle.ROOM_DISPOSE_CONTEXT) {
                aLambdaS833S0100000_23.invoke();
            }
            ALambdaS527S0200000_2 aLambdaS527S0200000_24 = new ALambdaS527S0200000_2(this, c04j0, 10);
            if (containerLifecycle == ContainerLifecycle.ON_SAVE_INSTANCE_STATE) {
                aLambdaS527S0200000_24.invoke();
            }
            ALambdaS527S0200000_2 aLambdaS527S0200000_25 = new ALambdaS527S0200000_2(this, c04j0, 11);
            if (containerLifecycle == ContainerLifecycle.ON_PICTURE_IN_PICTURE_MODE_CHANGED) {
                aLambdaS527S0200000_25.invoke();
            }
            C04QA.LIZIZ(containerLifecycle, new ALambdaS527S0200000_2(this, c04j0, 12));
        }
    }

    public final void LJFF(int i, Map<String, String> map) {
        InterfaceC282640Avj interfaceC282640AvjParentPage;
        C078C c078cLLJLIL;
        C078C c078cLLJLIL2;
        InterfaceC1116404Id interfaceC1116404IdLIZIZ;
        InterfaceC1116404Id interfaceC1116404IdLIZIZ2;
        InterfaceC282640Avj interfaceC282640AvjParentPage2;
        InterfaceC282640Avj realAction;
        InterfaceC1116404Id interfaceC1116404IdLIZIZ3;
        InterfaceC282640Avj interfaceC282640AvjParentPage3;
        InterfaceC282640Avj realAction2;
        C04K2 c04k2G7;
        InterfaceC282640Avj realAction3;
        C04J2 c04j2;
        InterfaceC282640Avj realAction4;
        C04OO c04ooF7;
        boolean z;
        if (LIVE_ROOM_ENABLE_INTERCEPT_CLOSE_ROOM.INSTANCE.getValue().booleanValue() && i == 6) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f <= 500) {
                return;
            } else {
                this.f = jCurrentTimeMillis;
            }
        }
        InterfaceC1116404Id interfaceC1116404IdLIZIZ4 = LIZIZ();
        Long l = null;
        if (interfaceC1116404IdLIZIZ4 != null) {
            interfaceC282640AvjParentPage = interfaceC1116404IdLIZIZ4.parentPage();
        } else {
            interfaceC282640AvjParentPage = null;
        }
        C1116204Ib c1116204Ib = this.b;
        if (c1116204Ib != null) {
            c078cLLJLIL = ((InterfaceC1120004Jn) c1116204Ib.LIZ(InterfaceC1120004Jn.class)).LLJLIL();
        } else {
            c078cLLJLIL = null;
        }
        if (c078cLLJLIL != null && interfaceC282640AvjParentPage != null && (realAction3 = interfaceC282640AvjParentPage.getRealAction()) != null && realAction3.f7() != null && (c04j2 = this.d) != null && c04j2.LIZIZ.LIZLLL != null && (realAction4 = interfaceC282640AvjParentPage.getRealAction()) != null && (c04ooF7 = realAction4.f7()) != null) {
            InterfaceC1116404Id interfaceC1116404IdLIZIZ5 = LIZIZ();
            if (interfaceC1116404IdLIZIZ5 != null && interfaceC1116404IdLIZIZ5.isRoomEnd()) {
                z = true;
            } else {
                z = false;
            }
            C1116204Ib c1116204Ib2 = this.b;
            if (c1116204Ib2 != null) {
                l = c1116204Ib2.LIZJ;
            }
            if (c04ooF7.LIZJ(String.valueOf(l), z)) {
                return;
            }
        }
        C1116204Ib c1116204Ib3 = this.b;
        if (c1116204Ib3 != null && (c078cLLJLIL2 = ((InterfaceC1120004Jn) c1116204Ib3.LIZ(InterfaceC1120004Jn.class)).LLJLIL()) != null && c078cLLJLIL2.Yb() && (interfaceC1116404IdLIZIZ = LIZIZ()) != null && interfaceC1116404IdLIZIZ.isRoomEnd() && (interfaceC1116404IdLIZIZ2 = LIZIZ()) != null && (interfaceC282640AvjParentPage2 = interfaceC1116404IdLIZIZ2.parentPage()) != null && (realAction = interfaceC282640AvjParentPage2.getRealAction()) != null && realAction.g7() != null && (interfaceC1116404IdLIZIZ3 = LIZIZ()) != null && (interfaceC282640AvjParentPage3 = interfaceC1116404IdLIZIZ3.parentPage()) != null && (realAction2 = interfaceC282640AvjParentPage3.getRealAction()) != null && (c04k2G7 = realAction2.g7()) != null) {
            c04k2G7.LJIIJJI();
        }
        C1132404Oh c1132404Oh = this.e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.TRY_USER_CLOSE;
        C04J8 c04j8 = new C04J8(Integer.valueOf(i), map);
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZIZ(containerLifecycle, c04j8));
    }

    public AbsRoomEngine(Fragment containerFragment, C04K7 containerService) {
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        Intrinsics.checkNotNullParameter(containerService, "containerService");
        this.a = containerService;
        RoomFlowOpt value = C04LK.LIZ.getValue();
        this.c = value;
        C04Q4 c04q4LIZ = C1136104Ps.LIZ(LiveScope.ROOM, new C04MX(value.LIZJ()));
        Intrinsics.checkNotNull(c04q4LIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.room.LiveRoomStateManager");
        C1132404Oh c1132404Oh = (C1132404Oh) c04q4LIZ;
        this.e = c1132404Oh;
        C1116204Ib context = c1132404Oh.getContext();
        this.b = context;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04I6
            public Boolean b = Boolean.FALSE;

            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0093  */
            @Override // X.AbstractC1132304Og
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(X.C1116204Ib r8, X.C04JK r9) {
                /*
                    Method dump skipped, instructions count: 431
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C04I6.LJI(X.04Ib, X.04JK):void");
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                Bundle bundle;
                DataCenter dataCenter;
                if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
                    if (C1125204Ln.LIZ.getValue().booleanValue()) {
                        context2.LJJI.clear();
                    }
                    if (C1124904Lk.LIZ.getValue().booleanValue()) {
                        if (context2.LJIIZILJ != null) {
                            context2.LIZLLL();
                        }
                        QmiHandler.removeCallbacksAndMessages2(context2.LJIILLIIL, null);
                    }
                }
                if (containerLifecycle == ContainerLifecycle.ON_SET_USER_VISIBLE_HINT && (bundle = context2.LIZLLL) != null && RoomBundleUtilsKt.getEnterLiveExtra(bundle) != null) {
                    Bundle bundle2 = context2.LJ;
                    if (!((C04JU) c1128804Mx).LIZ.booleanValue() && bundle2 != null && bundle2.containsKey("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE") && (dataCenter = context2.LJIIZILJ) != null) {
                        dataCenter.lambda$put$1("data_from_back_scene", "");
                    }
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList2.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04Il
            public C078C b;

            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
                C078C c078c;
                InterfaceC282640Avj interfaceC282640AvjParentPage = ((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage();
                if (interfaceC282640AvjParentPage != null && interfaceC282640AvjParentPage.getRealAction().LLJLIL() != null) {
                    this.b = interfaceC282640AvjParentPage.getRealAction().LLJLIL();
                }
                final C078C c078c2 = this.b;
                c1116204Ib.LIZJ(InterfaceC1120004Jn.class, new InterfaceC1120004Jn(c078c2) { // from class: X.04JX
                    public final C078C a;

                    @Override // X.InterfaceC1445020nb7
                    public final /* synthetic */ void qh1() {
                    }

                    @Override // X.InterfaceC1120004Jn
                    public final C078C LLJLIL() {
                        return this.a;
                    }

                    @Override // X.InterfaceC1120004Jn
                    public final boolean Yb() {
                        C078C c078c3 = this.a;
                        if (c078c3 != null && c078c3.Yb()) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1120004Jn
                    public final boolean Ff() {
                        C078C c078c3 = this.a;
                        if (c078c3 != null && c078c3.f6(EXTERNAL_CONFIG_TYPE.Gesture, "longPress")) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1120004Jn
                    public final C0ZP4 H() {
                        C078C c078c3 = this.a;
                        if (c078c3 != null && c078c3.H() != null) {
                            return this.a.H();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1120004Jn
                    public final boolean oK0() {
                        C078C c078c3 = this.a;
                        if (c078c3 != null && c078c3.f6(EXTERNAL_CONFIG_TYPE.OrientationChange, "gravitySensing")) {
                            return true;
                        }
                        return false;
                    }

                    {
                        this.a = c078c2;
                    }
                });
                DataCenter dataCenter = c1116204Ib.LJIIZILJ;
                if (dataCenter != null && (c078c = this.b) != null) {
                    dataCenter.lambda$put$1("data_live_exter_config_judger", c078c);
                }
                RoomContext roomContextRz = ((InterfaceC1119404Jh) c1116204Ib.LIZ(InterfaceC1119404Jh.class)).Rz();
                if (roomContextRz != null && this.b != null) {
                    roomContextRz.Il1().setValue(this.b);
                }
            }
        });
        arrayList2.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04JS
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) throws Throwable {
                Intrinsics.checkNotNullParameter(context2, "context");
                if (containerLifecycle != null) {
                    ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(context2, 88);
                    if (containerLifecycle == ContainerLifecycle.ON_DRAWER_OPENED) {
                        aLambdaS833S0100000_2.invoke();
                    }
                }
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIIZZ(C1116204Ib context2, RoomStateChangeLifecycle roomStateChangeLifecycle, C1128804Mx c1128804Mx) throws Throwable {
                Intrinsics.checkNotNullParameter(context2, "context");
                if (roomStateChangeLifecycle != null) {
                    ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(context2, 89);
                    if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_VISIBLE) {
                        aLambdaS833S0100000_2.invoke();
                    }
                }
            }
        });
        arrayList2.add(new AbstractC1132304Og<C04IW>() { // from class: X.04Hm
            public String b;
            public boolean c;
            public C04IQ d;
            public C04IE e;
            public C1116504Ie f;

            @Override // X.C04Q5
            public final String LIZ() {
                return "RoomDataConst_live_room_common_context";
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x01e2  */
            @Override // X.AbstractC1132304Og
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(X.C1116204Ib r19, X.C04JK r20) {
                /*
                    Method dump skipped, instructions count: 2282
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1114704Hm.LJI(X.04Ib, X.04JK):void");
            }

            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return new C04IW();
            }

            @Override // X.AbstractC1132304Og
            public final void LJFF(C1116204Ib c1116204Ib) {
                this.f.LIZLLL.getEventHub().getSurfaceReadyFirstFrameRender().observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 42));
            }

            public static boolean LJIILL(C1116204Ib c1116204Ib) {
                InterfaceC282640Avj interfaceC282640AvjParentPage = ((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage();
                if (interfaceC282640AvjParentPage != null && interfaceC282640AvjParentPage.getRealAction() != null && interfaceC282640AvjParentPage.getRealAction().isNestedOutside()) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIJ(C1116204Ib c1116204Ib) {
                ((C04IW) this.a).LJIIIIZZ.LIZJ(true);
                C277830Any.LIZIZ = 1;
                C277830Any.LIZJ = "more";
                if (c1116204Ib.LJIIJ == null && ServiceManager.getService(IRoomModuleService.class) != null) {
                    ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomMonitorHelper().monitorStartRoomError();
                    LiveTraceLogger.inst().getClass();
                    AbstractC212611182c.LIZLLL("ttlive_room", "startRoom() returned because fragment is not attached");
                }
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIJJI(final C1116204Ib c1116204Ib) {
                this.e = new C04IE();
                this.f = C04IU.LJFF(c1116204Ib);
                c1116204Ib.LIZJ(InterfaceC1119404Jh.class, this.e);
                C04IQ c04iq = new C04IQ();
                this.d = c04iq;
                c1116204Ib.LIZJ(C04KX.class, c04iq);
                final C04IW c04iw = (C04IW) this.a;
                c1116204Ib.LIZJ(C04KY.class, new C04KY(c04iw, c1116204Ib) { // from class: X.04IL
                    public boolean a;
                    public final C04IW b;
                    public final C1116204Ib c;

                    @Override // X.InterfaceC1445020nb7
                    public final /* synthetic */ void qh1() {
                    }

                    @Override // X.C04KY
                    public final void preBackendRoom() {
                        RoomSession roomSession;
                        IRoomEngine iRoomEngine;
                        C04IW c04iw2 = this.b;
                        if (c04iw2 != null && c04iw2.LIZJ != null && LiveInfraSettingKeys.LIVE_BACKEND_TASK_CONFIG.getValue().LIZIZ() && (roomSession = this.b.LIZLLL) != null) {
                            AbstractC919550Zva abstractC919550Zva = roomSession.LJIJJ;
                            if ((abstractC919550Zva == null || abstractC919550Zva.LIZIZ() != roomSession.LJIIL || (!abstractC919550Zva.LIZJ() && abstractC919550Zva.LIZ() == null)) && (iRoomEngine = this.b.LIZJ) != null) {
                                iRoomEngine.preBackend();
                            }
                        }
                    }

                    @Override // X.C04KY
                    public final void preEnterRoom() {
                        IRoomEngine iRoomEngine;
                        RoomSession roomSession;
                        IEnterRoomController iEnterRoomController;
                        C04IW c04iw2 = this.b;
                        if (c04iw2 != null && c04iw2.LIZJ != null) {
                            Intrinsics.checkNotNull(c04iw2);
                            if ((c04iw2.LIZLLL == null || !C04LR.LIZ.getValue().LJ() || (roomSession = this.b.LIZLLL) == null || (iEnterRoomController = roomSession.LJIJ) == null || iEnterRoomController.getRoomId() != roomSession.LJIIL || (!iEnterRoomController.isEntering() && !(iEnterRoomController.getResult() instanceof C919820Zw1))) && (iRoomEngine = this.b.LIZJ) != null) {
                                iRoomEngine.preEnterRoomV2();
                            }
                        }
                    }

                    {
                        this.b = c04iw;
                        this.c = c1116204Ib;
                    }

                    @Override // X.C04KY
                    public final void fq0(Runnable runnable, boolean z) {
                        IRoomModuleService iRoomModuleService;
                        ILiveSplitEnterRoomUtils liveSplitEnterRoomUtils;
                        C04IW c04iw2 = this.b;
                        if (c04iw2 != null && c04iw2.LIZJ != null) {
                            if (z) {
                                if (this.a) {
                                    return;
                                } else {
                                    this.a = true;
                                }
                            } else {
                                if (ServiceManager.getService(IRoomModuleService.class) != null && (iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)) != null && (liveSplitEnterRoomUtils = iRoomModuleService.getLiveSplitEnterRoomUtils()) != null && liveSplitEnterRoomUtils.enableSplitForInner() && this.a) {
                                    return;
                                }
                                this.a = true;
                                C1116204Ib c1116204Ib2 = this.c;
                                if (c1116204Ib2 != null) {
                                    ((C04JH) c1116204Ib2.LIZ(C04JH.class)).AU(runnable);
                                }
                            }
                            IRoomEngine iRoomEngine = this.b.LIZJ;
                            if (iRoomEngine != null) {
                                iRoomEngine.innerPreloadV2(z);
                            }
                        }
                    }
                });
            }

            @Override // X.AbstractC1132304Og
            public final void LJIILIIL(C1116204Ib context2) {
                if (this.f.LJIILJJIL.booleanValue()) {
                    return;
                }
                C04ZS c04zs = ((C04IW) this.a).LJIILIIL;
                if (c04zs != null) {
                    c04zs.f = true;
                    if (c04zs.e) {
                        c04zs.d.setValue(Boolean.TRUE);
                        c04zs.e = false;
                        c04zs.f = false;
                    }
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJ(C1116204Ib c1116204Ib) throws JSONException {
                String strValueOf;
                long j;
                IFeatureService iFeatureService;
                C04IW c04iw = (C04IW) this.a;
                LivePlayItemHelper livePlayItemHelper = c04iw.LJ;
                RoomSession roomSession = c04iw.LIZLLL;
                if (roomSession != null) {
                    strValueOf = String.valueOf(roomSession.LJIIL);
                } else {
                    strValueOf = "";
                }
                livePlayItemHelper.LJ(strValueOf);
                InterfaceC282640Avj interfaceC282640AvjParentPage = ((InterfaceC275220Ajl) c1116204Ib.LIZ(InterfaceC1116404Id.class)).parentPage();
                if (interfaceC282640AvjParentPage.getRealAction().g7() != null && ((((C04IW) this.a).LJIILLIIL.getErrorCode() == 30006 || (((C04IW) this.a).LJIIZILJ instanceof EndReason.WATCHER_KIT_OUT)) && Build.VERSION.SDK_INT >= 24)) {
                    interfaceC282640AvjParentPage.getRealAction().g7().LJIILIIL();
                }
                if (LJIILL(c1116204Ib)) {
                    Bundle bundle = c1116204Ib.LIZLLL;
                    RoomSession roomSession2 = ((C04IW) this.a).LIZLLL;
                    if (roomSession2 != null) {
                        j = roomSession2.LJIIL;
                    } else {
                        j = 0;
                    }
                    if (((Boolean) LiveMoreEntranceClientAiModeHelper.LIZ.getValue()).booleanValue() && (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) != null) {
                        iFeatureService.onDetailModelStopRoom(bundle, j);
                    }
                }
                C1359805Dt.LIZIZ = 0L;
                C2361391HPa.LIZIZ().getClass();
                C2361391HPa.LIZJ();
                if (C1126304Ly.LIZ.getValue().booleanValue()) {
                    C921400ZyZ.LIZJ();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:51:0x0142 A[Catch: Exception -> 0x0164, TRY_LEAVE, TryCatch #0 {Exception -> 0x0164, blocks: (B:49:0x0130, B:51:0x0142), top: B:87:0x0130 }] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0173  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x01b5  */
            /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
            @Override // X.AbstractC1132304Og
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIIZ(X.C1116204Ib r15) {
                /*
                    Method dump skipped, instructions count: 659
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1114704Hm.LJIIIZ(X.04Ib):void");
            }

            @Override // X.AbstractC1132304Og
            public final void LJII(C1116204Ib context2, C04JD c04jd) {
                boolean z;
                if (c04jd.LIZIZ == RoomDataType.ALL_ROOM) {
                    DataCenter dataCenter = context2.LJIIZILJ;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("room_enter_finish_time", Long.valueOf(System.currentTimeMillis()));
                    }
                    Room room = context2.LJIJ;
                    if (room != null) {
                        if (room.getLiveRoomMode() == LiveRoomMode.Media.getValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C04O4.LIZJ = z;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setMediaRoom_");
                        sb.append("onRoomEnter");
                        C04O4.LIZ(StringBuilderCache.release(sb));
                        C04O4.LIZLLL("onRoomEnter", true);
                    }
                    Activity activity = context2.LJIIIZ;
                    if (activity != null && activity.getIntent() != null) {
                        context2.LJIIIZ.getIntent().putExtra("live.intent.extra.USER_ID", context2.LJIJ.getOwnerUserIdString());
                        context2.LJIIIZ.getIntent().putExtra("current_room_id", context2.LJIJ.getId());
                    }
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJIILJJIL(final C1116204Ib c1116204Ib, WidgetLevel widgetLevel, C1119604Jj c1119604Jj) {
                C04ZS c04zs;
                if (widgetLevel == WidgetLevel.ALL) {
                    if (!C04IB.LJII(c1119604Jj) && (c04zs = ((C04IW) this.a).LJIILIIL) != null) {
                        c04zs.e = true;
                        if (c04zs.f) {
                            c04zs.d.setValue(Boolean.TRUE);
                            c04zs.e = false;
                            c04zs.f = false;
                        }
                    }
                    if (C1149404Uv.LIZ.booleanValue() && C1149404Uv.LIZIZ.longValue() > 0) {
                        c1116204Ib.LJIILLIIL.post(new Runnable() { // from class: X.04J6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((C04IW) this.b.a).LJII.enableViewPagerCache(c1116204Ib.LIZJ.longValue(), "all_loaded");
                            }
                        });
                    }
                }
                if (widgetLevel == WidgetLevel.P0 && C1149404Uv.LIZ.booleanValue() && C1149404Uv.LIZIZ.longValue() == 0) {
                    c1116204Ib.LJIILLIIL.post(new Runnable() { // from class: X.04J7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((C04IW) this.b.a).LJII.enableViewPagerCache(c1116204Ib.LIZJ.longValue(), "p0_loaded");
                        }
                    });
                }
                super.LJIILJJIL(c1116204Ib, widgetLevel, c1119604Jj);
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x009a  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x00b7  */
            @Override // X.AbstractC1132304Og
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(X.C1116204Ib r7, com.bytedance.android.livesdk.room.state.ContainerLifecycle r8, X.C1128804Mx r9) {
                /*
                    Method dump skipped, instructions count: 400
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1114704Hm.LIZLLL(X.04Ib, com.bytedance.android.livesdk.room.state.ContainerLifecycle, X.04Mx):void");
            }
        });
        arrayList2.add(new AbstractC1132304Og<C1121604Kd>() { // from class: X.04IV
            @Override // X.C04Q5
            public final String LIZ() {
                return "RoomDataConst_live_room_widget_context";
            }

            @Override // X.C04Q5
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return new C1121604Kd();
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIZ(C1116204Ib c1116204Ib) {
                c1116204Ib.LJ("cmd_p0_widget_loaded", new AObjectS142S0100000_2(c1116204Ib, 109));
                c1116204Ib.LJ("cmd_p1_widget_loaded", new AObjectS142S0100000_2(c1116204Ib, 110));
                c1116204Ib.LJ("cmd_widget_loaded", new AObjectS142S0100000_2(c1116204Ib, 111));
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIL(C1116204Ib context2) {
                HashMap map = new HashMap();
                C04IW c04iwLIZJ = C04IU.LIZJ(context2);
                map.put("room_session", c04iwLIZJ.LIZLLL);
                map.put("room_engine", c04iwLIZJ.LIZJ);
                WidgetService.getInstance().onStopRoom(map);
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE) {
                    ((C1121604Kd) this.a).LIZJ = RecyclableWidgetManager.GV(context2.LJII, context2.LJIIJJI);
                    ((C1121604Kd) this.a).LIZJ.c = C187O.LIZJ();
                    ((C1121604Kd) this.a).LIZJ.setDataCenter(context2.LJIIZILJ);
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJIILJJIL(C1116204Ib c1116204Ib, WidgetLevel widgetLevel, C1119604Jj c1119604Jj) {
                C04JT c04jtCt;
                if (widgetLevel == WidgetLevel.ALL && !C04IB.LJII(c1119604Jj)) {
                    if (c1116204Ib == null) {
                        c04jtCt = null;
                    } else {
                        c04jtCt = ((InterfaceC1122804Kp) c1116204Ib.LIZ(InterfaceC1122804Kp.class)).Ct();
                    }
                    c04jtCt.onWidgetLoaded();
                }
                super.LJIILJJIL(c1116204Ib, widgetLevel, c1119604Jj);
            }
        });
        arrayList2.add(new C1115204Hr());
        arrayList2.add(new C1114804Hn());
        arrayList.addAll(arrayList2);
        arrayList.add(new C1115904Hy());
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04I9
            public C04IW b;

            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIJJI(C1116204Ib context2) {
                this.b = C04IU.LIZJ(context2);
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIZ(C1116204Ib context2) {
                if (ServiceManager.getService(IPerformanceManager.class) != null) {
                    ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStart("live_enter_room", new HashMap());
                }
                C461690Hwq.LIZIZ();
                C461690Hwq.LIZJ();
                C04IW c04iwLIZJ = C04IU.LIZJ(context2);
                if (c04iwLIZJ.LIZLLL != null) {
                    ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).setStreamType(c04iwLIZJ.LIZLLL.LJIILLIIL);
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJ(C1116204Ib c1116204Ib) {
                if (ServiceManager.getService(IRoomModuleService.class) != null) {
                    ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomFpsMonitor().stopWidgetFpsMonitor(5, c1116204Ib.LIZJ.longValue());
                }
                ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).forceStopLoadStallMonitor(c1116204Ib.LIZJ.longValue());
                long jLongValue = c1116204Ib.LIZJ.longValue();
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null && ServiceManager.getService(IRoomModuleService.class) != null) {
                    iPerformanceManager.stopMkStallMonitor(jLongValue, ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveMkMetricHelper().getDuration(c1116204Ib.LIZLLL), ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveMkMetricHelper().getType(c1116204Ib.LIZLLL), false, null);
                }
                if (ServiceManager.getService(IPerformanceManager.class) != null) {
                    ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onExitPlay();
                }
            }

            @Override // X.AbstractC1132304Og
            public final void LJI(C1116204Ib context2, C04JK c04jk) {
                if (this.b.LIZLLL != null && ServiceManager.getService(IRoomModuleService.class) != null) {
                    IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                    Fragment fragment = context2.LJII;
                    RoomSession roomSession = this.b.LIZLLL;
                    this.b.LIZLLL.LJJJ = iRoomModuleService.newLiveRoomAPMTraceMonitor(fragment, roomSession.LJ, RoomBaseSessionExtKt.getPlayerClient(roomSession), this.b.LIZLLL.LJLLLL);
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJII(C1116204Ib context2, C04JD c04jd) {
                if (c04jd.LIZIZ == RoomDataType.ALL_ROOM) {
                    if (ServiceManager.getService(IPerformanceManager.class) != null) {
                        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onEnterPlay();
                    }
                    boolean z = context2.LJIJJLI;
                    C1359805Dt.LIZ = System.currentTimeMillis();
                    C1359805Dt.LIZJ = !z ? 1 : 0;
                    C1359805Dt.LIZLLL = "";
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJIILJJIL(C1116204Ib c1116204Ib, WidgetLevel widgetLevel, C1119604Jj c1119604Jj) {
                if (widgetLevel == WidgetLevel.ALL && !C04IB.LJII(c1119604Jj)) {
                    C1359805Dt.LIZLLL();
                }
                super.LJIILJJIL(c1116204Ib, widgetLevel, c1119604Jj);
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                RoomSession roomSession;
                if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE) {
                    C04MP c04mp = this.b.LJI;
                    if (c04mp != null) {
                        c04mp.LJIIJJI(SystemClock.elapsedRealtime());
                    }
                    IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager != null && (roomSession = this.b.LIZLLL) != null) {
                        iPerformanceManager.onRoomFragmentCreated(roomSession.LJIIL, String.valueOf(System.currentTimeMillis()));
                    }
                }
                if (containerLifecycle == ContainerLifecycle.ON_ATTACH) {
                    try {
                        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).reportMemoryWhenEnterLivePage(context2.LJII, false);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.ch.new2.bu.com.mon.r.RoomMonitorNode", "con4sta1cha1", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04IF
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJ(C1116204Ib c1116204Ib) {
                GlobalHandler.cmcUnloadTasksAndReleaseDispatch(CMCIdentifyGen.genRoomIdentify(c1116204Ib.LJIIZILJ));
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIZ(C1116204Ib context2) {
                C1905007Rl.LIZJ = false;
                CompletableSubject completableSubject = C1905007Rl.LIZIZ;
                if (completableSubject != null && completableSubject.LIZIZ()) {
                    C1905007Rl.LIZIZ = new CompletableSubject();
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJIILIIL(C1116204Ib context2) {
                ILiveCellularService iLiveCellularService = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
                if (iLiveCellularService != null) {
                    RoomSession roomSession = C04IU.LIZJ(context2).LIZLLL;
                    long j = roomSession.LJIILIIL;
                    if (j == 0) {
                        j = roomSession.LJIIL;
                    }
                    iLiveCellularService.e1(String.valueOf(j));
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJII(C1116204Ib context2, C04JD c04jd) {
                if (c04jd.LIZIZ == RoomDataType.ALL_ROOM && ServiceManager.getService(ILiveCellularService.class) != null) {
                    ((ILiveCellularService) ServiceManager.getService(ILiveCellularService.class)).LJJJJI(String.valueOf(context2.LJIJ.getId()));
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
                    ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).dismissAllWebDialogs(context2.LJIIIZ);
                }
                if (containerLifecycle == ContainerLifecycle.ON_STOP) {
                    AnimatedDrawable2.setFrameSchedulerFactory(null);
                }
                if (containerLifecycle == ContainerLifecycle.ON_RESUME && C04M4.LIZ.getValue().booleanValue()) {
                    AnimatedDrawable2.setFrameSchedulerFactory(new C1891020zCT());
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04Im
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIZ(C1116204Ib context2) {
                C04IW c04iwLIZJ = C04IU.LIZJ(context2);
                HashMap map = new HashMap();
                map.put("room_session", c04iwLIZJ.LIZLLL);
                map.put("room_engine", c04iwLIZJ.LIZJ);
                WidgetService.getInstance().onStartRoom(map);
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new C1115004Hp());
        arrayList.add(new C1114904Ho());
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04Ij
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIZ(C1116204Ib context2) {
                C04IW c04iwLIZJ = C04IU.LIZJ(context2);
                if (c04iwLIZJ.LIZLLL != null && C278020AoH.LJIILL().LJIIJ(c04iwLIZJ.LIZLLL.LJIIL, context2.LIZLLL)) {
                    DouPlusUtil.LJIIL(context2.LIZLLL, context2.LJIIZILJ);
                    DouPlusUtil.LJIIJJI(context2.LIZLLL, context2.LJIIZILJ);
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
                if (C278020AoH.LJIILL().LJIIJ(c1116204Ib.LIZLLL.getLong("live.intent.extra.ROOM_ID"), c1116204Ib.LIZLLL)) {
                    DouPlusUtil.LJIIJJI(c1116204Ib.LIZLLL, c1116204Ib.LJIIZILJ);
                    DouPlusUtil.LJIIL(c1116204Ib.LIZLLL, c1116204Ib.LJIIZILJ);
                }
                if (LiveFlavorUtils.isDouyin) {
                    if (DouPlusUtil.LIZJ(c1116204Ib.LJIIZILJ) || DouPlusUtil.LIZLLL(c1116204Ib.LJIIZILJ)) {
                        DouPlusUtil.LJFF(c1116204Ib.LJIIZILJ).put("refer", "live");
                    }
                }
            }
        });
        arrayList.add(new C1116304Ic());
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04I0
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIZ(C1116204Ib c1116204Ib) {
                Bundle enterLiveExtra;
                Bundle bundle = c1116204Ib.LIZLLL;
                if (bundle != null && (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) != null) {
                    String string = enterLiveExtra.getString("enter_from_merge", "");
                    if ("order_center".equals(string) || "xtab_homepage".equals(string) || string.startsWith("guessyoulike_")) {
                        c1116204Ib.LJIIZILJ.lambda$put$1("draw_order", c1116204Ib.LIZLLL.getString("draw_order"));
                    }
                }
            }

            public static void LJIILL(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
                if (jSONObject2 == null) {
                    return;
                }
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.eco.r.eco3", "aaljsonob", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }

            @Override // X.AbstractC1132304Og
            public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
                String string;
                C04MP c04mp;
                Bundle bundle = c1116204Ib.LIZLLL;
                String string2 = c1116204Ib.LJ.getString("ecom_live_params");
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService == null || ((Boolean) liveService.getLiveSettingValue("ec_live_enable_pass_through_address_sdk", Boolean.TRUE)).booleanValue()) {
                    try {
                        String string3 = bundle.getString("ecom_live_params", null);
                        ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
                        JSONObject jSONObjectOrNull = utils.toJSONObjectOrNull(string3);
                        if (jSONObjectOrNull != null) {
                            JSONObject jSONObjectOrNull2 = utils.toJSONObjectOrNull(string2);
                            JSONObject jSONObject = new JSONObject();
                            LJIILL(jSONObject, jSONObjectOrNull2);
                            LJIILL(jSONObject, jSONObjectOrNull);
                            string2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.eco.r.eco3", "mereclivp", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                c1116204Ib.LJIIZILJ.lambda$put$1("data_enter_ecom_live_params", string2);
                C04IW c04iwLIZJ = C04IU.LIZJ(c1116204Ib);
                Bundle bundle2 = c1116204Ib.LJ;
                if (bundle2 != null && (c04mp = c04iwLIZJ.LJI) != null) {
                    c04mp.LJIIIIZZ(bundle2.getString("ecom_live_params"));
                    c1116204Ib.LJ.remove("ecom_live_params");
                }
                String string4 = c1116204Ib.LIZLLL.getString("live_common_share_params");
                if (string4 != null && !TextUtils.isEmpty(string4)) {
                    try {
                        String string5 = JSONObjectProtectorUtils.getString(new JSONObject(string4), "bcm");
                        if (string5 != null && !TextUtils.isEmpty(string5) && (string = JSONObjectProtectorUtils.getString(new JSONObject(string5), "bcm_share_id")) != null && !TextUtils.isEmpty(string)) {
                            HashMap map = new HashMap();
                            map.put("bcm_share_id", string);
                            c1116204Ib.LJIIZILJ.lambda$put$1("data_btm_params", map);
                        }
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.new2.bu.eco.r.eco3", "rocon4fin1", "org/json/JSONException", ProfileManager.VERSION);
                        ALogger.e("common_share_params_exp", e2.getMessage());
                    }
                }
            }

            @Override // X.AbstractC1132304Og
            public final void LJII(C1116204Ib context2, C04JD c04jd) {
                if (c04jd.LIZIZ == RoomDataType.ALL_ROOM) {
                    if (context2.LJIJ != null && C1124404Lf.LIZ.getValue().booleanValue()) {
                        ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).setBcmParams(context2.LJII.getView(), context2.LJIJ.getAnchorId(), Long.valueOf(context2.LJIJ.getRoomId()));
                        HashMap map = new HashMap(2);
                        map.put("group_id", String.valueOf(context2.LJIJ.getRoomId()));
                        map.put("request_id", context2.LJIJ.getRequestId());
                        ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).setBcmPageParams(context2.LJII.getView(), map);
                    }
                    Room room = context2.LJIJ;
                    if (room != null) {
                        C04O4.LJ = room.hasCommerceGoods;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setPaidLive_");
                        sb.append("onRoomEnter");
                        C04O4.LIZ(StringBuilderCache.release(sb));
                    }
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                Map<String, String> map;
                if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE && (map = (Map) context2.LJIIZILJ.get("data_btm_params", (String) null)) != null && !map.isEmpty()) {
                    ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).setBcmPageParams(context2.LJII.getView(), map);
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new AbstractC1132304Og<C1121504Kc>() { // from class: X.04IC
            @Override // X.C04Q5
            public final String LIZ() {
                return "RoomDataConst_live_room_feed_back_context";
            }

            @Override // X.C04Q5
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return new C1121504Kc();
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIZ(C1116204Ib context2) {
                Room room;
                LiveRoomFeedbackWidget liveRoomFeedbackWidget = ((C1121504Kc) this.a).LIZJ;
                if (liveRoomFeedbackWidget != null) {
                    liveRoomFeedbackWidget.Jg();
                }
                ILiveFeedbackService iLiveFeedbackService = (ILiveFeedbackService) ServiceManager.getService(ILiveFeedbackService.class);
                if (iLiveFeedbackService != null && (room = context2.LJIJ) != null) {
                    iLiveFeedbackService.saveRecentRoomId(room.getId());
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJII(C1116204Ib context2, C04JD c04jd) {
                if (c04jd.LIZIZ == RoomDataType.ALL_ROOM) {
                    RoomOptimizeRecommendTipHelper.LIZIZ();
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIIZZ(C1116204Ib context2, RoomStateChangeLifecycle roomStateChangeLifecycle, C1128804Mx c1128804Mx) {
                if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_VISIBLE) {
                    C1697606e3.LIZJ(context2.LIZJ.longValue());
                }
                if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_IN_VISIBLE) {
                    C1697606e3.LIZIZ(context2.LIZJ.longValue());
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE) {
                    C04IW c04iwLIZJ = C04IU.LIZJ(context2);
                    C1121604Kd c1121604Kd = (C1121604Kd) context2.LIZIZ("RoomDataConst_live_room_widget_context");
                    if (C277160Amt.LIZ() != null && c04iwLIZJ.LIZLLL != null) {
                        C277160Amt.LIZ().al1(c04iwLIZJ.LIZLLL.LJIIL, context2.LIZLLL);
                    }
                    if (C279640Aqt.LIZ() != null && c04iwLIZJ.LIZLLL != null) {
                        C279640Aqt.LIZ().al1(c04iwLIZJ.LIZLLL.LJIIL, context2.LIZLLL);
                    }
                    Bundle bundle = context2.LIZLLL;
                    if (bundle != null) {
                        bundle.remove("live_preview_feedback_data");
                    }
                    ((C1121504Kc) this.a).LIZJ = new LiveRoomFeedbackWidget(c04iwLIZJ.LIZLLL);
                    C1121504Kc c1121504Kc = (C1121504Kc) this.a;
                    c1121504Kc.LIZJ.d = c04iwLIZJ.LJII;
                    c1121604Kd.LIZJ.load((Widget) c1121504Kc.LIZJ, false);
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04IO
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
                RoomContext roomContextLIZLLL = C04IU.LIZLLL(c1116204Ib);
                C04IW c04iwLIZJ = C04IU.LIZJ(c1116204Ib);
                roomContextLIZLLL.hl1().setValue(c04iwLIZJ.LIZLLL.LJLLJ);
                roomContextLIZLLL.Fm1().setValue(Integer.valueOf(c04iwLIZJ.LIZLLL.LJII()));
                Bundle bundle = c1116204Ib.LIZLLL;
                if (bundle != null) {
                    int i = bundle.getInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", -1);
                    ILiveExperienceProxyService iLiveExperienceProxyService = (ILiveExperienceProxyService) ServiceManager.getService(ILiveExperienceProxyService.class);
                    if (iLiveExperienceProxyService != null) {
                        iLiveExperienceProxyService.repotTopSpaceHeight(i);
                    }
                }
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                if (containerLifecycle == ContainerLifecycle.ROOM_DISPOSE_CONTEXT) {
                    C1591910rQ2.LIZ.clear();
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new C1115104Hq());
        arrayList.add(new C1115404Ht());
        arrayList.add(new C1115504Hu());
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04JY
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIZ(C1116204Ib c1116204Ib) {
                c1116204Ib.LJIIZILJ.observeForever("data_media_introduction_showing", new AObserverS236S0100000_2(c1116204Ib, 3));
            }
        });
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04JG
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIZ(C1116204Ib c1116204Ib) {
                c1116204Ib.LJ("data_device_fold_state", new AObjectS64S0200000_2(this, C04IU.LIZJ(c1116204Ib), 0));
            }
        });
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04IR
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
                C04IW c04iwLIZJ = C04IU.LIZJ(c1116204Ib);
                c04iwLIZJ.LIZLLL.LJ.LJIJ.observe(c1116204Ib.LJII, new AObserverS236S0100000_2(c04iwLIZJ, 40));
            }

            @Override // X.AbstractC1132304Og
            public final void LJIILJJIL(C1116204Ib c1116204Ib, WidgetLevel widgetLevel, C1119604Jj c1119604Jj) {
                IProfileService iProfileService;
                if (widgetLevel == WidgetLevel.ALL && !C04IB.LJII(c1119604Jj) && (iProfileService = (IProfileService) ServiceManager.getService(IProfileService.class)) != null) {
                    iProfileService.onWidgetLoaded((FragmentActivity) c1116204Ib.LJIIIZ);
                }
                super.LJIILJJIL(c1116204Ib, widgetLevel, c1119604Jj);
            }
        });
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04IK
            public C04QQ b;

            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIZ(C1116204Ib c1116204Ib) {
                C078C c078cLLJLIL = ((InterfaceC1120004Jn) c1116204Ib.LIZ(InterfaceC1120004Jn.class)).LLJLIL();
                if (c078cLLJLIL != null) {
                    C04IU.LIZLLL(c1116204Ib).Il1().setValue(c078cLLJLIL);
                }
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                C04QQ c04qq;
                if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE) {
                    C1121604Kd c1121604KdLJI = C04IU.LJI(context2);
                    C078C c078cLLJLIL = ((InterfaceC1120004Jn) context2.LIZ(InterfaceC1120004Jn.class)).LLJLIL();
                    if (this.b == null && c078cLLJLIL != null && c078cLLJLIL.Yb() && c078cLLJLIL.dc(String.valueOf(context2.LIZJ)) != null && c078cLLJLIL.dc(String.valueOf(context2.LIZJ)).size() > 0) {
                        C04QQ c04qq2 = new C04QQ(context2.LJIIZILJ, context2.LJIIJJI, c1121604KdLJI.LIZJ, context2.LJII, c078cLLJLIL, String.valueOf(context2.LIZJ));
                        this.b = c04qq2;
                        c04qq2.LIZ();
                    }
                }
                if (containerLifecycle == ContainerLifecycle.ON_DESTROY && (c04qq = this.b) != null) {
                    c04qq.LIZIZ();
                    c04qq.LIZ = null;
                    c04qq.LIZIZ = null;
                    c04qq.LIZJ = null;
                    c04qq.LJ = null;
                    c04qq.LIZLLL = null;
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new C04I5());
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04Iv
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJI(final C1116204Ib c1116204Ib, C04JK c04jk) {
                if (c1116204Ib.LIZLLL.getBoolean("extra_need_prefetch_room_info", false)) {
                    ((C04KY) c1116204Ib.LIZ(C04KY.class)).fq0(new Runnable() { // from class: X.04JZ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ActivityResultCaller activityResultCaller = c1116204Ib.LJII;
                            if (activityResultCaller instanceof C04MS) {
                                ((C04MS) activityResultCaller).U3().Kr();
                            }
                        }
                    }, false);
                }
            }
        });
        arrayList.add(new C1115704Hw());
        arrayList.add(new C04IA());
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04I2
            public boolean b;
            public boolean c;
            public boolean d;

            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJI(C1116204Ib context2, C04JK c04jk) {
                boolean z;
                boolean zLIZ = C1622030sCc.LIZ();
                this.b = zLIZ;
                if (zLIZ) {
                    C1131704Oa c1131704Oa = new C1131704Oa();
                    RoomContext roomContextLIZJ = C04IB.LIZJ(context2);
                    ((InterfaceC1702506eq) roomContextLIZJ.V1.LIZ(roomContextLIZJ, MiddlewareRoomContext.z8[57])).LIZLLL(c1131704Oa);
                    this.c = C04HV.LIZ((String) context2.LJIIZILJ.get("data_enter_ecom_live_params", ""));
                    if (ServiceManager.getService(IHostCommerceServiceLive.class) != null && this.c) {
                        ((IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class)).initPlayFragmentEnv(c1131704Oa);
                    }
                    if ((context2.LIZLLL.getBoolean("is_game_cp_room", false) || context2.LIZLLL.getString("promote_instance_id", "").length() > 0) && C1130604Np.LIZ.getValue().booleanValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.d = z;
                    context2.LIZLLL.putBoolean("is_game_cp_room", false);
                    if (this.d && ServiceManager.getService(IHostGameCP.class) != null && ((IHostGameCP) ServiceManager.getService(IHostGameCP.class)).hasInit() && ((IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class)).getGameCpLiveService() != null) {
                        String strValueOf = String.valueOf(context2.LIZJ);
                        Object preloadToolbarHandler = ((IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class)).getGameCpLiveService().getPreloadToolbarHandler(strValueOf, C1130704Nq.LIZ(((Integer) context2.LJIIZILJ.get("room_controller_unique_key", (String) 0)).intValue(), strValueOf), ILiveRoomControllerProvider.ProviderSource.DEFAULT.name());
                        if (preloadToolbarHandler != null && (preloadToolbarHandler instanceof IToolbarHandler)) {
                            c1131704Oa.registerToolbarHandler(NewToolbarButtonConstants.GamePromote.LJ.LIZJ, (IToolbarHandler) preloadToolbarHandler);
                        }
                    }
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE && this.b && (this.c || this.d)) {
                    LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context2.LJIIJJI, R.id.o_v_res_0x7f0a6591);
                    UIUtils.setViewVisibility(linearLayout, 0);
                    RoomContext roomContextLIZJ = C04IB.LIZJ(context2);
                    roomContextLIZJ.Fn1().LIZ(new AObjectS295S0100000_2(linearLayout, 9));
                    if (ToolbarLoadTimeStatsVM.Companion.LIZJ() > 0) {
                        roomContextLIZJ.cn1().LIZLLL(new ToolbarLoadTimeStatsVM());
                        ToolbarLoadTimeStatsVM.Companion.LIZIZ(roomContextLIZJ).Oz0("toolbar_pre_show");
                    }
                    C1808506vw c1808506vw = new C1808506vw();
                    roomContextLIZJ.zm1().LIZLLL(c1808506vw);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("create manager: ");
                    sb.append(c1808506vw.hashCode());
                    sb.append("  roomcontext-");
                    sb.append(roomContextLIZJ.hashCode());
                    ALogger.e("ToolbarPreload", StringBuilderCache.release(sb));
                    if (this.c) {
                        c1808506vw.Yk1(NewToolbarButtonConstants.CommerceCart.INSTANCE);
                    }
                    if (this.d) {
                        c1808506vw.Yk1(NewToolbarButtonConstants.GamePromote.LJ);
                    }
                    c1808506vw.Zk1(linearLayout, context2.LJIIJ, context2.LJIIZILJ, roomContextLIZJ);
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new C04IX());
        arrayList.add(new C1115604Hv());
        arrayList.add(new AbstractC1132304Og<C1121704Ke>() { // from class: X.04IN
            public final boolean b = C04M6.LIZ.getValue().LIZIZ();

            @Override // X.C04Q5
            public final String LIZ() {
                return "RoomDataConst_live_room_slide_context";
            }

            @Override // X.C04Q5
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return new C1121704Ke();
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE && !context2.LJIJJLI && !EnterOptimizeUtil.LIZIZ()) {
                    ALogger.d("EnterOptimizeUtil", "load LiveLandscapeSlideGuideWidget on prepare Widget");
                    ((C1121704Ke) this.a).LIZJ = new C1945507cw();
                    ((C1121604Kd) context2.LIZIZ("RoomDataConst_live_room_widget_context")).LIZJ.load(R.id.o7c, ((C1121704Ke) this.a).LIZJ, this.b);
                }
                if (containerLifecycle == ContainerLifecycle.ON_PAGE_SCROLL_STATE_CHANGED_CALL_BACK && ((C1121704Ke) this.a).LIZJ != null) {
                    int iIntValue = ((C1128904My) c1128804Mx).LIZ.intValue();
                    C1945507cw c1945507cw = ((C1121704Ke) this.a).LIZJ;
                    if (iIntValue == 0) {
                        c1945507cw.hide();
                    } else {
                        c1945507cw.getClass();
                    }
                }
                if (containerLifecycle == ContainerLifecycle.ON_INTERACTION_UPDATE_ROOM && !context2.LJIJJLI && EnterOptimizeUtil.LIZIZ() && C1946007d1.LIZ(context2.LJIJ)) {
                    ALogger.d("EnterOptimizeUtil", "load LiveLandscapeSlideGuideWidget on set room");
                    ((C1121704Ke) this.a).LIZJ = new C1945507cw();
                    ((C1121604Kd) context2.LIZIZ("RoomDataConst_live_room_widget_context")).LIZJ.load(R.id.o7c, ((C1121704Ke) this.a).LIZJ, this.b);
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04IJ
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE) {
                    Bundle bundle = context2.LIZLLL;
                    boolean z = bundle.getBoolean("click_red_packet_from_preview", false);
                    boolean z2 = bundle.getBoolean("click_fans_red_packet_from_preview", false);
                    long j = bundle.getLong("click_red_packet_from_preview_id", 0L);
                    if (context2.LJIIZILJ != null && z && j != 0) {
                        bundle.remove("click_red_packet_from_preview");
                        bundle.remove("click_red_packet_from_preview_id");
                        context2.LJIIZILJ.lambda$put$1("click_red_packet_from_preview", Boolean.valueOf(z));
                        context2.LJIIZILJ.lambda$put$1("click_red_packet_from_preview_id", Long.valueOf(j));
                    }
                    if (z2) {
                        String string = bundle.getString("click_fans_red_packet_from_preview_schema", "");
                        if (C1126104Lw.LIZ.getValue().booleanValue() && !string.isEmpty() && context2.LJIIZILJ != null) {
                            bundle.remove("click_fans_red_packet_from_preview");
                            bundle.remove("click_fans_red_packet_from_preview_schema");
                            context2.LJIIZILJ.lambda$put$1("click_fans_red_packet_from_preview", Boolean.TRUE);
                            context2.LJIIZILJ.lambda$put$1("click_fans_red_packet_from_preview_schema", string);
                        }
                    }
                    if (LIVE_READ_PREVIEW_LOTTERY_PARAMS_ENABLE.INSTANCE.getValue().booleanValue()) {
                        ALogger.i("PreviewLotteryEncode", "in func handleShortTermExtraData");
                        boolean z3 = bundle.getBoolean("click_lottery_from_preview");
                        long j2 = bundle.getLong("preview_lottery_id");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("clickLotteryFromPreview is ");
                        sb.append(z3);
                        sb.append("  previewLotteryId is ");
                        sb.append(j2);
                        ALogger.i("PreviewLotteryEncode", StringBuilderCache.release(sb));
                        if (context2.LJIIZILJ != null && z3 && j2 != 0) {
                            bundle.remove("click_lottery_from_preview");
                            bundle.remove("preview_lottery_id");
                            context2.LJIIZILJ.lambda$put$1("click_lottery_from_preview", Boolean.valueOf(z3));
                            context2.LJIIZILJ.lambda$put$1("preview_lottery_id", Long.valueOf(j2));
                        }
                    }
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04I3
            public C1116504Ie b;

            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIJJI(C1116204Ib context2) {
                this.b = C04IU.LJFF(context2);
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJIILIIL(C1116204Ib context2) throws JSONException {
                String str;
                String str2;
                if (this.b.LJIILJJIL.booleanValue()) {
                    return;
                }
                if (this.b.LIZLLL.isVrLive()) {
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    String str3 = "";
                    if (!filter.getMap().containsKey("enter_from_merge")) {
                        str = "";
                    } else {
                        str = filter.getMap().get("enter_from_merge");
                    }
                    if (!filter.getMap().containsKey("enter_method")) {
                        str2 = "";
                    } else {
                        str2 = filter.getMap().get("enter_method");
                    }
                    if (filter.getMap().containsKey("action_type")) {
                        str3 = filter.getMap().get("action_type");
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("enter_from_merge", str);
                        jSONObject.put("enter_method", str2);
                        jSONObject.put("action_type", str3);
                        jSONObject.put("is_vr_live", true);
                        jSONObject.put("video_width", this.b.LIZLLL.getVideoSize().getFirst());
                        jSONObject.put("video_height", this.b.LIZLLL.getVideoSize().getSecond());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.vr.roo42", "str1firdrea2", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    LiveTraceLogger.inst().LJIIL("LiveVRMonitor_live_play", jSONObject);
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LJII(C1116204Ib context2, C04JD c04jd) {
                if (c04jd.LIZIZ == RoomDataType.ALL_ROOM) {
                    LJIILL(context2.LJIJ, context2);
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            public static void LJIILL(Room room, C1116204Ib c1116204Ib) {
                Bundle bundle;
                LiveData factor;
                if (room == null || (bundle = c1116204Ib.LIZLLL) == null) {
                    return;
                }
                int vrGyroExperimentValue = -1;
                int i = bundle.getInt("live.intent.extra.EXTRA_VR_GYRO_STATUS", -1);
                IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
                if (iHostAction != null) {
                    vrGyroExperimentValue = iHostAction.getVrGyroExperimentValue();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("vrGyroStatus in bundle is ");
                sb.append(i);
                ALogger.i("VrGyroStatus", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("vrGyroStatus in VrUtils is ");
                VrUtils.LIZ.getClass();
                sb2.append(VrUtils.LJ);
                ALogger.i("VrGyroStatus", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("vrGyroStatus in host is ");
                sb3.append(vrGyroExperimentValue);
                ALogger.i("VrGyroStatus", StringBuilderCache.release(sb3));
                if (VrUtils.LJJ(room, C04IU.LIZLLL(c1116204Ib)) && VrUtils.LJI(room)) {
                    VrUtils.LJ = 0;
                    ALogger.i("VrGyroStatus", "Open gyro status for vs room or media room with vr camera.");
                } else if (!room.isVrRoom()) {
                    VrUtils.LJ = 2;
                    ALogger.i("VrGyroStatus", "Close gyro status for room with no vr");
                } else if (vrGyroExperimentValue >= 0) {
                    ALogger.i("VrGyroStatus", "Update gyro status in VrUtils with value in host.");
                    VrUtils.LJ = vrGyroExperimentValue;
                }
                C1116504Ie c1116504Ie = (C1116504Ie) c1116204Ib.LIZIZ("RoomDataConst_live_room_player_context");
                int gyroStatusInitial = c1116504Ie.LIZLLL.getGyroStatusInitial();
                int i2 = VrUtils.LJ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Gyro status in LivePlayerClient is ");
                sb4.append(gyroStatusInitial);
                ALogger.i("VrGyroStatus", StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("After set gyro status in VrUtils is ");
                sb5.append(i2);
                ALogger.i("VrGyroStatus", StringBuilderCache.release(sb5));
                if (c1116504Ie.LIZLLL != null && gyroStatusInitial != i2) {
                    ALogger.i("VrGyroStatus", "Update gyro status to player client.");
                    IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                    if (iStrategyService != null && (factor = iStrategyService.getFactor("vr_stream_downgrade_level", (String) 0, false, true)) != null && ((Integer) factor.getValue()).intValue() >= 1) {
                        c1116504Ie.LIZLLL.setGyroStatusInitial(2);
                    } else {
                        c1116504Ie.LIZLLL.setGyroStatusInitial(i2);
                    }
                }
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                if (containerLifecycle == ContainerLifecycle.ON_INTERACTION_UPDATE_ROOM) {
                    LJIILL(context2.LJIJ, context2);
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04I4
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJ(C1116204Ib c1116204Ib) {
                if (c1116204Ib.LIZJ != null) {
                    ILiveRoomController liveRoomController = ((IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class)).getLiveRoomController(c1116204Ib.LIZJ.longValue(), ((Integer) c1116204Ib.LJIIZILJ.get("room_controller_unique_key", (String) 0)).intValue());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("code: ");
                    sb.append(c1116204Ib.LJIIZILJ.get("room_controller_unique_key", (String) 0));
                    ALogger.i("exitRoom", StringBuilderCache.release(sb));
                    liveRoomController.onExitRoom();
                }
            }

            @Override // X.AbstractC1132304Og
            public final void LJII(C1116204Ib context2, C04JD c04jd) {
                boolean z;
                RoomCart roomCart;
                if (c04jd.LIZIZ == RoomDataType.ALL_ROOM) {
                    C04N8 value2 = C04N9.LIZ.getValue();
                    if (value2.LIZ && context2.LJIJ != null) {
                        if (!LiveEnterRoomControllerUtilKt.getHasEcommerceInjected() && value2.LIZIZ && (roomCart = context2.LJIJ.roomCart) != null && roomCart.showCart == 1) {
                            if (ServiceManager.getService(IHostCommerceServiceLive.class) != null) {
                                boolean zEnableFullLiveCommerce = ((IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class)).enableFullLiveCommerce();
                                if (LiveFlavorUtils.isDylite && !zEnableFullLiveCommerce) {
                                    ((IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class)).injectMessage();
                                    LiveEnterRoomControllerUtilKt.setHasEcommerceInjected(true);
                                } else {
                                    ((IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class)).callInjection();
                                    LiveEnterRoomControllerUtilKt.setHasEcommerceInjected(true);
                                }
                                if (!LiveEnterRoomControllerUtilKt.getHasAdCouponInjected() && value2.LJ && LiveFlavorUtils.isDouyin && ServiceManager.getService(IHostLiveAd.class) != null) {
                                    ((IHostLiveAd) ServiceManager.getService(IHostLiveAd.class)).callInjectAdController();
                                    LiveEnterRoomControllerUtilKt.setHasAdCouponInjected(true);
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                            ExternalFunctionInjectorService.checkCommerceServiceState("LivePlayFragment");
                        } else {
                            z = false;
                        }
                        if (context2.LJIJ.isLifeLocal() && !LiveEnterRoomControllerUtilKt.getHasLocalLifeInjected() && value2.LIZJ && LiveFlavorUtils.isDouyin && ServiceManager.getService(IHostLiveLocalLife.class) != null) {
                            ((IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class)).initRoomController();
                            LiveEnterRoomControllerUtilKt.setHasLocalLifeInjected(true);
                            z = true;
                        }
                        Room room = context2.LJIJ;
                        if (room.businessLive == 1) {
                            long j = room.mRoomAuthStatus.commerceCard;
                            if ((j == 0 || j == 1) && !LiveEnterRoomControllerUtilKt.getHasAdWindmillInjected() && value2.LIZLLL && LiveFlavorUtils.isDouyin && ServiceManager.getService(IHostLiveAd.class) != null) {
                                ((IHostLiveAd) ServiceManager.getService(IHostLiveAd.class)).callInjectWindmillController();
                                LiveEnterRoomControllerUtilKt.setHasAdWindmillInjected(true);
                                z = true;
                            }
                        }
                        if (context2.LJIJ.isGameCPRoom() && !LiveEnterRoomControllerUtilKt.getHasGameCpInjected() && value2.LJFF && ((IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class)).getGameCpLiveService() != null && ((IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class)).getGameCpLiveService().getGameCpRoomControllerProvider() != null && (((IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class)).getGameCpLiveService().getGameCpRoomControllerProvider() instanceof ILiveRoomControllerProvider)) {
                            ((ExternalFunctionInjectorService) ServiceManager.getService(ExternalFunctionInjectorService.class)).injectRoomControllerProvider((ILiveRoomControllerProvider) ((IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class)).getGameCpLiveService().getGameCpRoomControllerProvider());
                            LiveEnterRoomControllerUtilKt.setHasGameCpInjected(true);
                        } else if (z) {
                        }
                        ILiveRoomController liveRoomController = ((IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class)).getLiveRoomController(String.valueOf(context2.LJIJ.getRoomId()), ((Integer) context2.LJIIZILJ.get("room_controller_unique_key", (String) 0)).intValue(), ILiveRoomControllerProvider.ProviderSource.DEFAULT);
                        liveRoomController.onContextAttached(context2.LJIIJ);
                        liveRoomController.onActivityCreated();
                        liveRoomController.onCreate();
                        liveRoomController.onStart();
                    }
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.AbstractC1132304Og
            public final void LIZLLL(C1116204Ib context2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
                IExternalFunctionInjector iExternalFunctionInjector;
                Long l;
                if (containerLifecycle == ContainerLifecycle.ON_DESTROY && (iExternalFunctionInjector = (IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class)) != null && (l = context2.LIZJ) != null) {
                    iExternalFunctionInjector.clearLiveRoomController(String.valueOf(l), context2.LJII.hashCode());
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new C1116004Hz());
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04Ig
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJII(C1116204Ib context2, C04JD c04jd) {
                Bundle bundle;
                if (c04jd.LIZIZ == RoomDataType.ALL_ROOM && (bundle = context2.LIZLLL) != null && bundle.getBoolean("with_digg_task", false)) {
                    ((IDiggService) ServiceManager.getService(IDiggService.class)).sendDiggMessage(context2.LJIJ, 1);
                    context2.LIZLLL.remove("with_digg_task");
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04IY
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJII(C1116204Ib context2, C04JD c04jd) {
                if (c04jd.LIZIZ == RoomDataType.ALL_ROOM) {
                    C1783506ru c1783506ru = new C1783506ru();
                    C04IU.LIZLLL(context2).qm1().setValue(c1783506ru);
                    C1783606rv c1783606rv = C1783506ru.d;
                    Map<String, String> map = context2.LJIJ.anchorAbMap;
                    c1783606rv.getClass();
                    C1783606rv.LIZLLL(c1783506ru, map);
                    Room room = context2.LJIJ;
                    if (room.anchorAbMap != null) {
                        C04NA.LIZ(Long.valueOf(room.getRoomId()), context2.LJIJ.anchorAbMap);
                    }
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new C04I8());
        arrayList.add(new C04IH());
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04Ih
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJ(C1116204Ib context2) {
                Room room;
                DataCenter dataCenter;
                IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class);
                if (iHostLiveLocalLife != null && iHostLiveLocalLife.getLiveLifeIconButtonOptEnable() && (room = context2.LJIJ) != null && (dataCenter = context2.LJIIZILJ) != null && context2.LJIIIZ != null) {
                    ((LiveLocalLifeDataViewModel) ViewModelProviders.of((FragmentActivity) context2.LJIIIZ).get(LiveLocalLifeDataViewModel.class)).Yk1(DataCenterExtensionsKt.LIZ(Long.valueOf(room.getId()), dataCenter));
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        arrayList.add(new C1117104Ik());
        arrayList.add(new AbstractC1132304Og<LiveContext>() { // from class: X.04IM
            @Override // X.C04Q5
            public final LiveContext LIZIZ() {
                return null;
            }

            @Override // X.AbstractC1132304Og
            public final void LJIIIZ(C1116204Ib context2) throws JSONException {
                JSONObject jSONObject;
                DataCenter dataCenter;
                Bundle bundle;
                String string;
                String strOptString;
                if (LiveInfraSettingKeys.LIVE_ADD_ADDRESS_INFO_IN_SHORT_TOUCH_REQUEST_ENABLE.getValue().booleanValue()) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    try {
                        bundle = context2.LIZLLL;
                    } catch (JSONException e) {
                        e = e;
                        jSONObject = null;
                    }
                    if (bundle != null && (string = bundle.getString("live_recommend_info")) != null && !string.equals("") && (strOptString = new JSONObject(string).optString("hourly_arrived_live_info", null)) != null && !strOptString.equals("")) {
                        JSONObject jSONObject2 = new JSONObject(strOptString);
                        jSONObject = new JSONObject();
                        try {
                            if (jSONObject2.has("receive_address_id")) {
                                jSONObject.put("receive_address_id", jSONObject2.optString("receive_address_id"));
                            }
                            if (jSONObject2.has("address_type")) {
                                jSONObject.put("address_type", jSONObject2.optInt("address_type"));
                            }
                            if (jSONObject2.has("store_id")) {
                                jSONObject.put("store_id", jSONObject2.optString("store_id"));
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.com21.aud72.sho104", "ghou3arrlivi", "org/json/JSONException", ProfileManager.VERSION);
                            SafetyGuard.ensureNotReachHere(e, "parse hourlyArrivedLiveInfo error");
                            if (jSONObject != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            }
                            dataCenter = context2.LJIIZILJ;
                            if (dataCenter != null) {
                                dataCenter.lambda$put$1("hourly_arrived_live_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            }
                            Intrinsics.checkNotNullParameter(context2, "context");
                        }
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    }
                    dataCenter = context2.LJIIZILJ;
                    if (dataCenter != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                        dataCenter.lambda$put$1("hourly_arrived_live_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                }
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRoomContextBusinessList time=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1136204Pt.LIZJ("time", StringBuilderCache.release(sb));
        c1132404Oh.addBusinessUnit(arrayList);
        if (context != null) {
            context.LJII = containerFragment;
            context.LIZJ(InterfaceC1122804Kp.class, containerService);
        }
        C04J2 c04j2 = new C04J2(context);
        this.d = c04j2;
        if (context != null) {
            context.LIZJ(InterfaceC1116404Id.class, new RealRoomCallbackService(context, this, c04j2));
        }
        c1132404Oh.transition(LiveRoomNewState.ROOM_CONTAINER_INIT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.04JE] */
    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        C1116604If c1116604If;
        C1116604If c1116604If2;
        C1116604If c1116604If3;
        C1116204Ib c1116204Ib;
        InterfaceC282640Avj interfaceC282640AvjParentPage;
        InterfaceC282640Avj realAction;
        C04K2 c04k2G7;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        IRoomLifecycleObserver.DefaultImpls.onRoomExitV2(this, j, userId, z, room, error, reason);
        InterfaceC1116404Id interfaceC1116404IdLIZIZ = LIZIZ();
        if (interfaceC1116404IdLIZIZ != null && (interfaceC282640AvjParentPage = interfaceC1116404IdLIZIZ.parentPage()) != null && (realAction = interfaceC282640AvjParentPage.getRealAction()) != null && (c04k2G7 = realAction.g7()) != null) {
            c04k2G7.LJIJ(room);
        }
        C04J2 c04j2 = this.d;
        if (c04j2 != null) {
            C04IW c04iw = c04j2.LIZIZ;
            c04iw.LJIILLIIL = error;
            c04iw.LJIIZILJ = reason;
        }
        C1116204Ib c1116204Ib2 = this.b;
        if (c1116204Ib2 != null) {
            c1116204Ib2.LJIJI = Boolean.FALSE;
        }
        transition(LiveRoomNewState.ROOM_STOP_ROOM_FINISH);
        if ((reason instanceof EndReason.JUMP_TO_OTHER) && (c1116204Ib = this.b) != null) {
            ((InterfaceC1119404Jh) c1116204Ib.LIZ(InterfaceC1119404Jh.class)).xt0(this.b, new Runnable() { // from class: X.04JE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1132404Oh c1132404Oh = this.a.e;
                    C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
                    ContainerLifecycle containerLifecycle = ContainerLifecycle.ROOM_DISPOSE_CONTEXT;
                    c1120404Jr.getClass();
                    c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
                }
            });
        }
        C1116204Ib c1116204Ib3 = this.b;
        if (c1116204Ib3 != null && (c1116604If3 = c1116204Ib3.LJJIFFI) != null) {
            c1116604If3.LJIIJJI = System.currentTimeMillis();
        }
        C1116204Ib c1116204Ib4 = this.b;
        if (c1116204Ib4 != null && (c1116604If2 = c1116204Ib4.LJJIFFI) != null) {
            c1116604If2.LJIIJ = Boolean.TRUE;
        }
        if (c1116204Ib4 != null) {
            c1116604If = c1116204Ib4.LJJIFFI;
        } else {
            c1116604If = null;
        }
        C1131504Ny.LIZJ(c1116604If);
    }
}
