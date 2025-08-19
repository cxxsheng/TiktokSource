package com.bytedance.android.live.revlink.impl.mergepk.pkmulti;

import X.AbstractC20930516oe;
import X.AnonymousClass1768;
import X.C01VQ;
import X.C08HG;
import X.C0AHR;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1419670mwE;
import X.C1627510sLS;
import X.C1638940sdt;
import X.C17C9;
import X.C17G4;
import X.C17PT;
import X.C183P;
import X.C1882590yys;
import X.C20868316ec;
import X.C20870716f0;
import X.C20871616f9;
import X.C20875916fq;
import X.C20878316gE;
import X.C20878416gF;
import X.C20878916gK;
import X.C20880916ge;
import X.C20882116gq;
import X.C20884216hB;
import X.C20896316j8;
import X.C20900016jj;
import X.C20909616lH;
import X.C20910916lU;
import X.C20911216lX;
import X.C20912516lk;
import X.C20912616ll;
import X.C20915316mC;
import X.C20918416mh;
import X.C20918616mj;
import X.C20930716og;
import X.C20936016pX;
import X.C20950916rw;
import X.C20959416tJ;
import X.C20974916vo;
import X.C21000716zy;
import X.C21198317qk;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.C268150AWc;
import X.C319590CXy;
import X.C658270Pl8;
import X.C784530UjI;
import X.InterfaceC1162204Zt;
import X.InterfaceC1487320ohL;
import X.InterfaceC1616790s4A;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC1702406ep;
import X.InterfaceC20867216eR;
import X.InterfaceC20888916hw;
import X.InterfaceC20893416if;
import X.InterfaceC20896516jA;
import X.InterfaceC20897816jN;
import X.InterfaceC20898516jU;
import X.InterfaceC20899116ja;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20908616l7;
import X.InterfaceC20910516lQ;
import X.InterfaceC20916816mR;
import X.InterfaceC304850BqS;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PKBizType;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IAudioPunishInfo;
import com.bytedance.android.livesdk.link.model.IBattleDataScore;
import com.bytedance.android.livesdk.link.model.IBattleFinishResponse;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessage;
import com.bytedance.android.livesdk.link.model.IBattleToastMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleEndPunishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessage;
import com.bytedance.android.livesdk.link.model.ILinkStatsMeta;
import com.bytedance.android.livesdk.link.model.ILinkerEnterContent;
import com.bytedance.android.livesdk.link.model.IMultiTeamInfo;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.ITeamTask;
import com.bytedance.android.livesdk.link.model.ITeamTaskConfig;
import com.bytedance.android.livesdk.link.model.bridge.IBattlePowerContainerBridget;
import com.bytedance.android.livesdk.link.model.bridge.IBattleToastMessageBridget;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class PkMultiDataContext extends C1627510sLS implements InterfaceC20916816mR, InterfaceC20898516jU, InterfaceC304850BqS, InterfaceC20908616l7 {
    public static final /* synthetic */ int C = 0;
    public final C20882116gq A;
    public Map<String, Long> B;
    public final C17G4 b;
    public final C20871616f9 c;
    public final InterfaceC20896516jA d;
    public final InterfaceC20901816k1 e;
    public final InterfaceC1641590siA f;
    public final Function0<Unit> g;
    public final CompositeDisposable h;
    public final PkBaseDataContext i;
    public final AnchorLinkUserCenterV2 j;
    public final MediatorLiveData k;
    public final MutableLiveData<C319590CXy> l;

    /* renamed from: m, reason: collision with root package name */
    public C20870716f0 f6085m;
    public final HashMap<String, Integer> n;
    public boolean o;
    public final MutableLiveData<Boolean> p;
    public final C20909616lH q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6086t;
    public boolean u;
    public final MutableLiveData<Boolean> v;
    public C20911216lX w;
    public final C20878316gE x;
    public final C20974916vo y;
    public final MutableLiveData<String> z;

    @Override // X.InterfaceC20916816mR
    public final void HN(PkBaseStateMachine.Source stateSource, IBattleFinishResponse iBattleFinishResponse, Throwable th) {
        Intrinsics.checkNotNullParameter(stateSource, "stateSource");
    }

    @Override // X.InterfaceC20908616l7
    public final void LLJJIJI() {
        this.u = true;
    }

    @Override // X.InterfaceC20908616l7
    public final void aV0(IAudioPunishInfo audioPunishInfo) {
        Intrinsics.checkNotNullParameter(audioPunishInfo, "audioPunishInfo");
    }

    @Override // X.InterfaceC20916816mR
    public final void gS(ILinkMicBattleMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC20916816mR
    public final void mp0(ILinkMicBattleEndPunishMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC20908616l7
    public final HashMap<String, Integer> D51() {
        return this.n;
    }

    @Override // X.InterfaceC20908616l7
    public final C20870716f0 EE() {
        return this.f6085m;
    }

    @Override // X.InterfaceC20908616l7
    public final boolean PE() {
        return this.f6086t;
    }

    @Override // X.InterfaceC20908616l7
    public final String aS0() {
        return this.r;
    }

    @Override // X.InterfaceC20908616l7
    public final C20911216lX cR0() {
        return this.w;
    }

    @Override // X.InterfaceC20908616l7
    public final LiveData<List<InterfaceC20899116ja>> ei() {
        return this.k;
    }

    @Override // X.InterfaceC20908616l7
    public final String getInviteModeStatus() {
        return this.s;
    }

    @Override // X.InterfaceC20908616l7
    public final Map<String, Long> j0() {
        return this.B;
    }

    @Override // X.InterfaceC20908616l7
    public final C20974916vo ll0() {
        return this.y;
    }

    @Override // X.InterfaceC20908616l7
    public final boolean qd() {
        return this.o;
    }

    @Override // X.InterfaceC20908616l7
    public final C20909616lH t90() {
        return this.q;
    }

    @Override // X.InterfaceC20908616l7
    public final boolean ye0() {
        return this.u;
    }

    @Override // X.InterfaceC20898516jU, X.InterfaceC304850BqS
    public final boolean E4() {
        return this.i.Gh0();
    }

    @Override // X.InterfaceC304850BqS
    public final boolean Rd0() {
        return this.i.f6074Y instanceof C20915316mC;
    }

    @Override // X.InterfaceC304850BqS
    public final boolean po0() {
        return this.i.f6074Y instanceof C20918416mh;
    }

    @Override // X.InterfaceC20898516jU
    public final boolean xi() {
        return this.i.f6074Y instanceof C20918616mj;
    }

    public final InterfaceC20893416if Zk1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLLLLZZ();
        }
        return null;
    }

    public final C20910916lU al1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.t2();
        }
        return null;
    }

    public final boolean isAnchor() {
        C17G4 c17g4 = this.b;
        if (c17g4 == null || !c17g4.Qv()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC304850BqS
    public final int VK() {
        PlayMode value = this.i.w.getValue();
        if (value != null) {
            return value.toJsbPkMode();
        }
        return 0;
    }

    @Override // X.InterfaceC20908616l7
    public final Pair<List<String>, List<String>> nN() {
        C20880916ge c20880916geLLLLZLL;
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        String strLIZJ = null;
        if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null) {
            strLIZJ = c20880916geLLLLZLL.LIZJ();
        }
        Map<String, Long> mapEmptyMap = this.B;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        return C01VQ.LIZ(strLIZJ, mapEmptyMap);
    }

    @Override // X.InterfaceC20908616l7
    public final Pair<List<String>, List<String>> II() {
        C20880916ge c20880916geLLLLZLL;
        if (this.i.w.getValue() == PlayMode.TEAM_PK) {
            InterfaceC20901816k1 interfaceC20901816k1 = this.e;
            String strLIZJ = null;
            if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null) {
                strLIZJ = c20880916geLLLLZLL.LIZJ();
            }
            Map<String, Long> mapEmptyMap = this.B;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            return C01VQ.LIZ(strLIZJ, mapEmptyMap);
        }
        return TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // X.InterfaceC20908616l7
    public final Map<String, String> Mb0() {
        C20878416gF c20878416gFE01;
        C20910916lU c20910916lUAl1 = al1();
        if (c20910916lUAl1 != null) {
            return c20910916lUAl1.b.LIZ();
        }
        InterfaceC20893416if interfaceC20893416ifZk1 = Zk1();
        if (interfaceC20893416ifZk1 != null && (c20878416gFE01 = interfaceC20893416ifZk1.E01()) != null) {
            return c20878416gFE01.LIZ();
        }
        return new LinkedHashMap();
    }

    public final void dl1() {
        NextLiveData<C17C9> nextLiveDataSQ;
        if (isAnchor()) {
            Function0<Unit> function0 = this.g;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        InterfaceC20896516jA interfaceC20896516jA = this.d;
        if (interfaceC20896516jA == null || (nextLiveDataSQ = interfaceC20896516jA.sQ()) == null) {
            return;
        }
        C21000716zy c21000716zy = C21000716zy.LIZ;
        nextLiveDataSQ.setValue(new C17C9(c21000716zy.LJIIIZ(), c21000716zy.LJIIIIZZ(), false));
    }

    @Override // X.InterfaceC20908616l7
    public final int gS0() {
        int iIntValue;
        int i = 0;
        for (String str : this.n.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            Integer num = this.n.get(str);
            if (num == null || ((iIntValue = num.intValue()) != 3 && iIntValue != 4)) {
                i++;
            }
        }
        return i;
    }

    public final void LIZIZ() {
        C20950916rw c20950916rwC;
        InterfaceC1616790s4A<ISwitchSceneData> interfaceC1616790s4AAl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        ILinkerEnterContent iLinkerEnterContent;
        InterfaceC1641590siA interfaceC1641590siA = this.f;
        if (interfaceC1641590siA != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            DisposableKt.bind(interfaceC1641590siA.i91(C2482809hP.LIZLLL(c2482709hO), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkMultiDataContext$attach$1$1(this), 759)), this.h);
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIILL.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkMultiDataContext$attach$1$2(this), 760)), this.h);
            DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIILJJIL.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkMultiDataContext$attach$1$3(this), 761)), this.h);
        }
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2 = this.j;
        if (anchorLinkUserCenterV2 != null) {
            anchorLinkUserCenterV2.LJIJ(this.A);
        }
        C20974916vo c20974916vo = this.y;
        PkBaseDataContext pkBaseService = this.i;
        c20974916vo.getClass();
        Intrinsics.checkNotNullParameter(pkBaseService, "pkBaseService");
        c20974916vo.LJI = pkBaseService;
        C20878316gE c20878316gE = this.x;
        c20878316gE.getClass();
        c20878316gE.LIZJ = true;
        C20871616f9 c20871616f9 = this.c;
        if (c20871616f9 != null && (iLinkerEnterContent = c20871616f9.LIZLLL) != null && iLinkerEnterContent.getBattleDisplayEntrance()) {
            C21000716zy c21000716zy = C21000716zy.LIZ;
            c21000716zy.getClass();
            if (((Boolean) C21000716zy.LJJLIIJ.getValue(c21000716zy, C21000716zy.LIZIZ[65])).booleanValue()) {
                this.v.setValue(Boolean.TRUE);
            }
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.e;
        if (interfaceC20901816k1 != null && (c20950916rwC = interfaceC20901816k1.c()) != null && (interfaceC1616790s4AAl1 = c20950916rwC.al1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AAl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 417), 750))) != null) {
            DisposableKt.bind(disposableSubscribe, this.h);
        }
    }

    @Override // X.InterfaceC20908616l7
    public final void OF(boolean z) {
        this.f6086t = z;
    }

    @Override // X.InterfaceC20908616l7
    public final void F6(C20911216lX params) {
        NextLiveData<C17C9> nextLiveDataSQ;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(params, "params");
        if (isAnchor()) {
            this.w = params;
            Function0<Unit> function0 = this.g;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        InterfaceC20896516jA interfaceC20896516jA = this.d;
        if (interfaceC20896516jA == null || (nextLiveDataSQ = interfaceC20896516jA.sQ()) == null) {
            return;
        }
        String strLJIIIZ = params.LIZ;
        if (strLJIIIZ == null) {
            strLJIIIZ = C21000716zy.LIZ.LJIIIZ();
        }
        String strLJIIIIZZ = params.LIZIZ;
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = C21000716zy.LIZ.LJIIIIZZ();
        }
        Boolean bool = params.LIZJ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        nextLiveDataSQ.setValue(new C17C9(strLJIIIZ, strLJIIIIZZ, zBooleanValue));
    }

    @Override // X.InterfaceC20916816mR
    public final void Mk0(ILinkMicBattleFinishMessage message) {
        String strLJIILIIL;
        Object objCreateFailure;
        C20900016jj c20900016jjS0;
        Intrinsics.checkNotNullParameter(message, "message");
        C20910916lU c20910916lUAl1 = al1();
        if (c20910916lUAl1 != null) {
            c20910916lUAl1.g = Integer.valueOf(message.getEndReason());
            c20910916lUAl1.f = Integer.valueOf(message.getKillFinishType());
            IBattleMessageSetting battleSetting = message.getBattleSetting();
            String initiatorId = null;
            if (battleSetting != null) {
                initiatorId = battleSetting.getInitiatorId();
            }
            c20910916lUAl1.i = initiatorId;
            InterfaceC20901816k1 interfaceC20901816k1 = this.e;
            if (interfaceC20901816k1 != null && (c20900016jjS0 = interfaceC20901816k1.s0()) != null) {
                strLJIILIIL = c20900016jjS0.LJIILIIL();
            } else {
                strLJIILIIL = "";
            }
            Intrinsics.checkNotNullParameter(strLJIILIIL, "<set-?>");
            c20910916lUAl1.j = strLJIILIIL;
            try {
                c20910916lUAl1.k = MapsKt__MapsKt.toMutableMap(C784530UjI.LIZ(new JSONObject(message.getEventTrackingInfo())));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mer.pkm.pkm1", "obizrec1bat1fin1ms", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public final void bl1(IBaseUser leaveUser) {
        Intrinsics.checkNotNullParameter(leaveUser, "leaveUser");
        C20974916vo c20974916vo = this.y;
        c20974916vo.getClass();
        PkMultiSurvivalBattleContext pkMultiSurvivalBattleContext = c20974916vo.LJFF;
        if (pkMultiSurvivalBattleContext != null) {
            if (pkMultiSurvivalBattleContext.LIZ(leaveUser.getIdString())) {
                C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f118f09, leaveUser.getNickName()), 0);
                return;
            } else {
                C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f118ed8, leaveUser.getNickName()), 0);
                return;
            }
        }
        if (c20974916vo.LJII) {
            c20974916vo.LJII = false;
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f118ed8, leaveUser.getNickName()), 0);
            return;
        }
        AbstractC20930516oe abstractC20930516oeOv0 = this.i.Ov0();
        abstractC20930516oeOv0.getClass();
        if (!(abstractC20930516oeOv0 instanceof C20930716og)) {
            AbstractC20930516oe abstractC20930516oeOv02 = this.i.Ov0();
            abstractC20930516oeOv02.getClass();
            if (!(abstractC20930516oeOv02 instanceof C20959416tJ)) {
                String nickName = leaveUser.getNickName();
                Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
                C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f118f0a, C08HG.LIZ(nickName, 4), this.i.i80()), 0);
                return;
            }
        }
        C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f118f09, leaveUser.getNickName()), 0);
    }

    public final void cl1(InterfaceC1638720sdX interfaceC1638720sdX) {
        IBattlePowerContainerMessage iBattlePowerContainerMessage;
        String battlePowerContainerInfo;
        IBattleToastMessage.IUIConfig.IText text;
        String content;
        String content2;
        C17G4 roomContext;
        IBattleToastMessage.IUIConfig.IText text2;
        ITeamTaskConfig teamTaskConfig;
        C20912616ll c20912616llD;
        String battleId;
        IBaseUseHonor userHonor;
        if (interfaceC1638720sdX == null) {
            return;
        }
        IRoomBase iRoomBaseSF0 = null;
        if (interfaceC1638720sdX instanceof ILinkMicBattleTeamTaskMessageBridge) {
            ILinkMicBattleTeamTaskMessage iLinkMicBattleTeamTaskMessage = (ILinkMicBattleTeamTaskMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleTeamTaskMessage.class);
            ITeamTask teamTask = iLinkMicBattleTeamTaskMessage.getTeamTask();
            if (teamTask != null && (teamTaskConfig = teamTask.getTeamTaskConfig()) != null && teamTaskConfig.getTaskType() == ITeamTask.Type.TypeSummitInstantKill.ordinal()) {
                InterfaceC20901816k1 interfaceC20901816k1 = this.e;
                if (interfaceC20901816k1 != null && (c20912616llD = interfaceC20901816k1.D()) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("msg_id", String.valueOf(C1638940sdt.LIZ(iLinkMicBattleTeamTaskMessage)));
                    ITeamTask teamTask2 = iLinkMicBattleTeamTaskMessage.getTeamTask();
                    if (teamTask2 != null) {
                        battleId = teamTask2.getBattleId();
                    } else {
                        battleId = null;
                    }
                    linkedHashMap.put("msg_battle_id", String.valueOf(battleId));
                    c20912616llD.LJII(linkedHashMap);
                    IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
                    if (currentUser != null) {
                        userHonor = currentUser.getUserHonor();
                    } else {
                        userHonor = null;
                    }
                    if (c20912616llD.LJIIJ() || (userHonor != null && userHonor.getLevel() > 20)) {
                        C20912616ll.LJJI(c20912616llD, "receive_trigger_instant_kill_msg", linkedHashMap, null, 12);
                    } else {
                        c20912616llD.LIZLLL(linkedHashMap);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("receive_trigger_instant_kill_msg params=");
                        sb.append(linkedHashMap);
                        C20878916gK.LJ("ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb));
                    }
                }
                C20910916lU c20910916lUAl1 = al1();
                if (c20910916lUAl1 != null) {
                    c20910916lUAl1.h = true;
                    return;
                }
                return;
            }
            return;
        }
        if (interfaceC1638720sdX instanceof IBattleToastMessageBridget) {
            IBattleToastMessage iBattleToastMessage = (IBattleToastMessage) ((FlexModel) interfaceC1638720sdX).castTo(IBattleToastMessage.class);
            IBattleToastMessage.IUIConfig uiConfig = iBattleToastMessage.getUiConfig();
            if (uiConfig == null || (text = uiConfig.getText()) == null || (content = text.getContent()) == null || content.length() <= 0 || iBattleToastMessage.getBattleId() != this.i.Zk1()) {
                return;
            }
            C20878316gE c20878316gE = this.x;
            IBattleToastMessage.IUIConfig uiConfig2 = iBattleToastMessage.getUiConfig();
            if (uiConfig2 != null && (text2 = uiConfig2.getText()) != null) {
                content2 = text2.getContent();
            } else {
                content2 = null;
            }
            Intrinsics.checkNotNull(content2);
            int duration = (int) iBattleToastMessage.getDuration();
            int notifyType = iBattleToastMessage.getNotifyType();
            c20878316gE.getClass();
            Intrinsics.checkNotNullParameter(content2, "content");
            C21198317qk.LIZIZ(content2, duration);
            if (notifyType != IBattleToastMessage.NotifyType.TypeProp.ordinal()) {
                return;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            InterfaceC1487320ohL interfaceC1487320ohL = c20878316gE.LIZ;
            if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
                iRoomBaseSF0 = roomContext.sF0();
            }
            c20878316gE.LIZ(linkedHashMap2);
            String strRelease = "";
            for (MatchResult matchResultMatchEntire = new Regex("\\d").matchEntire(content2); matchResultMatchEntire != null; matchResultMatchEntire = matchResultMatchEntire.next()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(matchResultMatchEntire.getValue());
                strRelease = StringBuilderCache.release(sb2);
            }
            strRelease.toString();
            linkedHashMap2.put("buffer_card_num", strRelease);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap2);
            C20936016pX c20936016pX = new C20936016pX();
            if (iRoomBaseSF0 != null) {
                c20936016pX.LIZLLL(iRoomBaseSF0);
            }
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_buffer_card_overtime_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        if (!(interfaceC1638720sdX instanceof IBattlePowerContainerBridget) || (iBattlePowerContainerMessage = (IBattlePowerContainerMessage) ((FlexModel) interfaceC1638720sdX).castTo(IBattlePowerContainerMessage.class)) == null || (battlePowerContainerInfo = iBattlePowerContainerMessage.getBattlePowerContainerInfo()) == null) {
            return;
        }
        this.z.setValue(battlePowerContainerInfo);
    }

    @Override // X.InterfaceC20908616l7
    public final void dS(IAnchorLinkUserList iAnchorLinkUserList, boolean z) {
        boolean z2;
        ILinkStatsMeta linkStatsMeta;
        ILinkStatsMeta linkStatsMeta2;
        this.i.dS(iAnchorLinkUserList, z);
        MutableLiveData<Boolean> mutableLiveData = this.v;
        boolean z3 = true;
        if (iAnchorLinkUserList != null && (linkStatsMeta2 = iAnchorLinkUserList.getLinkStatsMeta()) != null && linkStatsMeta2.getBattleDisplayEntrance()) {
            z2 = true;
        } else {
            z2 = false;
        }
        mutableLiveData.setValue(Boolean.valueOf(z2));
        MutableLiveData<Boolean> mutableLiveData2 = this.p;
        if (iAnchorLinkUserList == null || (linkStatsMeta = iAnchorLinkUserList.getLinkStatsMeta()) == null || !linkStatsMeta.getBattleDisplayEntrance()) {
            z3 = false;
        }
        mutableLiveData2.setValue(Boolean.valueOf(z3));
    }

    @Override // X.InterfaceC20916816mR
    public final void Sj1(AbstractC20930516oe abstractC20930516oe, AbstractC20930516oe abstractC20930516oe2, boolean z) {
        C20912516lk c20912516lk;
        final InterfaceC20910516lQ interfaceC20910516lQ;
        InterfaceC20910516lQ interfaceC20910516lQ2;
        if (abstractC20930516oe != null) {
            c20912516lk = abstractC20930516oe.LIZ;
        } else {
            c20912516lk = null;
            abstractC20930516oe = C20930716og.LIZLLL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetBattle, currentPkState=");
        sb.append(this.i.Ov0().LIZJ);
        C21223317um.LIZJ(4, "ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb), null);
        this.n.clear();
        this.z.setValue("");
        if (z) {
            LiveData liveData = this.l;
            if (c20912516lk != null) {
                interfaceC20910516lQ = c20912516lk.LIZ;
            } else {
                interfaceC20910516lQ = null;
            }
            liveData.setValue(new Object(interfaceC20910516lQ) { // from class: X.0CXy
                public final InterfaceC20910516lQ LIZ;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C319590CXy) && Intrinsics.areEqual(this.LIZ, ((C319590CXy) obj).LIZ);
                }

                public final int hashCode() {
                    InterfaceC20910516lQ interfaceC20910516lQ3 = this.LIZ;
                    if (interfaceC20910516lQ3 == null) {
                        return 0;
                    }
                    return interfaceC20910516lQ3.hashCode();
                }

                public final String toString() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MultiPkFinishEvent(battleSetting=");
                    sb2.append(this.LIZ);
                    sb2.append(')');
                    return StringBuilderCache.release(sb2);
                }

                {
                    this.LIZ = interfaceC20910516lQ;
                }
            });
            if (c20912516lk != null) {
                interfaceC20910516lQ2 = c20912516lk.LIZ;
            } else {
                interfaceC20910516lQ2 = null;
            }
            this.f6085m = new C20870716f0(abstractC20930516oe, interfaceC20910516lQ2);
        }
        this.s = "connection";
        this.o = false;
        this.y.LIZ(abstractC20930516oe2, false);
        this.w = null;
        dl1();
    }

    @Override // X.InterfaceC20916816mR
    public final void j21(C20912516lk pkInfo, PkBaseStateMachine.Source source, AbstractC20930516oe toState) {
        List<IBattleDataScore> list;
        Object next;
        String strLJ;
        C20880916ge c20880916geLLLLZLL;
        Map<Long, IMultiTeamInfo> map;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtAl0;
        Intrinsics.checkNotNullParameter(pkInfo, "pkInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(toState, "toState");
        PkBaseStateMachine.Source source2 = PkBaseStateMachine.Source.MetaUpdate;
        if (source == source2) {
            PkBaseDataContext pkBaseDataContext = this.i;
            InterfaceC20893416if interfaceC20893416ifZk1 = Zk1();
            if (interfaceC20893416ifZk1 == null || (interfaceC1162204ZtAl0 = interfaceC20893416ifZk1.Al0()) == null || (value = interfaceC1162204ZtAl0.getValue()) == null) {
                value = "";
            }
            pkBaseDataContext.getClass();
            pkBaseDataContext.u1 = value;
        }
        if (source == source2 && (map = pkInfo.LIZLLL) != null) {
            Map<String, Long> mapLIZIZ = C268150AWc.LIZIZ(map);
            this.B = mapLIZIZ;
            this.i.M = mapLIZIZ;
        }
        if (isAnchor() && (list = pkInfo.LIZJ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String strLIZ = C20884216hB.LIZ((InterfaceC20899116ja) next);
                    InterfaceC20901816k1 interfaceC20901816k1 = this.e;
                    if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null) {
                        strLJ = c20880916geLLLLZLL.LJ();
                    } else {
                        strLJ = null;
                    }
                    if (Intrinsics.areEqual(strLIZ, strLJ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IBattleDataScore iBattleDataScore = (IBattleDataScore) next;
            if (iBattleDataScore != null && iBattleDataScore.getScore() > 300) {
                AnonymousClass1768.LJJIZ.setValue(null, AnonymousClass1768.LIZ[38], Boolean.TRUE);
            }
        }
        this.q.LJJI = pkInfo.LJIIL;
        this.y.LIZ(toState, this.o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x048f  */
    @Override // X.InterfaceC20916816mR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Su0(X.C20912516lk r24, X.AbstractC20930516oe r25, X.AbstractC20930516oe r26, com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine.Source r27, boolean r28, com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r29) {
        /*
            Method dump skipped, instructions count: 1193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiDataContext.Su0(X.16lk, X.16oe, X.16oe, com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine$Source, boolean, com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode):void");
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.16gq] */
    public PkMultiDataContext(C17G4 c17g4, C20871616f9 c20871616f9, InterfaceC20896516jA interfaceC20896516jA, InterfaceC20888916hw interfaceC20888916hw, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA, InterfaceC20897816jN interfaceC20897816jN, InterfaceC20901616jz context, PkBaseDataContext pkBaseDataContext, AObjectS521S0100000_43 aObjectS521S0100000_43) {
        C20875916fq c20875916fqJ2;
        InterfaceC1702406ep<AnchorLinkUserCenterV2> interfaceC1702406epAl1;
        boolean zQv;
        PkBaseDataContext pkBaseDataContext2 = pkBaseDataContext;
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = c17g4;
        this.c = c20871616f9;
        this.d = interfaceC20896516jA;
        this.e = interfaceC20901816k1;
        this.f = interfaceC1641590siA;
        this.g = aObjectS521S0100000_43;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.h = compositeDisposable;
        if (pkBaseDataContext2 == null) {
            AObjectS46S0000000_43 aObjectS46S0000000_43 = new AObjectS46S0000000_43(343);
            if (c17g4 != null) {
                zQv = c17g4.Qv();
            } else {
                zQv = false;
            }
            pkBaseDataContext2 = new PkBaseDataContext(aObjectS46S0000000_43, zQv, interfaceC20896516jA, interfaceC20888916hw, interfaceC1487320ohL, interfaceC20901816k1, interfaceC1641590siA, interfaceC20897816jN, context);
            DisposableKt.bind((Disposable) C183P.LIZ(new AObjectS521S0100000_43(pkBaseDataContext2, 192)).getSecond(), compositeDisposable);
        }
        DisposableKt.bind(pkBaseDataContext2.il1(this, PKBizType.ClassicMulti), compositeDisposable);
        this.i = pkBaseDataContext2;
        AnchorLinkUserCenterV2 value = null;
        if (interfaceC20901816k1 != null && (c20875916fqJ2 = interfaceC20901816k1.j2()) != null && (interfaceC1702406epAl1 = c20875916fqJ2.al1()) != null) {
            value = interfaceC1702406epAl1.getValue();
        }
        this.j = value;
        MutableLiveData<List<C20896316j8>> mutableLiveData = pkBaseDataContext2.s;
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(mutableLiveData, new C1882590yys(new AObjectS332S0100000_43(mediatorLiveData, 362)));
        this.k = mediatorLiveData;
        this.l = new MutableLiveData<>();
        this.n = new HashMap<>();
        new ArrayList();
        this.p = pkBaseDataContext2.v;
        new NextLiveData();
        this.q = new C20909616lH(interfaceC20901816k1);
        this.r = "";
        this.s = "connection";
        this.v = pkBaseDataContext2.P;
        this.x = new C20878316gE(interfaceC20901816k1, interfaceC1487320ohL);
        this.y = new C20974916vo(interfaceC20901816k1, pkBaseDataContext2.c, interfaceC1641590siA, pkBaseDataContext2.N, pkBaseDataContext2.f6072O);
        this.z = new MutableLiveData<>();
        this.A = new C20868316ec() { // from class: X.16gq
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZJ(int i, List<? extends IAnchorLinkUser> list) {
                String idString;
                Intrinsics.checkNotNullParameter(list, "list");
                PkMultiDataContext pkMultiDataContext = this.a;
                pkMultiDataContext.n.clear();
                Iterator it = ((CopyOnWriteArrayList) list).iterator();
                while (it.hasNext()) {
                    IAnchorLinkUser iAnchorLinkUser = (IAnchorLinkUser) it.next();
                    IBaseUser user = iAnchorLinkUser.getUser();
                    if (user != null && (idString = user.getIdString()) != null) {
                        pkMultiDataContext.n.put(idString, Integer.valueOf(C267190ASk.LIZLLL(iAnchorLinkUser)));
                    }
                }
            }
        };
    }
}
