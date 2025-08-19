package com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine;

import X.AbstractC20896216j7;
import X.AbstractC20930516oe;
import X.C0AHR;
import X.C0Q6H;
import X.C1638940sdt;
import X.C20872616fJ;
import X.C20878916gK;
import X.C20880916ge;
import X.C20887416hh;
import X.C20892816iZ;
import X.C20898416jT;
import X.C20900116jk;
import X.C20902716kA;
import X.C20903816kL;
import X.C20905416kb;
import X.C20912516lk;
import X.C20912616ll;
import X.C20915516mE;
import X.C20915916mI;
import X.C20917316mW;
import X.C20917416mX;
import X.C20917616mZ;
import X.C20917716ma;
import X.C20917816mb;
import X.C20930316oc;
import X.C20948816rb;
import X.C20958016t5;
import X.C21000716zy;
import X.C21223317um;
import X.C21248617yr;
import X.C2482709hO;
import X.C2482809hP;
import X.C268160AWd;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC20897816jN;
import X.InterfaceC20901816k1;
import X.InterfaceC20905916kg;
import X.InterfaceC20910516lQ;
import X.InterfaceC20916916mS;
import X.InterfaceC20938316pu;
import X.InterfaceC20941316qO;
import X.InterfaceC20981816wv;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS0S1300200_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS3S0100200_43;
import Y.AObjectS44S0110000_43;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkStateMachineController;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleBarConfig;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleEndPunishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge;
import com.bytedance.android.livesdk.message.model.ILinkMicBattleEndPunishMessageBridge;
import com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes39.dex */
public final class PkStateMachineController {
    public final InterfaceC20901816k1 LIZ;
    public final InterfaceC20941316qO LIZIZ;
    public final Function0<Integer> LIZJ;
    public final boolean LIZLLL;
    public final IRoom LJ;
    public final InterfaceC1641590siA LJFF;
    public final MutableLiveData<AbstractC20896216j7> LJI;
    public final MutableLiveData LJII;
    public final C20930316oc LJIIIIZZ;
    public InterfaceC20916916mS LJIIIZ;
    public final AObjectS180S0100000_43 LJIIJ;
    public Disposable LJIIJJI;
    public final CompositeDisposable LJIIL;
    public C20912516lk LJIILIIL;
    public Disposable LJIILJJIL;
    public final PkBaseStateMachine LJIILL;

