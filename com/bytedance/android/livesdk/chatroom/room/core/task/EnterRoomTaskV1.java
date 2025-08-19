package com.bytedance.android.livesdk.chatroom.room.core.task;

import X.AbstractC212611182c;
import X.AbstractC904960ZVj;
import X.AbstractC919760Zvv;
import X.C284470Ayg;
import X.C307960BvT;
import X.C903530ZPw;
import X.C919500ZvV;
import X.C919660Zvl;
import X.C919670Zvm;
import X.C919790Zvy;
import X.C919820Zw1;
import Y.AObjectS160S0100000_22;
import Y.AObjectS78S0200000_22;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.business.permission.IRoomForceLoginHelper;
import com.bytedance.android.livesdk.chatroom.room.core.task.EnterRoomTaskV1;
import com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager;
import com.bytedance.android.livesdk.chatroom.room.engine.RoomEngine$lifecycleObserver$1;
import com.bytedance.android.livesdk.config.LIVE_PREVIEW_ENTER_ROOM_SMOOTH;
import com.bytedance.android.livesdk.config.RetryEnterRoomConfig;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class EnterRoomTaskV1 extends AbstractC919760Zvv {
    public final AbstractC904960ZVj b;
    public final IRoomLifecycleObserver c;
    public C919670Zvm d;
    public boolean e;

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "EnterRoomTaskV1";
    }

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", Long.valueOf(this.b.LJIIL));
        return linkedHashMap;
    }

    public final void LIZIZ() {
        Room room;
        List<Long> list;
        Integer value = LIVE_PREVIEW_ENTER_ROOM_SMOOTH.INSTANCE.getValue();
        if (value != null) {
            int iIntValue = value.intValue();
            if ((iIntValue != 2 && iIntValue != 3) || (room = this.b.LJJZ) == null) {
                return;
            }
            Map<String, Long> map = room.linkMap;
            if (map == null || (!map.containsKey(String.valueOf(5)) && !map.containsKey(String.valueOf(8)) && !map.containsKey(String.valueOf(9)) && !map.containsKey(String.valueOf(12)))) {
                LinkerDetail linkerDetail = room.linkerDetail;
                if (linkerDetail != null) {
                    list = linkerDetail.playModes;
                } else {
                    list = null;
                }
                if (!LinkMicPlayMode.needFetchEnterInfo(list)) {
                    return;
                }
            }
            IEnterRoomController iEnterRoomController = this.b.LJIIZILJ;
            if (iEnterRoomController != null) {
                iEnterRoomController.enterRoomInfo(room.getRoomId());
            }
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
            if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                multiSceneEnterRoomStatisticsUtilsLIZ.LJIIIZ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r10 = this;
            X.0Zvm r4 = r10.d
            if (r4 != 0) goto L5
            return
        L5:
            X.0ZVj r2 = r10.b
            java.lang.Class<com.bytedance.android.livesdk.api.IRoomModuleService> r0 = com.bytedance.android.livesdk.api.IRoomModuleService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.api.IRoomModuleService r3 = (com.bytedance.android.livesdk.api.IRoomModuleService) r3
            if (r3 == 0) goto L40
            X.0ZVj r0 = r10.b
            long r5 = r0.LJIIL
            java.lang.String r7 = r0.LJJIJIIJIL
            com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo r8 = r0.LJFF
            com.bytedance.android.livesdkapi.depend.model.live.Room r9 = r0.LJJZ
            com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController r1 = r3.newEnterRoomController(r4, r5, r7, r8, r9)
            if (r1 == 0) goto L40
            r0 = 0
            r1.setEnableSplit(r0)
            r1.setEnableBackend(r0)
            r10.LIZIZ()
            X.0ZVj r0 = r10.b
            boolean r0 = r0.LJJIJ
            r1.start(r0)
        L32:
            r2.LJIIZILJ = r1
            X.0ZVj r0 = r10.b
            com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub r0 = r0.LJ
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.LJJIIZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
            return
        L40:
            r1 = 0
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.core.task.EnterRoomTaskV1.LJ():void");
    }

    @Override // X.AbstractC919760Zvv
    public final void LIZ(Map<String, ? extends Object> extra) {
        long j;
        IRoomForceLoginHelper roomForceLoginHelper;
        AbstractC904960ZVj abstractC904960ZVj;
        LifecycleOwner lifecycleOwnerLJ;
        AbstractC904960ZVj abstractC904960ZVj2;
        LiveZygoteEventHub liveZygoteEventHub;
        MutableLiveData<Integer> mutableLiveData;
        LifecycleOwner lifecycleOwnerLJ2;
        RetryEnterRoomConfig retryEnterRoomConfig;
        AbstractC904960ZVj abstractC904960ZVj3;
        LiveZygoteEventHub liveZygoteEventHub2;
        MutableLiveData<Long> mutableLiveData2;
        IEnterRoomController iEnterRoomController;
        Long lValueOf;
        IEnterRoomController iEnterRoomController2;
        C919820Zw1 c919820Zw1;
        Room room;
        C919820Zw1 c919820Zw12;
        Room room2;
        Bundle arguments;
        C903530ZPw c903530ZPwContext;
        Intrinsics.checkNotNullParameter(extra, "extra");
        ALogger.d("BackendTask", "正式进房任务enterRoomTask");
        MutableLiveData<Boolean> mutableLiveData3 = this.b.LJ.LIZJ;
        Boolean bool = Boolean.FALSE;
        mutableLiveData3.setValue(bool);
        AbstractC904960ZVj abstractC904960ZVj4 = this.b;
        abstractC904960ZVj4.LJJLIIIJJI = false;
        ILivePlayerClient playerClient = RoomBaseSessionExtKt.getPlayerClient(abstractC904960ZVj4);
        if (playerClient != null && (c903530ZPwContext = playerClient.context()) != null) {
            c903530ZPwContext.LJIIJ = bool;
        }
        AbstractC904960ZVj abstractC904960ZVj5 = this.b;
        final String str = abstractC904960ZVj5.LJJIIZI;
        Fragment fragmentInvoke = abstractC904960ZVj5.LJJIJL.invoke();
        if (fragmentInvoke != null && (arguments = fragmentInvoke.getArguments()) != null) {
            j = arguments.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME");
        } else {
            j = -1;
        }
        if (this.b.LIZIZ() == LiveRoomState.LIVE_STARTED) {
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterroom error, room started ");
            sb.append(this.b.LJIIL);
            String strRelease = StringBuilderCache.release(sb);
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LIZLLL("ttlive_room", strRelease);
            C919790Zvy c919790Zvy = C919790Zvy.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("session.curState ");
            sb2.append(this.b.LIZIZ().name());
            c919790Zvy.logRoomTask(this, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error_return_status", StringBuilderCache.release(sb2))), str);
            return;
        }
        LiveTraceLogger liveTraceLoggerInst2 = LiveTraceLogger.inst();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("enterroom task id ");
        sb3.append(this.b.LJIIL);
        String strRelease2 = StringBuilderCache.release(sb3);
        liveTraceLoggerInst2.getClass();
        AbstractC212611182c.LIZ("ttlive_room", strRelease2);
        IEnterRoomController iEnterRoomController3 = this.b.LJIIZILJ;
        if (iEnterRoomController3 != null) {
            iEnterRoomController3.stop();
        }
        LinkerDetail linkerDetail = null;
        this.b.LJIIZILJ = null;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        LiveTraceLogger liveTraceLoggerInst3 = LiveTraceLogger.inst();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("normal enter room start duration ");
        sb4.append(jCurrentTimeMillis);
        sb4.append(" ms");
        String strRelease3 = StringBuilderCache.release(sb4);
        liveTraceLoggerInst3.getClass();
        AbstractC212611182c.LIZ("enter_room_duration", strRelease3);
        final C919670Zvm c919670Zvm = new C919670Zvm(this, j, str);
        this.d = c919670Zvm;
        IEnterRoomController iEnterRoomController4 = this.b.LJIJ;
        if (C284470Ayg.LIZIZ() && iEnterRoomController4 != null && iEnterRoomController4.getRoomId() == this.b.LJIIL) {
            if (!iEnterRoomController4.isEntering() && (iEnterRoomController4.getResult() instanceof C919820Zw1)) {
                this.b.LJJLIIIJJI = true;
                C284470Ayg.LJI("pre enter room success on enter room, use pre enter room");
                C919790Zvy.LIZ.logRoomTask(this, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pre_enter", "success")), str);
                this.b.LJIIZILJ = iEnterRoomController4;
                Object result = iEnterRoomController4.getResult();
                if ((result instanceof C919820Zw1) && (c919820Zw12 = (C919820Zw1) result) != null && (room2 = c919820Zw12.LIZ) != null) {
                    lValueOf = Long.valueOf(room2.getRoomId());
                } else {
                    lValueOf = null;
                }
                Object result2 = iEnterRoomController4.getResult();
                if ((result2 instanceof C919820Zw1) && (c919820Zw1 = (C919820Zw1) result2) != null && (room = c919820Zw1.LIZ) != null) {
                    linkerDetail = room.linkerDetail;
                }
                LIZJ(lValueOf, linkerDetail, "pre_enter_done");
                if (this.b.LJJLJLI && !LiveInfraSettingKeys.LIVE_BACKEND_TASK_CONFIG.getValue().LIZJ() && !iEnterRoomController4.LIZIZ() && (iEnterRoomController2 = this.b.LJIIZILJ) != null) {
                    iEnterRoomController2.LIZ();
                }
                c919670Zvm.onEnterSucceed(iEnterRoomController4.getResult());
            } else if (iEnterRoomController4.isEntering()) {
                this.b.LJJLIIIJJI = true;
                C284470Ayg.LJI("pre enter room is entering, wait result back");
                AbstractC904960ZVj abstractC904960ZVj6 = this.b;
                abstractC904960ZVj6.LJIIZILJ = abstractC904960ZVj6.LJIJ;
                if (abstractC904960ZVj6.LJJLJLI && !LiveInfraSettingKeys.LIVE_BACKEND_TASK_CONFIG.getValue().LIZJ() && !iEnterRoomController4.LIZIZ() && (iEnterRoomController = this.b.LJIIZILJ) != null) {
                    iEnterRoomController.LIZ();
                }
                this.b.LJJJIL = new IEnterRoomController.EnterListener() { // from class: X.0Zvj
                    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
                    public final void onEnterRoomInfo(Object obj) {
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
                    public final void onSplitEnterRoom(Room room3) {
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
                    public final void onEnterSucceed(Object obj) {
                        C919820Zw1 c919820Zw13;
                        Long lValueOf2;
                        LinkerDetail linkerDetail2 = null;
                        if ((obj instanceof C919820Zw1) && (c919820Zw13 = (C919820Zw1) obj) != null) {
                            C284470Ayg.LJI("pre enter room success, use result");
                            C919790Zvy.LIZ.logRoomTask(this.LIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pre_enter", "waiting success")), str);
                            EnterRoomTaskV1 enterRoomTaskV1 = this.LIZ;
                            if (!enterRoomTaskV1.e) {
                                Room room3 = c919820Zw13.LIZ;
                                if (room3 != null) {
                                    lValueOf2 = Long.valueOf(room3.getRoomId());
                                } else {
                                    lValueOf2 = null;
                                }
                                Room room4 = c919820Zw13.LIZ;
                                if (room4 != null) {
                                    linkerDetail2 = room4.linkerDetail;
                                }
                                enterRoomTaskV1.LIZJ(lValueOf2, linkerDetail2, "pre_enter_success");
                            }
                            c919670Zvm.onEnterSucceed(c919820Zw13);
                        }
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
                    public final void onEnterFailed(int i, String str2, String str3, String str4) {
                        IEnterRoomController.EnterListener enterListener;
                        this.LIZ.getClass();
                        if ((i == 4001047 || i == -10002) && (enterListener = c919670Zvm) != null) {
                            enterListener.onEnterFailed(i, str2, str3, str4);
                            return;
                        }
                        C284470Ayg.LJI("pre enter room failed, try normal enter room");
                        C919790Zvy.LIZ.logRoomTask(this.LIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pre_enter", "waiting error")), str);
                        EnterRoomTaskV1.LIZLLL(this.LIZ, c919670Zvm);
                    }
                };
                Lazy<PreEnterRoomManager> lazy = PreEnterRoomManager.LJII;
                PreEnterRoomManager preEnterRoomManagerLIZ = C919500ZvV.LIZ();
                AbstractC904960ZVj abstractC904960ZVj7 = this.b;
                long j2 = abstractC904960ZVj7.LJIIL;
                IEnterRoomController.EnterListener enterListener = abstractC904960ZVj7.LJJJIL;
                IEnterRoomController iEnterRoomController5 = preEnterRoomManagerLIZ.LIZ;
                if (iEnterRoomController5 != null && j2 == iEnterRoomController5.getRoomId()) {
                    preEnterRoomManagerLIZ.LIZIZ = enterListener;
                }
                LIZJ(Long.valueOf(this.b.LJIIL), this.b.LJFF.getLinkerDetail(), "pre_entering");
            } else {
                C284470Ayg.LJI("pre enter room failed, try normal enter room");
                C919790Zvy.LIZ.logRoomTask(this, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pre_enter", "just failed")), str);
                LIZLLL(this, c919670Zvm);
            }
        } else {
            C919790Zvy.LIZ.logRoomTask(this, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pre_enter", "not trigger")), str);
            LIZLLL(this, c919670Zvm);
        }
        AbstractC904960ZVj abstractC904960ZVj8 = this.b;
        if (abstractC904960ZVj8 != null && (lifecycleOwnerLJ2 = abstractC904960ZVj8.LJ()) != null && (retryEnterRoomConfig = C919660Zvl.LIZ) != null && retryEnterRoomConfig.isOn() && (abstractC904960ZVj3 = this.b) != null && (liveZygoteEventHub2 = abstractC904960ZVj3.LJ) != null && (mutableLiveData2 = liveZygoteEventHub2.LJJIFFI) != null) {
            mutableLiveData2.observe(lifecycleOwnerLJ2, new AObjectS160S0100000_22(this, 90));
        }
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (roomForceLoginHelper = iRoomModuleService.getRoomForceLoginHelper()) != null && roomForceLoginHelper.enableForceLogin() && (abstractC904960ZVj = this.b) != null && (lifecycleOwnerLJ = abstractC904960ZVj.LJ()) != null && (abstractC904960ZVj2 = this.b) != null && (liveZygoteEventHub = abstractC904960ZVj2.LJ) != null && (mutableLiveData = liveZygoteEventHub.LJJII) != null) {
            mutableLiveData.observe(lifecycleOwnerLJ, new AObjectS78S0200000_22(this, lifecycleOwnerLJ, 2));
        }
    }

    public EnterRoomTaskV1(AbstractC904960ZVj session, RoomEngine$lifecycleObserver$1 observer) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b = session;
        this.c = observer;
    }

    public static final void LIZLLL(EnterRoomTaskV1 enterRoomTaskV1, IEnterRoomController.EnterListener enterListener) {
        IEnterRoomController iEnterRoomControllerNewEnterRoomController;
        IEnterRoomController iEnterRoomController;
        IEnterRoomController iEnterRoomController2;
        AbstractC904960ZVj abstractC904960ZVj = enterRoomTaskV1.b;
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null) {
            AbstractC904960ZVj abstractC904960ZVj2 = enterRoomTaskV1.b;
            iEnterRoomControllerNewEnterRoomController = iRoomModuleService.newEnterRoomController(enterListener, abstractC904960ZVj2.LJIIL, abstractC904960ZVj2.LJJIJIIJIL, abstractC904960ZVj2.LJFF, abstractC904960ZVj2.LJJZ);
        } else {
            iEnterRoomControllerNewEnterRoomController = null;
        }
        abstractC904960ZVj.LJIIZILJ = iEnterRoomControllerNewEnterRoomController;
        enterRoomTaskV1.LIZIZ();
        AbstractC904960ZVj abstractC904960ZVj3 = enterRoomTaskV1.b;
        IEnterRoomController iEnterRoomController3 = abstractC904960ZVj3.LJIIZILJ;
        if (iEnterRoomController3 != null) {
            iEnterRoomController3.start(abstractC904960ZVj3.LJJIJ);
        }
        if (!LiveInfraSettingKeys.LIVE_BACKEND_TASK_CONFIG.getValue().LIZJ()) {
            AbstractC904960ZVj abstractC904960ZVj4 = enterRoomTaskV1.b;
            if ((!abstractC904960ZVj4.LJJLJLI || (iEnterRoomController2 = abstractC904960ZVj4.LJIJ) == null || !iEnterRoomController2.LIZIZ()) && (iEnterRoomController = enterRoomTaskV1.b.LJIIZILJ) != null) {
                iEnterRoomController.LIZ();
            }
        }
        enterRoomTaskV1.b.LJ.LJJIIZ.postValue(Boolean.TRUE);
    }

    public final void LIZJ(Long l, LinkerDetail linkerDetail, String from) {
        List<Long> list;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try to get play mode enter info, from ");
        sb.append(from);
        ALogger.i("preEnterRoom", StringBuilderCache.release(sb));
        if (linkerDetail != null) {
            list = linkerDetail.playModes;
        } else {
            list = null;
        }
        if (LinkMicPlayMode.needFetchEnterInfo(list)) {
            if (l == null) {
                ALogger.e("preEnterRoom", "try to get play mode enter info, but room id is null");
                return;
            }
            this.e = true;
            IEnterRoomController iEnterRoomController = this.b.LJIIZILJ;
            if (iEnterRoomController != null) {
                iEnterRoomController.enterRoomInfoForPlayMode(l.longValue(), new ALambdaS906S0100000_22(this, 176));
            }
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
            if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                multiSceneEnterRoomStatisticsUtilsLIZ.LJIIIZ();
            }
        }
    }
}
