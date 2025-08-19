package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm;

import X.AbstractC1443570nYm;
import X.AbstractC19783912Ly;
import X.AbstractC2397361ImJ;
import X.AbstractC2398031InO;
import X.AbstractC651430Pa6;
import X.C0C07;
import X.C0C5F;
import X.C0C62;
import X.C0CCE;
import X.C0CIP;
import X.C0PRG;
import X.C0PSC;
import X.C0PSE;
import X.C0PVZ;
import X.C0PWP;
import X.C12M5;
import X.C1637570sbg;
import X.C2398051InQ;
import X.C268680AYd;
import X.C268710AYg;
import X.C269730Aau;
import X.C269780Aaz;
import X.C270760AcZ;
import X.C274780Aj3;
import X.C308540BwP;
import X.C309490Bxw;
import X.C310440BzT;
import X.C311420C2n;
import X.C312290C5w;
import X.C313670CBe;
import X.C648770PQa;
import X.C649690PTo;
import X.C650330PWa;
import X.C651390Pa2;
import X.C651400Pa3;
import X.C651420Pa5;
import X.C656340Pi1;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import X.InterfaceC649360PSh;
import X.InterfaceC651410Pa4;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.os.Bundle;
import android.util.LongSparseArray;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.karaokestation.model.KtvCommonModel;
import com.bytedance.android.live.ktv.common.model.api.KtvChallengeStatusResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSingingChallengeOptionParamsResponse;
import com.bytedance.android.live.ktv.common.model.bean.ChallengeChangeType;
import com.bytedance.android.live.ktv.common.model.bean.SwitchStatus;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.CloseChallengeType;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.KtvChallengeStatusMachine;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvChallengeType;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.model.KtvChallengeProperty;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS119S0101000_15;
import kotlin.jvm.internal.ALambdaS13S0000100_5;
import kotlin.jvm.internal.ALambdaS1S1110100_5;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class KtvSingChallengeViewModel extends ViewModel implements OnMessageListener, C0PSC, Observer<KVData> {
    public final DataCenter a;
    public final CompositeDisposable b;
    public Disposable c;
    public Disposable d;
    public Disposable e;
    public final C651420Pa5 f;
    public boolean g;
    public long h;
    public Long i;
    public boolean j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final LongSparseArray<Long> f6729m;
    public boolean n;
    public long o;
    public long p;
    public final HashMap<String, String> q;
    public final ArrayList<InterfaceC651410Pa4> r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public String f6730t;
    public int u;
    public final StateMachine<AbstractC2397361ImJ, AbstractC2398031InO, AbstractC651430Pa6> v;
    public final C651390Pa2 w;

    @Override // X.C0PSC
    public final void VN0() {
        Yk1();
    }

    @Override // X.C0PSC
    public final C651420Pa5 Yc0() {
        return this.f;
    }

    @Override // X.C0PSC
    public final void ZY() {
        al1();
    }

    @Override // X.C0PSC
    public final boolean ZV0() {
        return hl1();
    }

    @Override // X.C0PSC
    public final int wN0() {
        return (int) this.f.LIZJ;
    }

    public static KtvChallengeProperty ll1() {
        return C0C07.LJLIIIL.LIZ();
    }

    public final boolean hl1() {
        if (this.f.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean il1() {
        KtvContext.L1.getClass();
        return C0PWP.LJI().Fl1();
    }

    public final boolean isAnchor() {
        return Intrinsics.areEqual(C313670CBe.LJ().isAnchor(), Boolean.TRUE);
    }

    public final boolean kl1() {
        C0PVZ c0pvzFl1 = fl1();
        if (c0pvzFl1 != null && c0pvzFl1.LIZIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0PSC
    public final int on() {
        Long l = this.i;
        if (l != null) {
            return (int) l.longValue();
        }
        return 0;
    }

    public static C0PVZ fl1() {
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC649360PSh value;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI == null || (interfaceC1162704ZyOl1 = ktvContextLJI.ol1()) == null || (value = interfaceC1162704ZyOl1.getValue()) == null) {
            return null;
        }
        return value.getCurState();
    }

    public final boolean dl1() {
        if (!hl1()) {
            this.v.transition(C2398051InQ.LIZIZ, null);
            return true;
        }
        return false;
    }

    public static boolean gl1() {
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        C0C62 c0c62LIZJ = C313670CBe.LIZJ();
        if (c0c62LIZJ != null && (interfaceC1702406epLJJ = c0c62LIZJ.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null && c312290C5wLJJIII.LIZ == 9) {
            return true;
        }
        return false;
    }

    public static boolean jl1() {
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyDl1 = c650330PWaLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && value.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C0PSC
    public final boolean Di0() {
        if (hl1()) {
            if (this.f.LJFF == KtvChallengeType.KTV_CHALLENGE_TYPE_GIFT.getValue() || this.f.LJFF == KtvChallengeType.KTV_CHALLENGE_TYPE_LIKE.getValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Yk1() {
        HashMap<String, String> map;
        ALogger.i("KtvSingChallengeViewModel", "challengeClose");
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.d;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.e;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.g = false;
        this.f6729m.clear();
        this.j = false;
        this.q.put("is_sing_challenge", "0");
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (map = ktvContextLJI.e) != null) {
            map.putAll(this.q);
        }
        this.l = false;
    }

    public final void Zk1() {
        if (ll1().getChallengeStatus()) {
            KtvChallengeProperty ktvChallengePropertyLl1 = ll1();
            long challengeDuration = ktvChallengePropertyLl1.getChallengeDuration();
            long challengeTarget = ktvChallengePropertyLl1.getChallengeTarget();
            if (challengeTarget > 0 && challengeDuration > 0) {
                ALogger.i("KtvSingChallengeViewModel", "checkAndStartKtvChallengeBySwitchScene, auto openChallenge");
                vl1(new C651400Pa3(challengeTarget, challengeDuration, ChallengeChangeType.AUTO_TURN_ON, SwitchStatus.OPEN.getValue(), "sing_challenge_setting_panel", "auto", ktvChallengePropertyLl1.getChallengeType(), 384), null);
            }
        }
    }

    public final void bl1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCountdown:");
        sb.append(this.k);
        ALogger.i("KtvSingChallengeViewModel", StringBuilderCache.release(sb));
        if (this.k != 0) {
            Disposable disposable = this.c;
            if (disposable != null) {
                disposable.dispose();
            }
            this.k = 0L;
            long j = this.f.LIZLLL;
            Iterator<InterfaceC651410Pa4> it = this.r.iterator();
            while (it.hasNext()) {
                it.next().LJIIIIZZ(j);
            }
        }
    }

    public final void ml1() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (!isAnchor() && this.p != 0) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - this.p) / 1000;
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null && (value = room.getValue()) != null) {
                String playMode = KtvLoggerHelper.LJJLIIJ(6);
                String ownerUserIdString = value.getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                long id = value.getId();
                String functionType = C270760AcZ.LIZJ();
                Intrinsics.checkNotNullParameter(playMode, "playMode");
                Intrinsics.checkNotNullParameter(functionType, "functionType");
                HashMap map = new HashMap();
                ownerUserIdString.toString();
                map.put("anchor_id", ownerUserIdString);
                map.put("room_id", String.valueOf(id));
                map.put("function_type", KtvLoggerHelper.LJJIJIIJI(functionType));
                map.put("live_type", KtvLoggerHelper.LJJIIZI());
                map.put("play_mode", playMode);
                map.put("duration", String.valueOf(jCurrentTimeMillis));
                KtvLoggerHelper.LJJLIIIJLLLLLLLZ(map);
                KtvLoggerHelper.LJJLIIIJJI(map);
                C308540BwP.LIZIZ(map, false);
                MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch_duration", map, C274780Aj3.class);
            }
            this.p = 0L;
        }
    }

    public final void nl1() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (!isAnchor() && this.p == 0) {
            this.p = System.currentTimeMillis();
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null && (value = room.getValue()) != null) {
                String playMode = KtvLoggerHelper.LJJLIIJ(6);
                String ownerUserIdString = value.getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                long id = value.getId();
                String functionType = C270760AcZ.LIZJ();
                Intrinsics.checkNotNullParameter(playMode, "playMode");
                Intrinsics.checkNotNullParameter(functionType, "functionType");
                HashMap map = new HashMap();
                ownerUserIdString.toString();
                map.put("anchor_id", ownerUserIdString);
                map.put("room_id", String.valueOf(id));
                KtvLoggerHelper.LJJII(map);
                map.put("live_type", KtvLoggerHelper.LJJIIZI());
                map.put("play_mode", playMode);
                KtvLoggerHelper.LJJLIIIJLLLLLLLZ(map);
                KtvLoggerHelper.LJJLIIIJJI(map);
                TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                TalkRoomLogUtils.LLIFFJFJJ(map);
                C308540BwP.LIZIZ(map, false);
                MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch", map, C274780Aj3.class);
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        IRoom iRoomLIZJ;
        HashMap<String, String> map;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value;
        super.onCleared();
        ALogger.i("KtvSingChallengeViewModel", "onCleared");
        IMessageManager iMessageManager = (IMessageManager) this.a.get("data_message_manager", (String) null);
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.d;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.e;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.b.dispose();
        C651420Pa5 c651420Pa5 = this.f;
        int i = c651420Pa5.LIZIZ;
        c651420Pa5.LIZIZ = 2;
        if (gl1()) {
            ql1(this.f.LJFF);
        }
        C0C62 c0c62LIZJ = C313670CBe.LIZJ();
        if (c0c62LIZJ != null && (interfaceC1702406epLJIJ = c0c62LIZJ.LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null) {
            value.cl1(6);
        }
        ml1();
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (map = ktvContextLJI.e) != null) {
            map.clear();
        }
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.a.removeObserver(this);
        this.r.clear();
        this.s = -1;
        ml1();
        if (isAnchor() && C0PWP.LJIIIZ() && i == 1 && (iRoomLIZJ = C309490Bxw.LIZJ()) != null) {
            int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
            Integer numLJJI = KtvLoggerHelper.LJJI();
            String strLJJLIIJ = KtvLoggerHelper.LJJLIIJ(6);
            String ownerUserIdString = iRoomLIZJ.getOwnerUserIdString();
            ownerUserIdString.toString();
            KtvLoggerHelper.LJJIZ(Long.valueOf((long) ((System.currentTimeMillis() - this.o) / 1000.0f)), strLJJLIIJ, ownerUserIdString, String.valueOf(iRoomLIZJ.getRoomId()), KtvLoggerHelper.LJJIIJZLJL(Integer.valueOf(currentScene), numLJJI), KtvLoggerHelper.LJJLIIIJILLIZJL(numLJJI), null);
        }
    }

    public final void wl1() {
        MusicPanel musicPanelLIZIZ;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        ALogger.i("KtvSingChallengeViewModel", "skipCurrentSong");
        C0PVZ c0pvzFl1 = fl1();
        if (c0pvzFl1 != null && (musicPanelLIZIZ = c0pvzFl1.LIZIZ()) != null) {
            C0PRG.LJJIJIIJI(musicPanelLIZIZ.getMusic().LJIILIIL(), "start_cut");
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null && (value = room.getValue()) != null) {
                KtvCommonModel ktvCommonModel = C268710AYg.LIZ;
                long id = value.getId();
                long id2 = value.getId();
                long jLJIILIIL = musicPanelLIZIZ.getMusic().LJIILIIL();
                OrderInfo orderInfoLJJ = musicPanelLIZIZ.getMusic().LJJ();
                if (orderInfoLJJ == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
                    idString = "";
                }
                Disposable disposableLJIIIZ = ktvCommonModel.LJIIIZ(jCurrentTimeMillis, id, id2, jLJIILIIL, idString, true, musicPanelLIZIZ.getMusic().LJJIIJZLJL(), KtvUtilsKt.LJIIIIZZ(musicPanelLIZIZ), new ALambdaS488S0200000_15(this, musicPanelLIZIZ, 106), new ALambdaS889S0100000_5(musicPanelLIZIZ, 187));
                if (disposableLJIIIZ != null) {
                    RxUtilKt.LIZIZ(disposableLJIIIZ, this.b);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void al1() {
        ArrayList<Integer> value;
        C269730Aau c269730Aau;
        C0C62 c0c62LIZJ;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII;
        InterfaceC1702406ep<C0C5F> interfaceC1702406epEb;
        C0C5F value3;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ2;
        if (!hl1() && !this.l && C0PSE.LIZJ()) {
            C311420C2n.c.getClass();
            if (!C648770PQa.LJI()) {
                if (isAnchor()) {
                    this.l = true;
                    C0CIP c0cipLIZ = C313670CBe.LIZ();
                    if (c0cipLIZ != null && (interfaceC1162704ZyLIZIZ2 = c0cipLIZ.LIZIZ()) != null) {
                        value = interfaceC1162704ZyLIZIZ2.getValue();
                    } else {
                        value = null;
                    }
                    if (LinkMicPlayMode.haveKtvChallengePlayMode(value)) {
                        C0CIP c0cipLIZ2 = C313670CBe.LIZ();
                        if (c0cipLIZ2 != null && (interfaceC1162704ZyLIZIZ = c0cipLIZ2.LIZIZ()) != null) {
                            interfaceC1162704ZyLIZIZ.setValue(null);
                        }
                        this.n = true;
                        VD0(null, "convenient_page");
                        return;
                    }
                    if (this.n) {
                        return;
                    }
                    InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
                    if (((interfaceC1591810rPsLJ == null || (interfaceC1702406epEb = interfaceC1591810rPsLJ.eb()) == null || (value3 = interfaceC1702406epEb.getValue()) == null || value3.LIZJ != 9) && !gl1()) || ((c0c62LIZJ = C313670CBe.LIZJ()) != null && (interfaceC1702406epLJJ = c0c62LIZJ.LJJ()) != null && (value2 = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value2.LJJIII()) != null && c312290C5wLJJIII.LIZ == 5)) {
                        C650330PWa.n.getClass();
                        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
                        if (mutableLiveDataLIZIZ == null || (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) == null || !c269730Aau.LIZJ) {
                            return;
                        }
                    } else if (!ll1().getChallengeStatus()) {
                        return;
                    }
                    KtvChallengeProperty ktvChallengePropertyLl1 = ll1();
                    long challengeDuration = ktvChallengePropertyLl1.getChallengeDuration();
                    long challengeTarget = ktvChallengePropertyLl1.getChallengeTarget();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkAutoOpen, auto openChallenge, score: ");
                    sb.append(challengeTarget);
                    sb.append(", duration: ");
                    sb.append(challengeDuration);
                    ALogger.i("KtvSingChallengeViewModel", StringBuilderCache.release(sb));
                    if (challengeTarget > 0 && challengeDuration > 0) {
                        vl1(new C651400Pa3(challengeTarget, challengeDuration, ChallengeChangeType.AUTO_TURN_ON, SwitchStatus.OPEN.getValue(), "sing_challenge_setting_panel", "auto", ktvChallengePropertyLl1.getChallengeType(), 384), null);
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("auto openChallenge fail ,score:");
                    sb2.append(challengeTarget);
                    sb2.append(",duration:");
                    sb2.append(challengeDuration);
                    ALogger.e("KtvSingChallengeViewModel", StringBuilderCache.release(sb2));
                    return;
                }
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkAutoOpen:false,hasCheckAutoOpen：");
        sb3.append(this.l);
        sb3.append(", isChallengeOpen:");
        sb3.append(hl1());
        sb3.append(", isMultiLinkScene: ");
        sb3.append(C0PSE.LIZJ());
        ALogger.w("KtvSingChallengeViewModel", StringBuilderCache.release(sb3));
    }

    @Override // X.C0PSC
    public final void bY0() {
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        OrderInfo orderInfoLJJ;
        String strLIZJ;
        String idString;
        long jLongValue;
        OrderInfo orderInfoLJJ2;
        InteractiveSongUserInfo interactiveSongUserInfo;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (this.f.LJFF != KtvChallengeType.KTV_CHALLENGE_TYPE_GIFT.getValue()) {
            return;
        }
        C0PVZ c0pvzFl1 = fl1();
        MusicPanel musicPanelLIZIZ2 = null;
        if (c0pvzFl1 != null && (musicPanelLIZIZ = c0pvzFl1.LIZIZ()) != null && (music = musicPanelLIZIZ.getMusic()) != null && (orderInfoLJJ = music.LJJ()) != null && orderInfoLJJ.topUser != null) {
            Bundle bundle = new Bundle();
            bundle.putString("gift_show_from", "sing_challenge_bar");
            KtvContext.L1.getClass();
            if (C0PWP.LJIIJ()) {
                strLIZJ = "radio";
            } else {
                strLIZJ = C270760AcZ.LIZJ();
            }
            bundle.putString("function_type", strLIZJ);
            bundle.putInt("is_sing_challenge", hl1() ? 1 : 0);
            bundle.putLong("challenge_id", this.f.LIZ);
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null && (value = room.getValue()) != null) {
                ((IMiddlewareGiftCoreService) ServiceManager.LJIIJ(IMiddlewareGiftCoreService.class)).openGiftDialog(value.getOwner(), bundle);
            }
            C0PVZ c0pvzFl12 = fl1();
            if (c0pvzFl12 != null) {
                musicPanelLIZIZ2 = c0pvzFl12.LIZIZ();
            }
            IRoom iRoomLIZJ = C309490Bxw.LIZJ();
            if (iRoomLIZJ != null && musicPanelLIZIZ2 != null) {
                String user_type = KtvLoggerHelper.LJJIJIIJIL();
                KtvMusic music2 = musicPanelLIZIZ2.getMusic();
                String str = "";
                if (music2 == null || (orderInfoLJJ2 = music2.LJJ()) == null || (interactiveSongUserInfo = orderInfoLJJ2.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
                    idString = "";
                }
                String to_user_type = el1(idString);
                String ownerUserIdString = iRoomLIZJ.getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                long id = iRoomLIZJ.getId();
                String functionType = C270760AcZ.LIZJ();
                long jLJIILIIL = musicPanelLIZIZ2.getMusic().LJIILIIL();
                String strLJIJJ = musicPanelLIZIZ2.getMusic().LJIJJ();
                if (strLJIJJ != null) {
                    str = strLJIJJ;
                }
                long j = this.f.LIZJ;
                Long l = this.i;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                long j2 = this.f.LIZ;
                Intrinsics.checkNotNullParameter(functionType, "functionType");
                Intrinsics.checkNotNullParameter(user_type, "user_type");
                Intrinsics.checkNotNullParameter(to_user_type, "to_user_type");
                HashMap map = new HashMap();
                ownerUserIdString.toString();
                map.put("anchor_id", ownerUserIdString);
                map.put("room_id", String.valueOf(id));
                KtvLoggerHelper.LJJII(map);
                map.put("live_type", KtvLoggerHelper.LJJIIZI());
                map.put("user_type", user_type);
                map.put("to_user_id", idString);
                map.put("to_user_type", to_user_type);
                map.put("song_id", String.valueOf(jLJIILIIL));
                map.put("song_name", str);
                map.put("goal", String.valueOf(j));
                map.put("current_score", String.valueOf(jLongValue));
                map.put("challenge_id", String.valueOf(j2));
                MiddlewareLiveLogger.inst().sendLog("livesdk_ktv_sing_challenge_bar_click", map, new Object[0]);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    @Override // X.C0PSC
    public final void Wp(InterfaceC651410Pa4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.r.remove(listener);
    }

    @Override // X.C0PSC
    public final void ZM0(InterfaceC651410Pa4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.r.add(listener);
    }

    public static String el1(String str) {
        String ownerUserIdString;
        IRoom iRoomLIZJ = C309490Bxw.LIZJ();
        if (iRoomLIZJ != null) {
            ownerUserIdString = iRoomLIZJ.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (Intrinsics.areEqual(ownerUserIdString, str)) {
            return "anchor";
        }
        return "guest";
    }

    public final void pl1(int i) {
        Iterator<InterfaceC651410Pa4> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ(i, on());
        }
        this.u = i;
    }

    public final void ql1(int i) {
        Iterator<InterfaceC651410Pa4> it = this.r.iterator();
        while (it.hasNext()) {
            InterfaceC651410Pa4 next = it.next();
            boolean z = true;
            if (this.f.LIZIZ != 1) {
                z = false;
            }
            next.LJI(i, z);
        }
    }

    public final void rl1(int i) {
        pl1(i);
        if (i != 5) {
            Disposable disposable = this.d;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposableSubscribe = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS119S0101000_15(this, i, 11), 253));
            this.d = disposableSubscribe;
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.b);
            }
        }
    }

    public final void sl1(boolean z) {
        String str;
        HashMap<String, String> map;
        HashMap<String, String> map2 = this.q;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("is_sing_challenge", str);
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (map = ktvContextLJI.e) != null) {
            map.putAll(this.q);
        }
    }

    public final void tl1(int i) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene: ");
        sb.append(i);
        sb.append(", isMultiLinkMic: ");
        if (i != 5 && i != 8 && i != 12 && i != 16) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append("， isKtvComponentOpened: ");
        sb.append(jl1());
        ALogger.i("KtvSingChallengeViewModel", StringBuilderCache.release(sb));
        if (i == 9) {
            if (!hl1() && isAnchor()) {
                Zk1();
                return;
            }
            return;
        }
        if ((i != 5 && i != 8 && i != 12 && i != 16) || !jl1() || hl1() || !isAnchor()) {
            return;
        }
        Zk1();
    }

    public final void ul1(InterfaceC649360PSh interfaceC649360PSh) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerKtvCoreListener, model: ");
        sb.append(interfaceC649360PSh);
        ALogger.i("KtvSingChallengeViewModel", StringBuilderCache.release(sb));
        interfaceC649360PSh.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state", "sing_progress"), this.w, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        CompositeDisposable compositeDisposable = this.b;
        Observable<C12M5<KtvChallengeStatusResponse>> singingChallengeStatus = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getSingingChallengeStatus(C309490Bxw.LIZJ().getId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = singingChallengeStatus.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(jCurrentTimeMillis, this, 18), 253), new AConsumerS102S0100000_15((Function1) new ALambdaS13S0000100_5(jCurrentTimeMillis, 15), 253));
        RxUtilKt.LIZIZ(disposableSubscribe, this.b);
        compositeDisposable.add(disposableSubscribe);
    }

    @Override // X.C0PSC
    public final void N00(C656340Pi1 scoreInfo) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        if (hl1() && this.f.LJFF == KtvChallengeType.KTV_CHALLENGE_TYPE_MIDI.getValue()) {
            int i = this.s;
            int i2 = scoreInfo.LJ;
            if (i != i2) {
                float f = scoreInfo.LIZLLL;
                if (f > 0.0f && i2 >= 0) {
                    Long l = this.i;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (f > jLongValue) {
                        if (gl1()) {
                            this.i = Long.valueOf((long) scoreInfo.LIZLLL);
                        }
                        if (isAnchor()) {
                            Observable<AbstractC19783912Ly> observableReportChallengeMidiResult = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).reportChallengeMidiResult(C309490Bxw.LIZJ().getRoomId(), (long) scoreInfo.LIZLLL);
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            Disposable disposableSubscribe = observableReportChallengeMidiResult.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(214), 253), new AConsumerS102S0100000_15((Function1) AFLambdaS357S0000000_5.get$arr$(106), 253));
                            if (disposableSubscribe != null) {
                                RxUtilKt.LIZIZ(disposableSubscribe, this.b);
                            }
                        }
                    }
                    if (!gl1()) {
                        this.i = Long.valueOf((long) scoreInfo.LIZLLL);
                        int i3 = (int) scoreInfo.LIZLLL;
                        Iterator<InterfaceC651410Pa4> it = this.r.iterator();
                        while (it.hasNext()) {
                            it.next().LJFF(i3);
                        }
                    }
                    this.s = scoreInfo.LJ;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0Pa2] */
    public KtvSingChallengeViewModel(DataCenter dataCenter) {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value3;
        BehaviorSubject behaviorSubjectLJJIIJ2;
        Disposable disposableSubscribe2;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value4;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe3;
        ArrayList<Integer> value5;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ2;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value6;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        Observable<AbstractC1443570nYm<InterfaceC649360PSh>> observableOnValueChanged;
        Disposable disposableSubscribe4;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl12;
        InterfaceC649360PSh value7;
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        C651420Pa5 c651420Pa5 = new C651420Pa5();
        KtvChallengeProperty ktvChallengePropertyLl1 = ll1();
        c651420Pa5.LIZLLL = ktvChallengePropertyLl1.getChallengeDuration();
        c651420Pa5.LIZJ = ktvChallengePropertyLl1.getChallengeTarget();
        c651420Pa5.LJFF = ktvChallengePropertyLl1.getChallengeType();
        this.f = c651420Pa5;
        this.i = 0L;
        this.f6729m = new LongSparseArray<>();
        HashMap<String, String> map2 = new HashMap<>();
        this.q = map2;
        this.r = new ArrayList<>();
        this.s = -1;
        this.u = 5;
        this.v = KtvChallengeStatusMachine.LIZ(new ALambdaS899S0100000_15(this, 577));
        this.w = new C649690PTo() { // from class: X.0Pa2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00fe  */
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C909610ZfY<? extends X.C0PVZ, ? extends X.AbstractC650090PVc, ? extends X.AbstractC650250PVs> r13) {
                /*
                    Method dump skipped, instructions count: 592
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C651390Pa2.LIZ(X.0ZfY):void");
            }
        };
        map2.put("is_sing_challenge", "0");
        C0PWP c0pwp = KtvContext.L1;
        c0pwp.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (map = ktvContextLJI.e) != null) {
            map.putAll(map2);
        }
        c0pwp.getClass();
        KtvContext ktvContextLJI2 = C0PWP.LJI();
        if (ktvContextLJI2 != null && (interfaceC1162704ZyOl12 = ktvContextLJI2.ol1()) != null && (value7 = interfaceC1162704ZyOl12.getValue()) != null) {
            ul1(value7);
        }
        KtvContext ktvContextLJI3 = C0PWP.LJI();
        if (ktvContextLJI3 != null && (interfaceC1162704ZyOl1 = ktvContextLJI3.ol1()) != null && (observableOnValueChanged = interfaceC1162704ZyOl1.onValueChanged()) != null && (disposableSubscribe4 = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 571), 253))) != null) {
            compositeDisposable.add(disposableSubscribe4);
        }
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.KTV_CHALLENGE_CONFIG_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.KTV_CHALLENGE_STATUS_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.KTV_CHALLENGE_RANK_MESSAGE.getIntType(), this);
        }
        dataCenter.observe("cmd_anchor_broadcast_end", this);
        compositeDisposable.add(C0PWP.LJI().Bl1().onEvent().subscribe(new AConsumerS102S0100000_15((Function1) new KtvSingChallengeViewModel$initData$1(this), 253)));
        if (isAnchor()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (room2 = interfaceC1591810rPsLJ.getRoom()) != null && (value6 = room2.getValue()) != null) {
                Observable<C12M5<KtvSingingChallengeOptionParamsResponse>> singingChallengeOptionParams = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getSingingChallengeOptionParams(value6.getRoomId());
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                RxUtilKt.LIZIZ(singingChallengeOptionParams.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS1S1110100_5(jCurrentTimeMillis, false, this, (String) null, 1), 253), new AConsumerS102S0100000_15((Function1) new ALambdaS13S0000100_5(jCurrentTimeMillis, 12), 253)), compositeDisposable);
            }
            C0CIP c0cipLIZ = C313670CBe.LIZ();
            if (c0cipLIZ != null && (interfaceC1162704ZyLIZIZ2 = c0cipLIZ.LIZIZ()) != null) {
                value5 = interfaceC1162704ZyLIZIZ2.getValue();
            } else {
                value5 = null;
            }
            if (LinkMicPlayMode.haveKtvChallengePlayMode(value5)) {
                C0CIP c0cipLIZ2 = C313670CBe.LIZ();
                if (c0cipLIZ2 != null && (interfaceC1162704ZyLIZIZ = c0cipLIZ2.LIZIZ()) != null) {
                    interfaceC1162704ZyLIZIZ.setValue(null);
                }
                this.n = true;
                VD0(null, "convenient_page");
            }
        }
        C0C62 c0c62LIZJ = C313670CBe.LIZJ();
        if (c0c62LIZJ != null && (interfaceC1702406epLJIJ = c0c62LIZJ.LJIJ()) != null && (value4 = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) value4.c.LIZ(value4, C310440BzT.e[1])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe3 = publishSubjectOnEvent.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 573), 253))) != null) {
            compositeDisposable.add(disposableSubscribe3);
        }
        if (isAnchor()) {
            InterfaceC1591810rPs interfaceC1591810rPsLJ2 = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ2 != null && (room = interfaceC1591810rPsLJ2.getRoom()) != null && (value2 = room.getValue()) != null && value2.isLiveTypeAudio()) {
                C0C62 c0c62LIZJ2 = C313670CBe.LIZJ();
                if (c0c62LIZJ2 != null && (interfaceC1702406epLJJ = c0c62LIZJ2.LJJ()) != null && (value3 = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ2 = value3.LJJIIJ()) != null && (disposableSubscribe2 = behaviorSubjectLJJIIJ2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 574), 253))) != null) {
                    compositeDisposable.add(disposableSubscribe2);
                    return;
                }
                return;
            }
            C0C62 c0c62LIZJ3 = C313670CBe.LIZJ();
            if (c0c62LIZJ3 == null || (interfaceC1702406epLLIIZ = c0c62LIZJ3.LLIIZ()) == null || (value = interfaceC1702406epLLIIZ.getValue()) == null || (behaviorSubjectLJJIIJ = value.LJJIIJ()) == null || (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 575), 253))) == null) {
                return;
            }
            compositeDisposable.add(disposableSubscribe);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x048a A[PHI: r17
      0x048a: PHI (r17v1 long) = (r17v0 long), (r17v3 long), (r17v3 long) binds: [B:183:0x050f, B:173:0x0482, B:175:0x0488] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0493  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r22) {
        /*
            Method dump skipped, instructions count: 1319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvSingChallengeViewModel.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    public final void cl1(long j, long j2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update config, target：");
        sb.append(j);
        sb.append(", duration:");
        sb.append(j2);
        ALogger.i("KtvSingChallengeViewModel", StringBuilderCache.release(sb));
        C651420Pa5 c651420Pa5 = this.f;
        c651420Pa5.LIZJ = j;
        c651420Pa5.LIZLLL = j2;
    }

    @Override // X.C0PSC
    public final void VD0(Context context, String str) {
        InterfaceC1162704Zy<C269780Aaz> interfaceC1162704ZyCl1;
        C0C62 c0c62LIZJ;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC1702406ep<C0C5F> interfaceC1702406epEb;
        C0C5F value2;
        String str2 = str;
        KtvChallengeProperty ktvChallengePropertyLl1 = ll1();
        long challengeDuration = ktvChallengePropertyLl1.getChallengeDuration();
        long challengeTarget = ktvChallengePropertyLl1.getChallengeTarget();
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        boolean z = false;
        if (((interfaceC1591810rPsLJ != null && (interfaceC1702406epEb = interfaceC1591810rPsLJ.eb()) != null && (value2 = interfaceC1702406epEb.getValue()) != null && value2.LIZJ == 9) || gl1()) && ((c0c62LIZJ = C313670CBe.LIZJ()) == null || (interfaceC1702406epLJJ = c0c62LIZJ.LJJ()) == null || (value = interfaceC1702406epLJJ.getValue()) == null || (c312290C5wLJJIII = value.LJJIII()) == null || c312290C5wLJJIII.LIZ != 5)) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auto openChallenge, score: ");
        sb.append(challengeTarget);
        sb.append(", duration: ");
        sb.append(challengeDuration);
        sb.append(", source: ");
        sb.append(str2);
        ALogger.i("KtvSingChallengeViewModel", StringBuilderCache.release(sb));
        if (challengeTarget > 0 && challengeDuration > 0) {
            if (z) {
                vl1(new C651400Pa3(challengeTarget, challengeDuration, ChallengeChangeType.AUTO_TURN_ON, SwitchStatus.OPEN.getValue(), null, str2, ktvChallengePropertyLl1.getChallengeType(), 384), null);
                return;
            } else {
                vl1(new C651400Pa3(challengeTarget, challengeDuration, ChallengeChangeType.AUTO_TURN_ON, SwitchStatus.OPEN.getValue(), null, str2, ktvChallengePropertyLl1.getChallengeType(), 384), AFLambdaS301S0000000_5.get$arr$(1153));
                return;
            }
        }
        if (context == null) {
            return;
        }
        if (str2 == null) {
            str2 = "convenient_page";
        }
        C0PSE.LJ(context, str2);
        if (z) {
            return;
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ == null || (interfaceC1162704ZyCl1 = c650330PWaLIZ.cl1()) == null) {
            return;
        }
        interfaceC1162704ZyCl1.setValue(new C269780Aaz(1, Boolean.TRUE, "interaction_button", null, Boolean.FALSE, "interact", null, null, CameraPositionSearchWaitTime.DEFAULT));
    }

    public final void ol1(int i, MusicPanel musicPanel) {
        MusicPanel musicPanelLIZIZ;
        String idString;
        long jLongValue;
        long jLongValue2;
        OrderInfo orderInfoLJJ;
        InteractiveSongUserInfo interactiveSongUserInfo;
        C0PVZ c0pvzFl1 = fl1();
        if (c0pvzFl1 == null || (musicPanelLIZIZ = c0pvzFl1.LIZIZ()) == null) {
            musicPanelLIZIZ = musicPanel;
        }
        IRoom iRoomLIZJ = C309490Bxw.LIZJ();
        if (iRoomLIZJ != null && musicPanelLIZIZ != null) {
            KtvMusic music = musicPanelLIZIZ.getMusic();
            String str = "";
            if (music == null || (orderInfoLJJ = music.LJJ()) == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
                idString = "";
            }
            String to_user_type = el1(idString);
            String ownerUserIdString = iRoomLIZJ.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            long roomId = iRoomLIZJ.getRoomId();
            String functionType = C270760AcZ.LIZJ();
            String user_type = KtvLoggerHelper.LJJIJIIJIL();
            Long l = this.i;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            long jLJIILIIL = musicPanelLIZIZ.getMusic().LJIILIIL();
            String strLJIJJ = musicPanelLIZIZ.getMusic().LJIJJ();
            if (strLJIJJ != null) {
                str = strLJIJJ;
            }
            long j = this.f.LIZJ;
            Long l2 = this.i;
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = 0;
            }
            long j2 = this.f.LIZ;
            Intrinsics.checkNotNullParameter(functionType, "functionType");
            Intrinsics.checkNotNullParameter(user_type, "user_type");
            Intrinsics.checkNotNullParameter(to_user_type, "to_user_type");
            HashMap map = new HashMap();
            ownerUserIdString.toString();
            map.put("anchor_id", ownerUserIdString);
            map.put("room_id", String.valueOf(roomId));
            KtvLoggerHelper.LJJII(map);
            map.put("live_type", KtvLoggerHelper.LJJIIZI());
            map.put("user_type", user_type);
            map.put("to_user_id", idString);
            map.put("to_user_type", to_user_type);
            map.put("song_id", String.valueOf(jLJIILIIL));
            map.put("if_success", String.valueOf(i));
            map.put("gift_num", String.valueOf(jLongValue));
            map.put("song_name", str);
            map.put("goal", String.valueOf(j));
            map.put("current_score", String.valueOf(jLongValue2));
            map.put("challenge_id", String.valueOf(j2));
            MiddlewareLiveLogger.inst().sendLog("livesdk_ktv_sing_challenge_result_show", map, new Object[0]);
        }
    }

    public final void vl1(C651400Pa3 c651400Pa3, final Function0<Unit> function0) {
        final ChallengeChangeType challengeChangeType = c651400Pa3.LIZJ;
        final long j = c651400Pa3.LIZ;
        final long j2 = c651400Pa3.LIZIZ;
        final long j3 = c651400Pa3.LIZLLL;
        final String str = c651400Pa3.LJ;
        final String str2 = c651400Pa3.LJFF;
        final int i = c651400Pa3.LJI;
        final boolean z = c651400Pa3.LJII;
        final CloseChallengeType closeChallengeType = c651400Pa3.LJIIIIZZ;
        ChallengeChangeType challengeChangeType2 = ChallengeChangeType.SWITCH_TURN_OFF;
        if (challengeChangeType != challengeChangeType2) {
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            Long lValueOf = Long.valueOf(j);
            C951570alE c951570alE = ktvContextLJI.Z;
            KProperty<?>[] kPropertyArr = KtvContext.P1;
            ((InterfaceC1162304Zu) c951570alE.LIZ(ktvContextLJI, kPropertyArr[38])).setValue(lValueOf);
            KtvContext ktvContextLJI2 = C0PWP.LJI();
            ((InterfaceC1162304Zu) ktvContextLJI2.H0.LIZ(ktvContextLJI2, kPropertyArr[39])).setValue(Long.valueOf(j2));
        }
        if ((j <= 0 || j2 <= 0) && challengeChangeType != challengeChangeType2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("singingChallengeConfigChanged param error , score : ");
            sb.append(j);
            sb.append(" , duration : ");
            sb.append(j2);
            sb.append(' ');
            ALogger.e("KtvSingChallengeViewModel", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("singingChallengeConfigChanged : duration == ");
        sb2.append(j2);
        sb2.append(", score == ");
        sb2.append(j);
        sb2.append(" , changeType: ");
        sb2.append(challengeChangeType.getValue());
        sb2.append(", challengeType: ");
        sb2.append(i);
        ALogger.i("KtvSingChallengeViewModel", StringBuilderCache.release(sb2));
        final IRoom iRoomLIZJ = C309490Bxw.LIZJ();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<AbstractC19783912Ly> observableSingingChallengeConfigChangedNotice = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).singingChallengeConfigChangedNotice(iRoomLIZJ.getRoomId(), challengeChangeType.getValue(), j3, j, j2, i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableSingingChallengeConfigChangedNotice.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<AbstractC19783912Ly, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvSingChallengeViewModel$singingChallengeConfigChanged$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x012e  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x013b  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x01a4  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x01c4  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x01ce  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0215  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x027e  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x02e3  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x02f0  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.AbstractC19783912Ly r39) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1129
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvSingChallengeViewModel$singingChallengeConfigChanged$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 253), new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(closeChallengeType, jCurrentTimeMillis, 19), 253)), this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void xl1(long r13, long r15) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvSingChallengeViewModel.xl1(long, long):void");
    }
}