    public final C20912616ll LJFF() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.D();
        }
        return null;
    }

    public final AbstractC20930516oe LJ() {
        AbstractC20930516oe abstractC20930516oe = this.LJIILL.LIZIZ.LIZIZ.get();
        Intrinsics.checkNotNullExpressionValue(abstractC20930516oe, "get(...)");
        return abstractC20930516oe;
    }

    public final void LJIIIIZZ() {
        long channelId;
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        Observable<ExtraResponse<Object, Extra>> observableLJJJJJL;
        Disposable disposableSubscribe;
        InterfaceC20910516lQ interfaceC20910516lQ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        InterfaceC20938316pu interfaceC20938316puLLILIL = null;
        if (interfaceC20901816k1 != null) {
            interfaceC20938316puLLILIL = interfaceC20901816k1.LLILIL();
        }
        long battleId = 0;
        if (interfaceC20938316puLLILIL != null) {
            channelId = interfaceC20938316puLLILIL.getChannelId();
        } else {
            channelId = 0;
        }
        C20912516lk c20912516lk = this.LJIILIIL;
        if (c20912516lk != null && (interfaceC20910516lQ = c20912516lk.LIZ) != null) {
            battleId = interfaceC20910516lQ.getBattleId();
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 != null && (interfaceC20981816wvLLZ = interfaceC20901816k12.LLZ()) != null && (observableLJJJJJL = interfaceC20981816wvLLZ.LJJJJJL(channelId, battleId)) != null) {
            Scheduler schedulerIo = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
            Observable<ExtraResponse<Object, Extra>> observableSubscribeOn = observableLJJJJJL.subscribeOn(schedulerIo);
            if (observableSubscribeOn != null) {
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                Observable<ExtraResponse<Object, Extra>> observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS3S0100200_43(channelId, jCurrentTimeMillis, this, 1), 639), new AConsumerS130S0100000_43((Object) new AObjectS3S0100200_43(channelId, jCurrentTimeMillis, this, 2), 641))) != null) {
                    DisposableKt.bind(disposableSubscribe, this.LJIIL);
                }
            }
        }
    }

    public final void LIZ() {
        InterfaceC1641590siA interfaceC1641590siA = this.LJFF;
        if (interfaceC1641590siA != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            DisposableKt.bind(interfaceC1641590siA.i91(C2482809hP.LIZ(c2482709hO), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkStateMachineController$attach$1$1(this), 642)), this.LJIIL);
            DisposableKt.bind(interfaceC1641590siA.i91(C2482809hP.LIZJ(c2482709hO), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkStateMachineController$attach$1$2(this), 643)), this.LJIIL);
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LJII.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkStateMachineController$attach$1$3(this), 644)), this.LJIIL);
            DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIIIIZZ.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkStateMachineController$attach$1$4(this), 645)), this.LJIIL);
        }
        this.LJIIIIZZ.e.observeForever(this.LJIIJ);
    }

    public final void LJIIIZ(boolean z) {
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        ReadOnlyProperty readOnlyProperty = C21000716zy.LJJJJLI;
        KProperty<?>[] kPropertyArr = C21000716zy.LIZIZ;
        if (!((Boolean) readOnlyProperty.getValue(c21000716zy, kPropertyArr[47])).booleanValue()) {
            return;
        }
        Disposable disposable = this.LJIIJJI;
        if (disposable != null) {
            disposable.dispose();
        }
        long jLongValue = ((Number) C21000716zy.LJJJJZI.getValue(c21000716zy, kPropertyArr[50])).longValue() * 1000;
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(jLongValue, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        Disposable disposableSubscribe = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS44S0110000_43(this, z, 5), 638));
        DisposableKt.bind(disposableSubscribe, this.LJIIL);
        this.LJIIJJI = disposableSubscribe;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine.Source r25) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkStateMachineController.LIZIZ(com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine$Source):void");
    }

    public final void LJII(InterfaceC1638720sdX interfaceC1638720sdX) {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20900116jk c20900116jkI;
        InterfaceC20897816jN interfaceC20897816jN;
        C20898416jT c20898416jTYi1;
        PkBaseStateMachine.Source sourceLIZIZ;
        C20917316mW c20917316mW;
        InterfaceC20901816k1 interfaceC20901816k12;
        C20905416kb c20905416kbH;
        InterfaceC20905916kg interfaceC20905916kgLJII;
        IBattleMessageSetting battleSetting;
        Long lValueOf;
        Long lValueOf2;
        IBattleBarConfig barConfig;
        Long lValueOf3;
        InterfaceC20910516lQ interfaceC20910516lQ;
        InterfaceC20910516lQ interfaceC20910516lQ2;
        String method;
        String method2;
        String string;
        String string2;
        if (interfaceC1638720sdX == null) {
            return;
        }
        Map map = null;
        if (interfaceC1638720sdX instanceof ILinkMicBattleMessageBridge) {
            ILinkMicBattleMessage msg = (ILinkMicBattleMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleMessage.class);
            InterfaceC20916916mS interfaceC20916916mS = this.LJIIIZ;
            if (interfaceC20916916mS != null) {
                interfaceC20916916mS.Xw(msg);
            }
            C20912616ll c20912616llLJFF = LJFF();
            if (c20912616llLJFF != null) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("msg_id", String.valueOf(C1638940sdt.LIZ(msg)));
                ICommonMessageData commonData = msg.getCommonData();
                String str = "";
                if (commonData == null || (method = commonData.getMethod()) == null) {
                    method = "";
                }
                linkedHashMap.put("server_message_name", method);
                Map<String, IBattleUserInfo> battleUserInfoMap = msg.getBattleUserInfoMap();
                if (battleUserInfoMap != null) {
                    linkedHashMap.put("pk_user_cnt", Integer.valueOf(battleUserInfoMap.size()));
                    linkedHashMap.put("anchor_linked_count", String.valueOf(battleUserInfoMap.size()));
                    StringBuilder sb = new StringBuilder("{");
                    for (Map.Entry entry : MapsKt__MapsKt.toMap(battleUserInfoMap).entrySet()) {
                        sb.append((String) entry.getKey());
                        sb.append(':');
                        sb.append(C268160AWd.LIZ((IBattleUserInfo) entry.getValue()));
                        sb.append(';');
                    }
                    sb.append('}');
                    linkedHashMap.put("battle_user_info", sb.toString());
                }
                IBattleMessageSetting battleSetting2 = msg.getBattleSetting();
                if (battleSetting2 != null) {
                    linkedHashMap.put("pk_id", Long.valueOf(battleSetting2.getBattleId()));
                    linkedHashMap.put("pk_channel_id", Long.valueOf(battleSetting2.getChannelId()));
                    linkedHashMap.put("pk_duration", Long.valueOf(battleSetting2.getDuration()));
                    linkedHashMap.put("pk_start_time", Long.valueOf(battleSetting2.getStartTimeMs()));
                    linkedHashMap.put("pk_punish_duration", Long.valueOf(battleSetting2.getPunishDuration()));
                    linkedHashMap.put("pk_punish_start_time", Long.valueOf(battleSetting2.getPunishStartTimeMs()));
                    linkedHashMap.put("battle_type", Integer.valueOf(battleSetting2.getBattleType()));
                    IBattleConfigSetting battleConfigSetting = battleSetting2.getBattleConfigSetting();
                    String str2 = "0";
                    if (battleConfigSetting == null || (string = Integer.valueOf(battleConfigSetting.getPlayMode()).toString()) == null) {
                        string = "0";
                    }
                    linkedHashMap.put("battle_play_mode", string);
                    IBattleConfigSetting battleConfigSetting2 = battleSetting2.getBattleConfigSetting();
                    if (battleConfigSetting2 != null && (string2 = Integer.valueOf(battleConfigSetting2.getTeamMode()).toString()) != null) {
                        str2 = string2;
                    }
                    linkedHashMap.put("battle_team_mode", str2);
                }
                HashMap map2 = new HashMap();
                ICommonMessageData commonData2 = msg.getCommonData();
                if (commonData2 != null && (method2 = commonData2.getMethod()) != null) {
                    str = method2;
                }
                map2.put("server_message_name", str);
                if (c20912616llLJFF.LJIIJ()) {
                    C20912616ll.LJJI(c20912616llLJFF, "receive_battle_start_msg", linkedHashMap, map2, 4);
                } else {
                    c20912616llLJFF.LIZLLL(linkedHashMap);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("receive_battle_start_msg params=");
                    String json = GsonProtectorUtils.toJson(Json.getGson(), linkedHashMap);
                    Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                    sb2.append(json);
                    C20878916gK.LJ("ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb2));
                }
            }
            IBattleMessageSetting battleSetting3 = msg.getBattleSetting();
            if (battleSetting3 == null || Long.valueOf(battleSetting3.getBattleId()) == null || ((battleSetting = msg.getBattleSetting()) != null && battleSetting.getBattleId() == 0)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("illegal LinkMicBattleMessage ");
                sb3.append(msg);
                C21223317um.LIZJ(4, "ttlive_PkStateMachine", StringBuilderCache.release(sb3), null);
                return;
            }
            IBattleMessageSetting battleSetting4 = msg.getBattleSetting();
            if (battleSetting4 != null) {
                lValueOf = Long.valueOf(battleSetting4.getBattleId());
            } else {
                lValueOf = null;
            }
            C20912516lk c20912516lk = this.LJIILIIL;
            if (c20912516lk != null && (interfaceC20910516lQ2 = c20912516lk.LIZ) != null) {
                lValueOf2 = Long.valueOf(interfaceC20910516lQ2.getBattleId());
            } else {
                lValueOf2 = null;
            }
            if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("repeat for same battle_id ");
                C20912516lk c20912516lk2 = this.LJIILIIL;
                if (c20912516lk2 != null && (interfaceC20910516lQ = c20912516lk2.LIZ) != null) {
                    lValueOf3 = Long.valueOf(interfaceC20910516lQ.getBattleId());
                } else {
                    lValueOf3 = null;
                }
                sb4.append(lValueOf3);
                C21223317um.LIZJ(4, "ttlive_PkStateMachine", StringBuilderCache.release(sb4), null);
                return;
            }
            C21223317um.LIZJ(4, "ttlive_PkStateMachine", "message start", null);
            IBattleMessageSetting battleSetting5 = msg.getBattleSetting();
            Map<String, IBattleUserInfo> battleUserInfoMap2 = msg.getBattleUserInfoMap();
            IBattleMessageSetting battleSetting6 = msg.getBattleSetting();
            if (battleSetting6 != null) {
                barConfig = battleSetting6.getBarConfig();
            } else {
                barConfig = null;
            }
            C20917316mW c20917316mW2 = new C20917316mW(msg.getSkinType(), msg.getSkinConfig());
            Map<String, String> mapLIZ = C0Q6H.LIZ(msg.getEventTrackingInfo());
            IBattleAttachedInfo iBattleAttachedInfoLJ = C20948816rb.LJ(IBattleAttachedInfo.Companion, msg.getBattleAttachedInfo());
            if (iBattleAttachedInfoLJ == null) {
                iBattleAttachedInfoLJ = (IBattleAttachedInfo) ((FlexModel) C21248617yr.LIZLLL(IBattleAttachedInfo.class));
            }
            if (battleUserInfoMap2 != null) {
                map = MapsKt__MapsKt.toMap(battleUserInfoMap2);
            }
            this.LJIILL.LIZ(new C20917416mX(new C20912516lk(battleSetting5, map, null, null, 0L, barConfig, c20917316mW2, null, null, null, null, null, mapLIZ, null, iBattleAttachedInfoLJ, 12188)));
            return;
        }
        if (interfaceC1638720sdX instanceof ILinkMicBattleFinishMessageBridge) {
            ILinkMicBattleFinishMessage iLinkMicBattleFinishMessage = (ILinkMicBattleFinishMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleFinishMessage.class);
            InterfaceC20916916mS interfaceC20916916mS2 = this.LJIIIZ;
            if (interfaceC20916916mS2 != null) {
                interfaceC20916916mS2.cZ0(iLinkMicBattleFinishMessage);
            }
            if (LJI(this.LIZLLL, iLinkMicBattleFinishMessage)) {
                C20912616ll c20912616llLJFF2 = LJFF();
                if (c20912616llLJFF2 != null) {
                    c20912616llLJFF2.LJIL(iLinkMicBattleFinishMessage);
                }
                InterfaceC20901816k1 interfaceC20901816k13 = this.LIZ;
                if (interfaceC20901816k13 != null && interfaceC20901816k13.c1() != null) {
                    sourceLIZIZ = C20915516mE.LIZIZ(iLinkMicBattleFinishMessage.getEndReason());
                } else {
                    sourceLIZIZ = null;
                }
                if (this.LIZJ.invoke().intValue() == 1 && sourceLIZIZ == PkBaseStateMachine.Source.BattleFinishInstantKill) {
                    return;
                }
                AbstractC20930516oe abstractC20930516oe = this.LJIILL.LIZIZ.LIZIZ.get();
                Intrinsics.checkNotNullExpressionValue(abstractC20930516oe, "get(...)");
                AbstractC20930516oe abstractC20930516oe2 = abstractC20930516oe;
                if (iLinkMicBattleFinishMessage.getSkinConfig() != null) {
                    c20917316mW = new C20917316mW(iLinkMicBattleFinishMessage.getSkinType(), iLinkMicBattleFinishMessage.getSkinConfig());
                } else {
                    c20917316mW = abstractC20930516oe2.LIZ.LJI;
                }
                C20912516lk c20912516lkLIZIZ = C20915916mI.LIZIZ(iLinkMicBattleFinishMessage, abstractC20930516oe2.LIZ.LJFF, c20917316mW);
                if (sourceLIZIZ != PkBaseStateMachine.Source.BattleFinishTimeUp && sourceLIZIZ != PkBaseStateMachine.Source.BattleFinishInstantKill && sourceLIZIZ != PkBaseStateMachine.Source.ScoreControl) {
                    if (sourceLIZIZ != PkBaseStateMachine.Source.MultipleInvite && ((sourceLIZIZ != PkBaseStateMachine.Source.CutShort || ((interfaceC20901816k12 = this.LIZ) != null && (c20905416kbH = interfaceC20901816k12.h()) != null && (interfaceC20905916kgLJII = c20905416kbH.LJII()) != null && interfaceC20905916kgLJII.pm())) && sourceLIZIZ != PkBaseStateMachine.Source.RoomClose && sourceLIZIZ != PkBaseStateMachine.Source.NormalToMultiple && sourceLIZIZ != PkBaseStateMachine.Source.StartOpenGame)) {
                        if (sourceLIZIZ != PkBaseStateMachine.Source.RtcLinkerLeave) {
                            return;
                        }
                        this.LJIILL.LIZ(new C20917816mb(c20912516lkLIZIZ, sourceLIZIZ));
                        return;
                    }
                    this.LJIILL.LIZ(new C20917716ma(c20912516lkLIZIZ, sourceLIZIZ));
                    return;
                }
                if (!(abstractC20930516oe2 instanceof C20958016t5)) {
                    return;
                }
                this.LJIILL.LIZ(new C20917616mZ(c20912516lkLIZIZ, sourceLIZIZ));
                IBattleMessageSetting battleSetting7 = iLinkMicBattleFinishMessage.getBattleSetting();
                if (battleSetting7 == null || !C20892816iZ.LIZLLL(battleSetting7) || !this.LIZLLL) {
                    return;
                }
                C21223317um.LIZJ(4, "ttlive_PkStateMachine", "anchor call finishPk after getBattleState", null);
                if (C21000716zy.LIZ.LJII()) {
                    LJIIIIZZ();
                    return;
                } else {
                    LIZIZ(PkBaseStateMachine.Source.PunishTimeUp);
                    return;
                }
            }
            C20912616ll c20912616llLJFF3 = LJFF();
            if (c20912616llLJFF3 != null) {
                c20912616llLJFF3.LJIL(iLinkMicBattleFinishMessage);
            }
            if (iLinkMicBattleFinishMessage.getEndReason() == 0 && !this.LIZLLL) {
                LIZLLL(this, PkBaseStateMachine.Source.BattleFinishTimeUp, null, 0L, 62);
            }
            if (iLinkMicBattleFinishMessage.getEndReason() == 6) {
                LIZLLL(this, PkBaseStateMachine.Source.BattleFinishInstantKill, null, 0L, 62);
            }
            if (iLinkMicBattleFinishMessage.getEndReason() != 13) {
                return;
            }
            this.LJIILL.LIZ(new C20917716ma(new C20912516lk(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, 32767), PkBaseStateMachine.Source.MultipleInvite));
            return;
        }
        if (interfaceC1638720sdX instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) ((FlexModel) interfaceC1638720sdX).castTo(ILinkerMessage.class);
            if (this.LIZJ.invoke().intValue() == 1 || ((int) C20872616fJ.LIZJ(iLinkerMessageBridge)) != 7) {
                return;
            }
            C21000716zy c21000716zy = C21000716zy.LIZ;
            c21000716zy.getClass();
            if (((Boolean) C21000716zy.LJJJJJL.getValue(c21000716zy, C21000716zy.LIZIZ[45])).booleanValue() && (interfaceC20901816k1 = this.LIZ) != null && (c20900116jkI = interfaceC20901816k1.i()) != null && (interfaceC20897816jN = c20900116jkI.LIZJ) != null && (c20898416jTYi1 = interfaceC20897816jN.Yi1()) != null && c20898416jTYi1.LJI()) {
                AbstractC20930516oe abstractC20930516oeLJ = LJ();
                abstractC20930516oeLJ.getClass();
                if (abstractC20930516oeLJ instanceof C20958016t5) {
                    C21223317um.LIZJ(4, "ttlive_PkStateMachine", "ignore Linker leave message by setting", null);
                    return;
                }
            }
            this.LJIILL.LIZ(new C20917816mb(new C20912516lk(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, 32767), PkBaseStateMachine.Source.LinkerLeave));
            return;
        }
        if (!(interfaceC1638720sdX instanceof ILinkMicBattleEndPunishMessageBridge)) {
            return;
        }
        ILinkMicBattleEndPunishMessage iLinkMicBattleEndPunishMessage = (ILinkMicBattleEndPunishMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleEndPunishMessage.class);
        InterfaceC20916916mS interfaceC20916916mS3 = this.LJIIIZ;
        if (interfaceC20916916mS3 != null) {
            interfaceC20916916mS3.mo22do(iLinkMicBattleEndPunishMessage);
        }
        this.LJIILL.LIZ(new C20917716ma(new C20912516lk(iLinkMicBattleEndPunishMessage.getBattleSetting(), null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, 32766), PkBaseStateMachine.Source.MultipleInvite));
    }

    public final boolean LJI(boolean z, ILinkMicBattleFinishMessage iLinkMicBattleFinishMessage) {
        if (this.LIZJ.invoke().intValue() == 1) {
            return true;
        }
        if (iLinkMicBattleFinishMessage != null && iLinkMicBattleFinishMessage.getBreakthroughInfo() != null && iLinkMicBattleFinishMessage.getEndReason() == 7) {
            return true;
        }
        if (z) {
            C20887416hh c20887416hh = C20887416hh.LIZ;
            c20887416hh.getClass();
            return ((Boolean) C20887416hh.LJII.getValue(c20887416hh, C20887416hh.LIZIZ[5])).booleanValue();
        }
        C20887416hh c20887416hh2 = C20887416hh.LIZ;
        c20887416hh2.getClass();
        return ((Boolean) C20887416hh.LJIIIIZZ.getValue(c20887416hh2, C20887416hh.LIZIZ[6])).booleanValue();
    }

    public static void LIZLLL(PkStateMachineController pkStateMachineController, PkBaseStateMachine.Source source, String str, long j, int i) {
        C20903816kL c20903816kLN;
        long jLIZJ = j;
        String str2 = str;
        if ((i & 2) != 0) {
            str2 = "finish_pk";
        }
        if ((i & 4) != 0) {
            InterfaceC20901816k1 interfaceC20901816k1 = pkStateMachineController.LIZ;
            if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
                jLIZJ = c20903816kLN.LIZJ();
            } else {
                jLIZJ = 0;
            }
        }
        pkStateMachineController.LIZJ(source, str2, jLIZJ, null, null, null);
    }

    public PkStateMachineController(InterfaceC20901816k1 interfaceC20901816k1, AnchorLinkUserCenterV2 anchorLinkUserCenterV2, Function0 scene, boolean z, IRoom iRoom, InterfaceC1641590siA interfaceC1641590siA) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = anchorLinkUserCenterV2;
        this.LIZJ = scene;
        this.LIZLLL = z;
        this.LJ = iRoom;
        this.LJFF = interfaceC1641590siA;
        MutableLiveData<AbstractC20896216j7> mutableLiveData = new MutableLiveData<>();
        this.LJI = mutableLiveData;
        this.LJII = mutableLiveData;
        this.LJIIIIZZ = new C20930316oc(interfaceC20901816k1, scene);
        this.LJIIJ = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 108);
        this.LJIIL = new CompositeDisposable();
        this.LJIILL = new PkBaseStateMachine(new AObjectS332S0100000_43(this, 340));
    }

    public final void LIZJ(final PkBaseStateMachine.Source source, final String reqSrc, final long j, final Function2<? super IAnchorLinkUserList, ? super Long, Unit> function2, final Function2<? super Long, ? super Long, Unit> function22, Function1<? super Long, Unit> function1) {
        long jLIZLLL;
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        String anchorId;
        Disposable disposableSubscribe;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20902716kA c20902716kAM1;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBattleStats scene=");
        sb.append(this.LIZJ.invoke().intValue());
        sb.append(" channelId=");
        sb.append(j);
        sb.append(" from ");
        sb.append(source);
        sb.append(' ');
        sb.append(reqSrc);
        C20880916ge c20880916geLLLLZLL = null;
        C21223317um.LJ("ttlive_PkStateMachine", StringBuilderCache.release(sb), null);
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 != null) {
            c20880916geLLLLZLL = interfaceC20901816k12.LLLLZLL();
        }
        if (c20880916geLLLLZLL != null) {
            jLIZLLL = c20880916geLLLLZLL.LIZLLL();
        } else {
            jLIZLLL = 0;
        }
        if (j == 0 && (interfaceC20901816k1 = this.LIZ) != null && (c20902716kAM1 = interfaceC20901816k1.M1()) != null) {
            c20902716kAM1.LIZIZ("getBattleStats");
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20901816k1 interfaceC20901816k13 = this.LIZ;
        if (interfaceC20901816k13 != null && (interfaceC20981816wvLLZ = interfaceC20901816k13.LLZ()) != null) {
            int iIntValue = this.LIZJ.invoke().intValue();
            boolean z = !this.LIZLLL;
            IRoom iRoom = this.LJ;
            if (iRoom == null || (anchorId = iRoom.getAnchorId()) == null) {
                anchorId = "";
            }
            Observable observableLJIJ = interfaceC20981816wvLLZ.LJIJ(j, 2L, iIntValue, z, reqSrc, jLIZLLL, anchorId);
            if (observableLJIJ != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableLJIJ.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.16mH
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) throws JSONException {
                            InterfaceC20901816k1 interfaceC20901816k14;
                            C20902916kC c20902916kCN;
                            IAnchorLinkUserList iAnchorLinkUserList;
                            IBattleStatsMeta battleStatsMeta;
                            IAnchorLinkUserList.IBizExtra bizExtra;
                            AnchorLinkUserCenterV2 anchorLinkUserCenterV2;
                            IOpenGameInfoBridge openGameInfo;
                            String appId;
                            InterfaceC20916916mS interfaceC20916916mS;
                            IAnchorLinkUserList iAnchorLinkUserList2;
                            PkStateMachineController pkStateMachineController = this.a;
                            long j2 = j;
                            PkBaseStateMachine.Source source2 = source;
                            String str = reqSrc;
                            Function2 function23 = function2;
                            long j3 = jCurrentTimeMillis;
                            Function2 function24 = function22;
                            ExtraResponse<IAnchorLinkUserList, Extra> extraResponse = (ExtraResponse) obj;
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            C20912616ll c20912616llLJFF = pkStateMachineController.LJFF();
                            if (c20912616llLJFF != null) {
                                c20912616llLJFF.LJIILJJIL(pkStateMachineController.LIZJ.invoke().intValue(), j2, extraResponse, source2.toString(), str, null);
                            }
                            if (function23 != null) {
                                if (extraResponse != null) {
                                    iAnchorLinkUserList2 = extraResponse.LIZJ;
                                } else {
                                    iAnchorLinkUserList2 = null;
                                }
                                function23.invoke(iAnchorLinkUserList2, Long.valueOf(j3));
                            }
                            if (extraResponse != null && (iAnchorLinkUserList = extraResponse.LIZJ) != null && (battleStatsMeta = iAnchorLinkUserList.getBattleStatsMeta()) != null) {
                                IAnchorLinkUserList iAnchorLinkUserList3 = extraResponse.LIZJ;
                                if (iAnchorLinkUserList3 != null) {
                                    bizExtra = iAnchorLinkUserList3.getBizExtra();
                                } else {
                                    bizExtra = null;
                                }
                                C21223317um.LIZJ(4, "ttlive_PkStateMachine", "getBattleState succeed", null);
                                if (bizExtra != null && (interfaceC20916916mS = pkStateMachineController.LJIIIZ) != null) {
                                    interfaceC20916916mS.g50(bizExtra);
                                }
                                C20912516lk c20912516lkLIZ = C20915916mI.LIZ(battleStatsMeta);
                                if (bizExtra != null && (openGameInfo = bizExtra.getOpenGameInfo()) != null && (appId = openGameInfo.getAppId()) != null && appId.length() != 0) {
                                    pkStateMachineController.LJIILL.LIZ(C20919216mp.LIZJ);
                                } else if (source2 == PkBaseStateMachine.Source.MetaUpdate) {
                                    pkStateMachineController.LJIILL.LIZ(new C20917916mc(c20912516lkLIZ));
                                } else {
                                    pkStateMachineController.LJIILL.LIZ(new C20918216mf(c20912516lkLIZ, source2, true));
                                }
                                IBattleDataSetting battleSetting = battleStatsMeta.getBattleSetting();
                                if (battleSetting != null && C20892816iZ.LIZLLL(battleSetting) && pkStateMachineController.LIZLLL) {
                                    C21223317um.LIZJ(4, "ttlive_PkStateMachine", "anchor call finishPk after getBattleState", null);
                                    if (C21000716zy.LIZ.LJII()) {
                                        pkStateMachineController.LJIIIIZZ();
                                    } else {
                                        pkStateMachineController.LIZIZ(PkBaseStateMachine.Source.PunishTimeUp);
                                    }
                                }
                                InterfaceC20916916mS interfaceC20916916mS2 = pkStateMachineController.LJIIIZ;
                                if (interfaceC20916916mS2 != null) {
                                    interfaceC20916916mS2.c51(battleStatsMeta);
                                }
                                long j4 = jCurrentTimeMillis2 - j3;
                                int iIntValue2 = pkStateMachineController.LIZJ.invoke().intValue();
                                C20956516sq c20956516sq = C20956516sq.LIZ;
                                c20956516sq.getClass();
                                if (((Boolean) C20956516sq.LIZLLL.getValue(c20956516sq, C20956516sq.LIZIZ[1])).booleanValue()) {
                                    InterfaceC20941316qO interfaceC20941316qO = pkStateMachineController.LIZIZ;
                                    if ((interfaceC20941316qO instanceof AnchorLinkUserCenterV2) && (anchorLinkUserCenterV2 = (AnchorLinkUserCenterV2) interfaceC20941316qO) != null) {
                                        anchorLinkUserCenterV2.LJJIJLIJ("getBattleStats for double", extraResponse, j4, 2, iIntValue2, false);
                                    }
                                }
                                if (function24 != null) {
                                    function24.invoke(Long.valueOf(j3), Long.valueOf(jCurrentTimeMillis2));
                                }
                            } else {
                                pkStateMachineController.LJIILL.LIZ(C20918916mm.LIZJ);
                                if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "_retry", false, 2, (Object) null) && (interfaceC20901816k14 = pkStateMachineController.LIZ) != null && (c20902916kCN = interfaceC20901816k14.n()) != null && c20902916kCN.LIZ()) {
                                    PkStateMachineController.LIZLLL(pkStateMachineController, source2, "finish_pk_retry", 0L, 60);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, 636), new AConsumerS130S0100000_43((Object) new AObjectS0S1300200_43(this, j, source, reqSrc, function1, jCurrentTimeMillis, 2), 637))) != null) {
                        DisposableKt.bind(disposableSubscribe, this.LJIIL);
                    }
                }
            }
        }
    }
}
