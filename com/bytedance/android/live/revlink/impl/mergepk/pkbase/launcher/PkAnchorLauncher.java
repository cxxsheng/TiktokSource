package com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher;

import X.AbstractC20915216mB;
import X.AbstractC20923016nR;
import X.AbstractC20929016oP;
import X.AbstractC20930516oe;
import X.AnonymousClass1744;
import X.C0AHR;
import X.C0PMN;
import X.C0Q6H;
import X.C1638940sdt;
import X.C1639270seQ;
import X.C1758210vkG;
import X.C20877616g7;
import X.C20880916ge;
import X.C20893516ig;
import X.C20899316jc;
import X.C20899416jd;
import X.C20900016jj;
import X.C20902216k5;
import X.C20903316kG;
import X.C20905416kb;
import X.C20910016lL;
import X.C20914216m1;
import X.C20915116mA;
import X.C20915316mC;
import X.C20915416mD;
import X.C20915516mE;
import X.C20915716mG;
import X.C20916116mK;
import X.C20916416mN;
import X.C20917516mY;
import X.C20918016md;
import X.C20918116me;
import X.C20918316mg;
import X.C20918416mh;
import X.C20918516mi;
import X.C20918616mj;
import X.C20921616nD;
import X.C20921716nE;
import X.C20922016nH;
import X.C20922116nI;
import X.C20922716nO;
import X.C20923616nX;
import X.C20926216nx;
import X.C20926516o0;
import X.C20926616o1;
import X.C20926716o2;
import X.C20926816o3;
import X.C20927016o5;
import X.C20927116o6;
import X.C20927216o7;
import X.C20927316o8;
import X.C20927716oC;
import X.C20928016oF;
import X.C20928316oI;
import X.C20928416oJ;
import X.C20928516oK;
import X.C20928616oL;
import X.C20928716oM;
import X.C20929116oQ;
import X.C20929216oR;
import X.C20930716og;
import X.C20936216pZ;
import X.C20955616sh;
import X.C20959416tJ;
import X.C20991216yR;
import X.C21000716zy;
import X.C21198317qk;
import X.C21223317um;
import X.C21248617yr;
import X.C2482709hO;
import X.C2482809hP;
import X.C319330CWy;
import X.C471390ITu;
import X.C671240QEl;
import X.InterfaceC1487320ohL;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC20862716di;
import X.InterfaceC20897816jN;
import X.InterfaceC20901816k1;
import X.InterfaceC20907116ks;
import X.InterfaceC20908616l7;
import X.InterfaceC20910516lQ;
import X.InterfaceC20912116lg;
import X.InterfaceC20914916m8;
import X.InterfaceC20920916n6;
import X.InterfaceC20928216oH;
import X.InterfaceC20928816oN;
import X.InterfaceC20929416oT;
import X.InterfaceC20938316pu;
import X.InterfaceC20941316qO;
import X.InterfaceC20981816wv;
import X.InterfaceC210262179t;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS0S0302100_43;
import Y.AObjectS0S0400100_43;
import Y.AObjectS0S1101100_43;
import Y.AObjectS0S1201100_43;
import Y.AObjectS0S1300200_43;
import Y.AObjectS0S1301300_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS1S0300100_43;
import Y.AObjectS1S0500100_43;
import Y.AObjectS2S0200100_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.jsbridge.base.BattleLaunchType;
import com.bytedance.android.live.revlink.impl.mergepk.params.LinkmicBizType;
import com.bytedance.android.live.revlink.impl.mergepk.params.ReplyType;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleRejectMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBizExtra;
import com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage;
import com.bytedance.android.livesdk.link.model.IOpenGameConfig;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleRejectMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizInviteMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizReplyMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class PkAnchorLauncher implements InterfaceC20920916n6 {
    public final Function0<Integer> LIZ;
    public final LiveData<AbstractC20930516oe> LIZIZ;
    public final InterfaceC20912116lg LIZJ;
    public final IRoom LIZLLL;
    public final InterfaceC1487320ohL LJ;
    public final InterfaceC20901816k1 LJFF;
    public final InterfaceC1641590siA LJI;
    public final InterfaceC20897816jN LJII;
    public boolean LJIIIIZZ;
    public final CompositeDisposable LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public Disposable LJIILIIL;
    public Disposable LJIILJJIL;
    public final MutableLiveData<AbstractC20929016oP> LJIILL;
    public final MutableLiveData LJIILLIIL;
    public final MutableLiveData<C20921716nE> LJIIZILJ;
    public final MutableLiveData LJIJ;
    public final MutableLiveData<C20921616nD> LJIJI;
    public final MutableLiveData LJIJJ;
    public final MutableLiveData<C20922016nH> LJIJJLI;
    public final MutableLiveData LJIL;
    public final MutableLiveData<C20922116nI> LJJ;
    public final MutableLiveData LJJI;
    public final MutableLiveData<C471390ITu> LJJIFFI;
    public final MutableLiveData LJJII;
    public final C20910016lL LJJIII;

    @Override // X.InterfaceC20920916n6
    public final MutableLiveData LIZ() {
        return this.LJIJ;
    }

    @Override // X.InterfaceC20920916n6
    public final MutableLiveData LIZIZ() {
        return this.LJJII;
    }

    @Override // X.InterfaceC20920916n6
    public final MutableLiveData LIZLLL() {
        return this.LJIL;
    }

    @Override // X.InterfaceC20920916n6
    public final MutableLiveData LJI() {
        return this.LJJI;
    }

    @Override // X.InterfaceC20920916n6
    public final MutableLiveData LJIIIIZZ() {
        return this.LJIJJ;
    }

    public final InterfaceC20938316pu LJIILL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLILIL();
        }
        return null;
    }

    public final C20927016o5 LJIILLIIL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.X();
        }
        return null;
    }

    public final InterfaceC20981816wv LJIIZILJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLZ();
        }
        return null;
    }

    public final C20926516o0 LJIJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.K2();
        }
        return null;
    }

    public final C20899316jc LJIJI() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.a0();
        }
        return null;
    }

    @Override // X.InterfaceC20920916n6
    public final void LJIIIZ() {
        this.LJIIZILJ.setValue(null);
        this.LJIJI.setValue(null);
        this.LJIJJLI.setValue(null);
        this.LJJ.setValue(null);
        this.LJJIFFI.setValue(null);
    }

    public final boolean LJIJJ() {
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20941316qO interfaceC20941316qOI0;
        List<IAnchorLinkUser> onlineUserList;
        if (this.LIZ.invoke().intValue() == 1 || (interfaceC20901816k1 = this.LJFF) == null || (interfaceC20941316qOI0 = interfaceC20901816k1.I0()) == null || (onlineUserList = interfaceC20941316qOI0.getOnlineUserList()) == null || onlineUserList.size() < 3) {
            return false;
        }
        return true;
    }

    public final void LJJ() {
        Disposable disposable = this.LJIILIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(5000, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.LJIILIIL = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 329), 621), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(158), 623));
    }

    public final void LJJI() {
        Disposable disposable = this.LJIILJJIL;
        if (disposable != null) {
            disposable.dispose();
        }
        C20936216pZ c20936216pZ = C20936216pZ.LIZ;
        c20936216pZ.getClass();
        long inviteTimer = ((InterfaceC210262179t) C20936216pZ.LJI.getValue(c20936216pZ, C20936216pZ.LIZIZ[4])).getInviteTimer() * 1000;
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(inviteTimer, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.LJIILJJIL = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 328), 616), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(157), 619));
    }

    public final void LJIIJJI() {
        InterfaceC1641590siA interfaceC1641590siA = this.LJI;
        if (interfaceC1641590siA != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIIIZ.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkAnchorLauncher$attach$1$1(this), 614)), this.LJIIIZ);
            DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIIJ.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkAnchorLauncher$attach$1$2(this), 615)), this.LJIIIZ);
            DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LJJIIJZLJL.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkAnchorLauncher$attach$1$3(this), 617)), this.LJIIIZ);
            DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LJJIIZ.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new PkAnchorLauncher$attach$1$4(this), 618)), this.LJIIIZ);
        }
    }

    public static C20899416jd LJIILJJIL(C20926716o2 c20926716o2) {
        int netFormat;
        String str = c20926716o2.LIZJ;
        PlayMode playMode = c20926716o2.LIZ.LIZJ;
        if (playMode != null) {
            netFormat = playMode.toNetFormat();
        } else {
            netFormat = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("duration=");
        sb.append(c20926716o2.LIZ.LIZ);
        return new C20899416jd(0, 0, 0, 0, null, 0, netFormat, str, null, StringBuilderCache.release(sb), null, 2879);
    }

    @Override // X.InterfaceC20920916n6
    public final void LIZJ(C20928616oL bizStartParams) {
        long channelId;
        Disposable disposableSubscribe;
        C20880916ge c20880916geLLLLZLL;
        Intrinsics.checkNotNullParameter(bizStartParams, "bizStartParams");
        if (this.LJIIJJI) {
            return;
        }
        this.LJIIJJI = true;
        InterfaceC20938316pu interfaceC20938316puLJIILL = LJIILL();
        long jLongValue = 0;
        if (interfaceC20938316puLJIILL != null) {
            channelId = interfaceC20938316puLJIILL.getChannelId();
        } else {
            channelId = 0;
        }
        int iOrdinal = bizStartParams.LIZ.LIZIZ.ordinal();
        String str = bizStartParams.LIZ.LIZJ;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
        Long lValueOf = null;
        if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null) {
            lValueOf = Long.valueOf(c20880916geLLLLZLL.LIZLLL());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20981816wv interfaceC20981816wvLJIIZILJ = LJIIZILJ();
        if (interfaceC20981816wvLJIIZILJ != null) {
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            }
            Observable observableLJIJJLI = interfaceC20981816wvLJIIZILJ.LJIJJLI(iOrdinal, jLongValue, channelId, str);
            if (observableLJIJJLI != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableLJIJJLI.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(this, bizStartParams, jCurrentTimeMillis, 13), 620), new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(this, bizStartParams, jCurrentTimeMillis, 12), 598))) != null) {
                        this.LJIIIZ.add(disposableSubscribe);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC20920916n6
    public final void LJFF(AbstractC20923016nR battleReplyParams) {
        long channelId;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(battleReplyParams, "battleReplyParams");
        int i = battleReplyParams.LIZ;
        String str = battleReplyParams.LIZIZ;
        int i2 = battleReplyParams.LIZJ;
        int i3 = battleReplyParams.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replyBattle ");
        sb.append(str);
        sb.append(" status=");
        sb.append(i);
        C21223317um.LIZLLL("ttlive_anchor_pk_launcher", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20981816wv interfaceC20981816wvLJIIZILJ = LJIIZILJ();
        if (interfaceC20981816wvLJIIZILJ != null) {
            InterfaceC20938316pu interfaceC20938316puLJIILL = LJIILL();
            if (interfaceC20938316puLJIILL != null) {
                channelId = interfaceC20938316puLJIILL.getChannelId();
            } else {
                channelId = 0;
            }
            Observable observableLJJIJL = interfaceC20981816wvLJIIZILJ.LJJIJL(str, i, channelId, this.LIZJ.LJJJJLL(), i2, i3, this.LIZ.invoke().intValue());
            if (observableLJJIJL != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableLJJIJL.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S1101100_43(this, str, i, jCurrentTimeMillis, 0), 601), new AConsumerS130S0100000_43((Object) new AObjectS0S1101100_43(this, str, i, jCurrentTimeMillis, 1), 603))) != null) {
                        this.LJIIIZ.add(disposableSubscribe);
                    }
                }
            }
        }
    }

    public final void LJIJJLI(InterfaceC1638720sdX interfaceC1638720sdX) {
        Map mapLJIJJLI;
        String str;
        String str2;
        String strLIZ;
        IOpenGameConfig openGameConfig;
        String gameAppId;
        C20955616sh c20955616shLLLII;
        String gameAppId2;
        String gameTitle;
        IOpenGameConfig openGameConfig2;
        IOpenGameConfig openGameConfig3;
        final String gameAppId3;
        String gameAppId4;
        IOpenGameConfig openGameConfig4;
        String gameTitle2;
        IOpenGameConfig openGameConfig5;
        IOpenGameConfig openGameConfig6;
        C20915516mE c20915516mEC1;
        AbstractC20929016oP abstractC20929016oP = null;
        if (interfaceC1638720sdX instanceof ILinkMicBattleInviteMessageBridge) {
            ILinkMicBattleInviteMessage message = (ILinkMicBattleInviteMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleInviteMessage.class);
            C20926516o0 c20926516o0LJIJ = LJIJ();
            if (c20926516o0LJIJ != null) {
                Intrinsics.checkNotNullParameter(message, "message");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("msg_id", String.valueOf(C1638940sdt.LIZ(message)));
                linkedHashMap.put("channel_id", Long.valueOf(message.getChannelId()));
                linkedHashMap.put("pk_id", Long.valueOf(message.getBattleId()));
                C20926516o0.LJIIIIZZ(c20926516o0LJIJ, "receive_battle_invite_msg", linkedHashMap);
            }
            InterfaceC20938316pu interfaceC20938316puLJIILL = LJIILL();
            if (interfaceC20938316puLJIILL != null && message.getChannelId() == interfaceC20938316puLJIILL.getChannelId()) {
                Disposable disposable = this.LJIILJJIL;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.LJIIIIZZ = false;
                MutableLiveData<AbstractC20929016oP> mutableLiveData = this.LJIILL;
                InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
                if (interfaceC20901816k1 != null && (c20915516mEC1 = interfaceC20901816k1.c1()) != null) {
                    final AbstractC20915216mB abstractC20915216mBLIZ = C20915516mE.LIZ(c20915516mEC1, message.getBattleConfigSetting(), message.getMultiPkMode(), this.LIZ.invoke().intValue());
                    abstractC20929016oP = new AbstractC20929016oP(abstractC20915216mBLIZ) { // from class: X.16oO
                        {
                            Intrinsics.checkNotNullParameter(abstractC20915216mBLIZ, "battlePlayMode");
                        }
                    };
                }
                mutableLiveData.setValue(abstractC20929016oP);
                this.LJIIZILJ.setValue(new C20921716nE(message));
                return;
            }
            return;
        }
        if (interfaceC1638720sdX instanceof ILinkMicBattleRejectMessageBridge) {
            ILinkMicBattleRejectMessage message2 = (ILinkMicBattleRejectMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleRejectMessage.class);
            C20926516o0 c20926516o0LJIJ2 = LJIJ();
            if (c20926516o0LJIJ2 != null) {
                Intrinsics.checkNotNullParameter(message2, "message");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("msg_id", String.valueOf(C1638940sdt.LIZ(message2)));
                linkedHashMap2.put("channel_id", Long.valueOf(message2.getChannelId()));
                linkedHashMap2.put("pk_id", Long.valueOf(message2.getBattleId()));
                C20926516o0.LJIIIIZZ(c20926516o0LJIJ2, "receive_battle_reject_msg", linkedHashMap2);
            }
            InterfaceC20938316pu interfaceC20938316puLJIILL2 = LJIILL();
            if (interfaceC20938316puLJIILL2 == null || message2.getChannelId() != interfaceC20938316puLJIILL2.getChannelId()) {
                return;
            }
            if (this.LIZ.invoke().intValue() == 1 && !(this.LJIILLIIL.getValue() instanceof C20929116oQ)) {
                return;
            }
            this.LJIIIIZZ = false;
            Disposable disposable2 = this.LJIILJJIL;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.LJIILL.setValue(C20929216oR.LIZ);
            this.LJIJI.setValue(new C20921616nD(message2));
            return;
        }
        String str3 = "";
        if (interfaceC1638720sdX instanceof ILinkMicBizInviteMessageBridge) {
            ILinkMicBizInviteMessage iLinkMicBizInviteMessage = (ILinkMicBizInviteMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBizInviteMessage.class);
            this.LJIJJLI.setValue(new C20922016nH(iLinkMicBizInviteMessage));
            this.LJIIIIZZ = false;
            MutableLiveData<AbstractC20929016oP> mutableLiveData2 = this.LJIILL;
            ILinkMicBizExtra linkMicBizExtra = iLinkMicBizInviteMessage.getLinkMicBizExtra();
            if (linkMicBizExtra == null || (openGameConfig6 = linkMicBizExtra.getOpenGameConfig()) == null || (gameAppId3 = openGameConfig6.getGameAppId()) == null) {
                gameAppId3 = "";
            }
            final AbstractC20915216mB abstractC20915216mB = new AbstractC20915216mB(gameAppId3) { // from class: X.16mq
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(PlayMode.PERSONAL_PK);
                    Intrinsics.checkNotNullParameter(gameAppId3, "gameAppId");
                }
            };
            mutableLiveData2.setValue(new AbstractC20929016oP(abstractC20915216mB) { // from class: X.16oO
                {
                    Intrinsics.checkNotNullParameter(abstractC20915216mB, "battlePlayMode");
                }
            });
            C20927016o5 c20927016o5LJIILLIIL = LJIILLIIL();
            if (c20927016o5LJIILLIIL == null) {
                return;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("msg_id", String.valueOf(C1638940sdt.LIZ(iLinkMicBizInviteMessage)));
            linkedHashMap3.put("invite_type", Integer.valueOf(iLinkMicBizInviteMessage.getInviteType()));
            ILinkMicBizExtra linkMicBizExtra2 = iLinkMicBizInviteMessage.getLinkMicBizExtra();
            if (linkMicBizExtra2 == null || (openGameConfig5 = linkMicBizExtra2.getOpenGameConfig()) == null || (gameAppId4 = openGameConfig5.getGameAppId()) == null) {
                gameAppId4 = "";
            }
            linkedHashMap3.put("game_app_id", gameAppId4);
            ILinkMicBizExtra linkMicBizExtra3 = iLinkMicBizInviteMessage.getLinkMicBizExtra();
            if (linkMicBizExtra3 != null && (openGameConfig4 = linkMicBizExtra3.getOpenGameConfig()) != null && (gameTitle2 = openGameConfig4.getGameTitle()) != null) {
                str3 = gameTitle2;
            }
            linkedHashMap3.put("game_title", str3);
            C20927016o5.LJ(c20927016o5LJIILLIIL, "receive_biz_invite_msg", linkedHashMap3);
            return;
        }
        if (!(interfaceC1638720sdX instanceof ILinkMicBizReplyMessageBridge)) {
            return;
        }
        ILinkMicBizReplyMessage message3 = (ILinkMicBizReplyMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBizReplyMessage.class);
        this.LJJ.setValue(new C20922116nI(message3));
        this.LJIILL.setValue(C20929216oR.LIZ);
        C20927016o5 c20927016o5LJIILLIIL2 = LJIILLIIL();
        if (c20927016o5LJIILLIIL2 != null) {
            Intrinsics.checkNotNullParameter(message3, "message");
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("msg_id", String.valueOf(C1638940sdt.LIZ(message3)));
            linkedHashMap4.put("invite_type", Integer.valueOf(message3.getInviteType()));
            linkedHashMap4.put("rep_code", String.valueOf(message3.getRepCode()));
            ILinkMicBizExtra linkMicBizExtra4 = message3.getLinkMicBizExtra();
            if (linkMicBizExtra4 == null || (openGameConfig3 = linkMicBizExtra4.getOpenGameConfig()) == null || (gameAppId2 = openGameConfig3.getGameAppId()) == null) {
                gameAppId2 = "";
            }
            linkedHashMap4.put("game_app_id", gameAppId2);
            ILinkMicBizExtra linkMicBizExtra5 = message3.getLinkMicBizExtra();
            if (linkMicBizExtra5 == null || (openGameConfig2 = linkMicBizExtra5.getOpenGameConfig()) == null || (gameTitle = openGameConfig2.getGameTitle()) == null) {
                gameTitle = "";
            }
            linkedHashMap4.put("game_title", gameTitle);
            C20927016o5.LJ(c20927016o5LJIILLIIL2, "receive_biz_reply_msg", linkedHashMap4);
        }
        if (C21000716zy.LIZ.LIZLLL()) {
            mapLJIJJLI = this.LJJIII.LJIJJLI(7, null, 0L, 0L, null);
            if (mapLJIJJLI != null) {
                Integer repCode = message3.getRepCode();
                int iOrdinal = ReplyType.Accept.ordinal();
                if (repCode != null && repCode.intValue() == iOrdinal) {
                    str = "accept";
                } else {
                    str = "reject";
                }
                mapLJIJJLI.put("result", str);
                if (message3.getInviteType() == ILinkMicBizInviteMessage.BizInviteType.BizInviteReStart.ordinal()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                mapLJIJJLI.put("is_oncemore", str2);
                InterfaceC20901816k1 interfaceC20901816k12 = this.LJFF;
                if (interfaceC20901816k12 == null || (c20955616shLLLII = interfaceC20901816k12.LLLII()) == null) {
                    strLIZ = "";
                } else {
                    strLIZ = c20955616shLLLII.LIZ();
                }
                mapLJIJJLI.put("source", strLIZ);
                ILinkMicBizExtra linkMicBizExtra6 = message3.getLinkMicBizExtra();
                if (linkMicBizExtra6 != null && (openGameConfig = linkMicBizExtra6.getOpenGameConfig()) != null && (gameAppId = openGameConfig.getGameAppId()) != null) {
                    str3 = gameAppId;
                }
                mapLJIJJLI.put("open_game_app_id", str3);
            }
        } else {
            mapLJIJJLI = null;
        }
        LJIL(null, "livesdk_connection_invite_result", mapLJIJJLI);
    }

    @Override // X.InterfaceC20920916n6
    public final void LJIIJ(C20928316oI bizEndParams, InterfaceC20928216oH interfaceC20928216oH) {
        long channelId;
        Disposable disposableSubscribe;
        C20880916ge c20880916geLLLLZLL;
        Intrinsics.checkNotNullParameter(bizEndParams, "bizEndParams");
        if (this.LJIIL) {
            return;
        }
        this.LJIIL = true;
        InterfaceC20938316pu interfaceC20938316puLJIILL = LJIILL();
        long jLongValue = 0;
        if (interfaceC20938316puLJIILL != null) {
            channelId = interfaceC20938316puLJIILL.getChannelId();
        } else {
            channelId = 0;
        }
        int iOrdinal = bizEndParams.LIZ.LIZIZ.ordinal();
        String str = bizEndParams.LIZ.LIZJ;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
        Long lValueOf = null;
        if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null) {
            lValueOf = Long.valueOf(c20880916geLLLLZLL.LIZLLL());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20981816wv interfaceC20981816wvLJIIZILJ = LJIIZILJ();
        if (interfaceC20981816wvLJIIZILJ != null) {
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            }
            Observable observableLJI = interfaceC20981816wvLJIIZILJ.LJI(iOrdinal, jLongValue, channelId, str);
            if (observableLJI != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableLJI.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS1S0300100_43(jCurrentTimeMillis, this, bizEndParams, interfaceC20928216oH, 1), 611), new AConsumerS130S0100000_43((Object) new AObjectS1S0300100_43(jCurrentTimeMillis, this, bizEndParams, interfaceC20928216oH, 2), 613))) != null) {
                        this.LJIIIZ.add(disposableSubscribe);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIFFI(long j, IVoteSetting voteSetting) {
        C20926816o3 c20926816o3F1;
        InterfaceC20941316qO interfaceC20941316qOI0;
        List<IAnchorLinkUser> onlineUserList;
        String strLIZ;
        IVoteSetting voteData;
        InterfaceC20907116ks interfaceC20907116ksQ0;
        C20905416kb c20905416kbH;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20914916m8 interfaceC20914916m8LLJJJIL;
        Intrinsics.checkNotNullParameter(voteSetting, "voteSetting");
        C20927316o8 c20927316o8 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        if (this.LIZ.invoke().intValue() == 1) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.LJFF;
            if (interfaceC20901816k12 != null && (c20905416kbH = interfaceC20901816k12.h()) != null && (interfaceC20901816k1 = c20905416kbH.LIZIZ) != null && (interfaceC20914916m8LLJJJIL = interfaceC20901816k1.LLJJJIL()) != null) {
                interfaceC20914916m8LLJJJIL.s21(j, voteSetting, false, 0L, C20922716nO.LIZJ);
                return;
            }
            return;
        }
        if (this.LIZ.invoke().intValue() == 7 && !LJIJJ()) {
            InterfaceC20901816k1 interfaceC20901816k13 = this.LJFF;
            if (interfaceC20901816k13 == null || (interfaceC20907116ksQ0 = interfaceC20901816k13.q0()) == null) {
                return;
            }
            C20916416mN c20916416mN = new C20916416mN(j, voteSetting, 4);
            int iOrdinal = ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_Unknown.ordinal();
            IBattleConfigSetting iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting.setVoteData(voteSetting);
            interfaceC20907116ksQ0.Pb(new C20914216m1(null, false, c20916416mN, iOrdinal, null, false, iBattleConfigSetting, null, 122855));
            return;
        }
        if (this.LIZ.invoke().intValue() != 7 || !LJIJJ()) {
            return;
        }
        C20936216pZ c20936216pZ = C20936216pZ.LIZ;
        c20936216pZ.getClass();
        if (!((Boolean) C20936216pZ.LJFF.getValue(c20936216pZ, C20936216pZ.LIZIZ[3])).booleanValue()) {
            return;
        }
        boolean zGh0 = this.LIZJ.Gh0();
        boolean zLLLF = this.LIZJ.LLLF();
        InterfaceC20901816k1 interfaceC20901816k14 = this.LJFF;
        if (interfaceC20901816k14 == null || (c20926816o3F1 = interfaceC20901816k14.F1()) == null) {
            return;
        }
        if (zGh0) {
            if (zLLLF) {
                C20928716oM c20928716oM = C20928716oM.LIZJ;
                InterfaceC20910516lQ battleSettings = this.LIZJ.getBattleSettings();
                if (battleSettings == null) {
                    return;
                }
                long battleId = battleSettings.getBattleId();
                long duration = battleSettings.getDuration();
                IBattleConfigSetting battleConfigSetting = battleSettings.getBattleConfigSetting();
                if (battleConfigSetting == null || (voteData = battleConfigSetting.getVoteData()) == null) {
                    return;
                }
                c20926816o3F1.Zk1(new C20927216o7(PkBaseDataContext.PKModType.Vote, duration, c20927316o8, new C1758210vkG(3, 1, true, true, battleId), new C20927716oC(voteData), objArr8 == true ? 1 : 0, objArr7 == true ? 1 : 0, new AnonymousClass1744() { // from class: X.174J
                    {
                        C174S c174s = new C174H() { // from class: X.174S
                        };
                    }
                }, 0L, c20928716oM), null);
                return;
            }
            C20928716oM c20928716oM2 = C20928716oM.LIZJ;
            InterfaceC20910516lQ battleSettings2 = this.LIZJ.getBattleSettings();
            if (battleSettings2 == null) {
                return;
            }
            c20926816o3F1.Zk1(new C20927216o7(PkBaseDataContext.PKModType.Vote, j, objArr6 == true ? 1 : 0, new C1758210vkG(3, 1, true, false, battleSettings2.getBattleId()), new C20927716oC(voteSetting), objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, new AnonymousClass1744() { // from class: X.174J
                {
                    C174S c174s = new C174H() { // from class: X.174S
                    };
                }
            }, 0L, c20928716oM2), null);
            return;
        }
        C20928716oM c20928716oM3 = C20928716oM.LIZJ;
        InterfaceC20901816k1 interfaceC20901816k15 = this.LJFF;
        if (interfaceC20901816k15 == null || (interfaceC20941316qOI0 = interfaceC20901816k15.I0()) == null || (onlineUserList = interfaceC20941316qOI0.getOnlineUserList()) == null) {
            return;
        }
        PkBaseDataContext.PKModType pKModType = PkBaseDataContext.PKModType.Vote;
        PlayMode playMode = PlayMode.PERSONAL_PK;
        int size = onlineUserList.size();
        ArrayList arrayList = new ArrayList();
        Iterator<IAnchorLinkUser> it = onlineUserList.iterator();
        while (it.hasNext()) {
            IBaseUser user = it.next().getUser();
            if (user != null && (strLIZ = C1639270seQ.LIZ(user)) != null) {
                arrayList.add(strLIZ);
            }
        }
        c20926816o3F1.al1(new C20927216o7(pKModType, j, new C20927316o8(playMode, size, arrayList), objArr3 == true ? 1 : 0, new C20927716oC(voteSetting), objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, new AnonymousClass1744() { // from class: X.174J
            {
                C174S c174s = new C174H() { // from class: X.174S
                };
            }
        }, 0L, c20928716oM3), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20920916n6
    public final void LJII(C20926616o1 battleInviteParams, InterfaceC20929416oT interfaceC20929416oT) {
        long channelId;
        boolean z;
        IBattleConfigSetting iBattleConfigSetting;
        C20915716mG c20915716mGO2;
        String strLIZ;
        Disposable disposableSubscribe;
        C20915716mG c20915716mGO22;
        C20926216nx c20926216nxLLLIILIL;
        Intrinsics.checkNotNullParameter(battleInviteParams, "battleInviteParams");
        if (!this.LJIIJ && !(this.LJIILLIIL.getValue() instanceof C20929116oQ)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C20916116mK c20916116mK = battleInviteParams.LIZ;
            InterfaceC20938316pu interfaceC20938316puLJIILL = LJIILL();
            if (interfaceC20938316puLJIILL != null) {
                channelId = interfaceC20938316puLJIILL.getChannelId();
            } else {
                channelId = 0;
            }
            if (!(this.LIZIZ.getValue() instanceof C20930716og) && !(this.LIZIZ.getValue() instanceof C20959416tJ)) {
                z = false;
            } else {
                z = true;
            }
            int type = c20916116mK.LIZ.getType();
            long jLJJJJLL = this.LIZJ.LJJJJLL();
            long j = c20916116mK.LIZIZ;
            AbstractC20915216mB abstractC20915216mB = battleInviteParams.LIZIZ;
            T tLJIJJLI = 0;
            tLJIJJLI = 0;
            if (abstractC20915216mB instanceof C20918416mh) {
                iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.Vote.getType());
                iBattleConfigSetting.setVoteData(((C20918416mh) battleInviteParams.LIZIZ).LIZIZ);
            } else if (abstractC20915216mB instanceof C20917516mY) {
                iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.Default.getType());
                iBattleConfigSetting.setSelfData(((C20917516mY) battleInviteParams.LIZIZ).LIZIZ);
            } else if (abstractC20915216mB instanceof C20918116me) {
                iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.Default.getType());
                iBattleConfigSetting.setShellConfig(((C20918116me) battleInviteParams.LIZIZ).LIZIZ);
            } else if (abstractC20915216mB instanceof C20915416mD) {
                iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.Default.getType());
                iBattleConfigSetting.setActivityId(((C20915416mD) battleInviteParams.LIZIZ).LIZIZ);
            } else if (abstractC20915216mB instanceof C20915316mC) {
                iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.BreakThrough.getType());
            } else if (abstractC20915216mB instanceof C20918316mg) {
                iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                iBattleConfigSetting.setSpecifyGiftConfig(((C20918316mg) battleInviteParams.LIZIZ).LIZIZ);
            } else if (abstractC20915216mB instanceof C20918616mj) {
                iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.Survival.getType());
            } else if (abstractC20915216mB instanceof C20918516mi) {
                iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.RobC.getType());
            } else if (abstractC20915216mB instanceof C20918016md) {
                iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.Custom.getType());
                iBattleConfigSetting.setCustomConfig(((C20918016md) battleInviteParams.LIZIZ).LIZIZ);
            } else if (abstractC20915216mB instanceof C20915116mA) {
                iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.SeasonRank.getType());
            } else {
                iBattleConfigSetting = null;
            }
            String json = GsonProtectorUtils.toJson(Json.getGson(), iBattleConfigSetting);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request battleInvite ");
            sb.append(battleInviteParams);
            sb.append(' ');
            sb.append(json);
            C21223317um.LJ("ttlive_anchor_pk_launcher", StringBuilderCache.release(sb), null);
            InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
            if (interfaceC20901816k1 != null && (c20926216nxLLLIILIL = interfaceC20901816k1.LLLIILIL()) != null) {
                c20926216nxLLLIILIL.LIZIZ();
            }
            this.LJIIJ = true;
            LJJ();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (C21000716zy.LIZ.LIZLLL()) {
                if (this.LIZ.invoke().intValue() == 7) {
                    InterfaceC20901816k1 interfaceC20901816k12 = this.LJFF;
                    if (interfaceC20901816k12 != null && (c20915716mGO22 = interfaceC20901816k12.o2()) != null) {
                        tLJIJJLI = c20915716mGO22.LIZ(battleInviteParams);
                    }
                } else {
                    tLJIJJLI = this.LJJIII.LJIJJLI(c20916116mK.LIZ.getType(), iBattleConfigSetting, c20916116mK.LIZIZ, c20916116mK.LJ, battleInviteParams);
                }
                objectRef.element = tLJIJJLI;
            } else if (this.LIZ.invoke().intValue() == 7) {
                InterfaceC20901816k1 interfaceC20901816k13 = this.LJFF;
                if (interfaceC20901816k13 != null && (c20915716mGO2 = interfaceC20901816k13.o2()) != null) {
                    c20915716mGO2.LIZIZ("livesdk_connection_invite", c20915716mGO2.LIZ(battleInviteParams));
                }
            } else {
                C20910016lL c20910016lL = this.LJJIII;
                int type2 = c20916116mK.LIZ.getType();
                long j2 = c20916116mK.LIZIZ;
                long j3 = c20916116mK.LJ;
                c20910016lL.getClass();
                c20910016lL.LJIL("livesdk_connection_invite", c20910016lL.LJIJJLI(type2, iBattleConfigSetting, j2, j3, battleInviteParams));
            }
            InterfaceC20981816wv interfaceC20981816wvLJIIZILJ = LJIIZILJ();
            if (interfaceC20981816wvLJIIZILJ != null) {
                int i = c20916116mK.LIZJ;
                IClientAttachedInfo iClientAttachedInfo = c20916116mK.LJFF;
                if (iClientAttachedInfo != null) {
                    strLIZ = C20877616g7.LIZ(iClientAttachedInfo);
                } else {
                    strLIZ = null;
                }
                Observable observableLJII = interfaceC20981816wvLJIIZILJ.LJII(channelId, z, type, jLJJJJLL, j, json, i, strLIZ);
                if (observableLJII != null) {
                    Scheduler schedulerIo = Schedulers.io();
                    Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                    Observable observableSubscribeOn = observableLJII.subscribeOn(schedulerIo);
                    if (observableSubscribeOn != null) {
                        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                        Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                        if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS1S0500100_43(jCurrentTimeMillis, interfaceC20929416oT, battleInviteParams, c20916116mK, this, objectRef, 0), 605), new AConsumerS130S0100000_43((Object) new AObjectS1S0500100_43(jCurrentTimeMillis, interfaceC20929416oT, battleInviteParams, c20916116mK, this, objectRef, 1), 607))) != null) {
                            this.LJIIIZ.add(disposableSubscribe);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        C21198317qk.LIZ(R.string.__res_0x7f119d03, 0);
    }

    public final void LJIIL(C20928516oK params, C0PMN c0pmn) {
        String strOptString;
        String string;
        String string2;
        String strOptString2;
        String string3;
        String string4;
        String string5;
        long channelId;
        Disposable disposableSubscribe;
        C20880916ge c20880916geLLLLZLL;
        InterfaceC20908616l7 interfaceC20908616l7Q;
        C20926216nx c20926216nxLLLIILIL;
        long channelId2;
        Disposable disposableSubscribe2;
        long channelId3;
        boolean z;
        Observable observableLJII;
        Disposable disposableSubscribe3;
        C20926216nx c20926216nxLLLIILIL2;
        InterfaceC20908616l7 interfaceC20908616l7Q2;
        Intrinsics.checkNotNullParameter(params, "params");
        Integer num = params.LIZ;
        int type = BattleLaunchType.Invite.getType();
        Long lValueOf = null;
        if (num != null && num.intValue() == type) {
            if (this.LJIIJ || ((this.LJIILLIIL.getValue() instanceof C20929116oQ) && !LJIJJ())) {
                C21198317qk.LIZ(R.string.__res_0x7f119d03, 0);
                return;
            }
            JSONObject jSONObjectLIZ = C20928016oF.LIZ(params);
            if (jSONObjectLIZ == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC20938316pu interfaceC20938316puLJIILL = LJIILL();
            if (interfaceC20938316puLJIILL != null) {
                channelId3 = interfaceC20938316puLJIILL.getChannelId();
            } else {
                channelId3 = 0;
            }
            if (!(this.LIZIZ.getValue() instanceof C20930716og) && !(this.LIZIZ.getValue() instanceof C20959416tJ)) {
                z = false;
            } else {
                z = true;
            }
            int iOptInt = jSONObjectLIZ.optInt("invite_type");
            long jLJJJJLL = this.LIZJ.LJJJJLL();
            long jOptLong = jSONObjectLIZ.optLong("duration");
            String strOptString3 = jSONObjectLIZ.optString("battle_config_setting_str");
            int iOptInt2 = jSONObjectLIZ.optInt("multi_pk_mode");
            String strOptString4 = jSONObjectLIZ.optString("client_attached_info");
            InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
            if (interfaceC20901816k1 != null && (interfaceC20908616l7Q2 = interfaceC20901816k1.Q()) != null) {
                interfaceC20908616l7Q2.OF(true);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request battleInvite by jsb ");
            sb.append(jSONObjectLIZ);
            C21223317um.LJ("ttlive_anchor_pk_launcher", StringBuilderCache.release(sb), null);
            InterfaceC20901816k1 interfaceC20901816k12 = this.LJFF;
            if (interfaceC20901816k12 != null && (c20926216nxLLLIILIL2 = interfaceC20901816k12.LLLIILIL()) != null) {
                c20926216nxLLLIILIL2.LIZIZ();
            }
            this.LJIIJ = true;
            LJJ();
            InterfaceC20981816wv interfaceC20981816wvLJIIZILJ = LJIIZILJ();
            if (interfaceC20981816wvLJIIZILJ == null || (observableLJII = interfaceC20981816wvLJIIZILJ.LJII(channelId3, z, iOptInt, jLJJJJLL, jOptLong, strOptString3, iOptInt2, strOptString4)) == null) {
                return;
            }
            Scheduler schedulerIo = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
            Observable observableSubscribeOn = observableLJII.subscribeOn(schedulerIo);
            if (observableSubscribeOn == null) {
                return;
            }
            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
            Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
            Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
            if (observableObserveOn == null || (disposableSubscribe3 = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S0302100_43(this, iOptInt, iOptInt2, jCurrentTimeMillis, jSONObjectLIZ, c0pmn, 0), 610), new AConsumerS130S0100000_43((Object) new AObjectS0S0302100_43(this, iOptInt, iOptInt2, jCurrentTimeMillis, jSONObjectLIZ, c0pmn, 1), 612))) == null) {
                return;
            }
            this.LJIIIZ.add(disposableSubscribe3);
            return;
        }
        int type2 = BattleLaunchType.Reply.getType();
        if (num != null && num.intValue() == type2) {
            JSONObject jSONObjectLIZ2 = C20928016oF.LIZ(params);
            if (jSONObjectLIZ2 == null) {
                return;
            }
            int iOptInt3 = jSONObjectLIZ2.optInt("reply_status");
            String strValueOf = String.valueOf(jSONObjectLIZ2.optLong("invite_uid"));
            int iOptInt4 = jSONObjectLIZ2.optInt("invite_type");
            int iOptInt5 = jSONObjectLIZ2.optInt("multi_pk_mode");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("replyBattle ");
            sb2.append(strValueOf);
            sb2.append(" status=");
            sb2.append(iOptInt3);
            C21223317um.LIZLLL("ttlive_anchor_pk_launcher", StringBuilderCache.release(sb2));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            InterfaceC20981816wv interfaceC20981816wvLJIIZILJ2 = LJIIZILJ();
            if (interfaceC20981816wvLJIIZILJ2 == null) {
                return;
            }
            InterfaceC20938316pu interfaceC20938316puLJIILL2 = LJIILL();
            if (interfaceC20938316puLJIILL2 != null) {
                channelId2 = interfaceC20938316puLJIILL2.getChannelId();
            } else {
                channelId2 = 0;
            }
            Observable observableLJJIJL = interfaceC20981816wvLJIIZILJ2.LJJIJL(strValueOf, iOptInt3, channelId2, this.LIZJ.LJJJJLL(), iOptInt4, iOptInt5, this.LIZ.invoke().intValue());
            if (observableLJJIJL == null) {
                return;
            }
            Scheduler schedulerIo2 = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo2, "io()");
            Observable observableSubscribeOn2 = observableLJJIJL.subscribeOn(schedulerIo2);
            if (observableSubscribeOn2 == null) {
                return;
            }
            Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
            Intrinsics.checkNotNullExpressionValue(schedulerMainThread2, "mainThread()");
            Observable observableObserveOn2 = observableSubscribeOn2.observeOn(schedulerMainThread2);
            if (observableObserveOn2 == null || (disposableSubscribe2 = observableObserveOn2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S1201100_43(this, strValueOf, iOptInt3, jCurrentTimeMillis2, c0pmn, 0), 606), new AConsumerS130S0100000_43((Object) new AObjectS0S1201100_43(this, strValueOf, iOptInt3, jCurrentTimeMillis2, c0pmn, 1), 608))) == null) {
                return;
            }
            this.LJIIIZ.add(disposableSubscribe2);
            return;
        }
        int type3 = BattleLaunchType.Open.getType();
        if (num != null && num.intValue() == type3) {
            JSONObject jSONObjectLIZ3 = C20928016oF.LIZ(params);
            if (jSONObjectLIZ3 == null) {
                return;
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            InterfaceC20938316pu interfaceC20938316puLJIILL3 = LJIILL();
            if (interfaceC20938316puLJIILL3 != null) {
                channelId = interfaceC20938316puLJIILL3.getChannelId();
            } else {
                channelId = 0;
            }
            long jOptLong2 = jSONObjectLIZ3.optLong("duration");
            int iOptInt6 = jSONObjectLIZ3.optInt("invite_type");
            String strOptString5 = jSONObjectLIZ3.optString("theme");
            String strOptString6 = jSONObjectLIZ3.optString("token");
            String strOptString7 = jSONObjectLIZ3.optString("battle_config_setting_str");
            String strOptString8 = jSONObjectLIZ3.optString("invitee_ids");
            int iOptInt7 = jSONObjectLIZ3.optInt("multi_pk_mode");
            InterfaceC20901816k1 interfaceC20901816k13 = this.LJFF;
            if (interfaceC20901816k13 != null && (c20926216nxLLLIILIL = interfaceC20901816k13.LLLIILIL()) != null) {
                c20926216nxLLLIILIL.LIZIZ();
            }
            InterfaceC20901816k1 interfaceC20901816k14 = this.LJFF;
            if (interfaceC20901816k14 != null && (interfaceC20908616l7Q = interfaceC20901816k14.Q()) != null) {
                interfaceC20908616l7Q.OF(true);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("battleOpenByJsb inviteeIds = ");
            sb3.append(strOptString8);
            sb3.append(", battleConfigSettingStr = ");
            sb3.append(strOptString7);
            sb3.append(", duration = ");
            sb3.append(jOptLong2);
            C21223317um.LIZJ(4, "ttlive_anchor_pk_launcher", StringBuilderCache.release(sb3), null);
            InterfaceC20981816wv interfaceC20981816wvLJIIZILJ3 = LJIIZILJ();
            if (interfaceC20981816wvLJIIZILJ3 == null) {
                return;
            }
            InterfaceC20901816k1 interfaceC20901816k15 = this.LJFF;
            if (interfaceC20901816k15 != null && (c20880916geLLLLZLL = interfaceC20901816k15.LLLLZLL()) != null) {
                lValueOf = Long.valueOf(c20880916geLLLLZLL.LIZLLL());
            }
            Intrinsics.checkNotNull(strOptString8);
            Observable observableLJJIII = interfaceC20981816wvLJIIZILJ3.LJJIII(channelId, jOptLong2, strOptString5, iOptInt6, strOptString6, strOptString7, lValueOf, strOptString8, iOptInt7, null);
            if (observableLJJIII == null) {
                return;
            }
            Scheduler schedulerIo3 = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo3, "io()");
            Observable observableSubscribeOn3 = observableLJJIII.subscribeOn(schedulerIo3);
            if (observableSubscribeOn3 == null) {
                return;
            }
            Scheduler schedulerMainThread3 = AndroidSchedulers.mainThread();
            Intrinsics.checkNotNullExpressionValue(schedulerMainThread3, "mainThread()");
            Observable observableObserveOn3 = observableSubscribeOn3.observeOn(schedulerMainThread3);
            if (observableObserveOn3 == null || (disposableSubscribe = observableObserveOn3.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S1301300_43(this, iOptInt7, jOptLong2, jCurrentTimeMillis3, channelId, strOptString8, jSONObjectLIZ3, c0pmn, 0), 600), new AConsumerS130S0100000_43((Object) new AObjectS0S1301300_43(this, iOptInt7, jOptLong2, jCurrentTimeMillis3, channelId, strOptString8, jSONObjectLIZ3, c0pmn, 1), 602))) == null) {
                return;
            }
            this.LJIIIZ.add(disposableSubscribe);
            return;
        }
        int type4 = BattleLaunchType.BizInvite.getType();
        String str = "";
        if (num != null && num.intValue() == type4) {
            try {
                JSONObject jSONObjectLIZ4 = C20928016oF.LIZ(params);
                if (jSONObjectLIZ4 == null || (strOptString2 = jSONObjectLIZ4.optString("battle_config_setting_str")) == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(strOptString2);
                Object obj = jSONObject.get("game_config");
                if (obj == null || (string3 = obj.toString()) == null) {
                    string3 = "";
                }
                Object obj2 = jSONObject.get("limited_by_mix_stream_type");
                if (obj2 != null) {
                    string4 = obj2.toString();
                } else {
                    string4 = null;
                }
                Object obj3 = new JSONObject(string3).get("game_app_id");
                if (obj3 != null) {
                    string5 = obj3.toString();
                } else {
                    string5 = null;
                }
                int iOrdinal = ILinkMicBizInviteMessage.BizInviteType.BizInviteStart.ordinal();
                LinkmicBizType linkmicBizType = LinkmicBizType.LinkmicBizTypeOpenGame;
                if (string5 != null) {
                    str = string5;
                }
                LJIILIIL(new C20928416oJ(new C20923616nX(iOrdinal, linkmicBizType, str, Intrinsics.areEqual(string4, ProfileManager.VERSION), 40)), c0pmn);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mer.pkb.lau1.pka", "bizinv3bjsb", "java/lang/Throwable", ProfileManager.VERSION);
                C21223317um.LIZJ(4, "bizInviteByJsb", th.toString(), null);
                return;
            }
        }
        int type5 = BattleLaunchType.BizEnd.getType();
        if (num == null || num.intValue() != type5) {
            return;
        }
        try {
            JSONObject jSONObjectLIZ5 = C20928016oF.LIZ(params);
            if (jSONObjectLIZ5 == null || (strOptString = jSONObjectLIZ5.optString("battle_config_setting_str")) == null) {
                return;
            }
            Object obj4 = new JSONObject(strOptString).get("game_config");
            if (obj4 == null || (string = obj4.toString()) == null) {
                string = "";
            }
            Object obj5 = new JSONObject(string).get("game_app_id");
            if (obj5 != null) {
                string2 = obj5.toString();
            } else {
                string2 = null;
            }
            LinkmicBizType linkmicBizType2 = LinkmicBizType.LinkmicBizTypeOpenGame;
            if (string2 != null) {
                str = string2;
            }
            LJIIJ(new C20928316oI(new C20923616nX(0, linkmicBizType2, str, false, 57), "bizEndByJsb"), c0pmn);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.rev.im.mer.pkb.lau1.pka", "bizendbjsb", "java/lang/Throwable", ProfileManager.VERSION);
            C21223317um.LIZJ(4, "bizEndByJsb", th2.toString(), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILIIL(C20928416oJ bizInviteParams, C0PMN c0pmn) throws NumberFormatException {
        Boolean boolValueOf;
        long channelId;
        Observable observableLJIIJ;
        Disposable disposableSubscribe;
        C20903316kG c20903316kGLLLIIII;
        String strLIZLLL;
        T tLJIJJLI;
        C20915716mG c20915716mGO2;
        Integer numValueOf;
        C20900016jj c20900016jjS0;
        String strLIZ;
        C20900016jj c20900016jjS02;
        int iLIZIZ;
        C20893516ig c20893516igU2;
        C20902216k5 c20902216k5A2;
        InterfaceC20941316qO interfaceC20941316qOLIZ;
        List<IAnchorLinkUser> onlineUserList;
        InterfaceC20908616l7 interfaceC20908616l7Q;
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        C20991216yR c20991216yRLJLJLJ;
        Intrinsics.checkNotNullParameter(bizInviteParams, "bizInviteParams");
        if (!this.LJIIJ && !(this.LJIILLIIL.getValue() instanceof C20929116oQ)) {
            InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
            if (interfaceC20901816k1 != null && (interfaceC20862716diLJJZZIII = interfaceC20901816k1.LJJZZIII()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ()) != null) {
                boolValueOf = Boolean.valueOf(c20991216yRLJLJLJ.LJJLL());
            } else {
                boolValueOf = null;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String str = "0";
            if (C21000716zy.LIZ.LIZLLL()) {
                if (this.LIZ.invoke().intValue() == 7) {
                    InterfaceC20901816k1 interfaceC20901816k12 = this.LJFF;
                    if (interfaceC20901816k12 != null && (c20915716mGO2 = interfaceC20901816k12.o2()) != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        InterfaceC20901816k1 interfaceC20901816k13 = c20915716mGO2.LIZ;
                        if (interfaceC20901816k13 != null && (interfaceC20908616l7Q = interfaceC20901816k13.Q()) != null) {
                            linkedHashMap.putAll(interfaceC20908616l7Q.Mb0());
                        }
                        linkedHashMap.put("invite_mode", "cohost_game");
                        linkedHashMap.put("is_oncemore", "0");
                        linkedHashMap.put("invite_type", "play");
                        linkedHashMap.put("invitee_room_status", "pk");
                        InterfaceC20901816k1 interfaceC20901816k14 = c20915716mGO2.LIZ;
                        if (interfaceC20901816k14 != null && (c20902216k5A2 = interfaceC20901816k14.A2()) != null && (interfaceC20941316qOLIZ = c20902216k5A2.LIZ()) != null && (onlineUserList = interfaceC20941316qOLIZ.getOnlineUserList()) != null) {
                            numValueOf = Integer.valueOf(onlineUserList.size());
                        } else {
                            numValueOf = null;
                        }
                        linkedHashMap.put("invitee_connect_cnt", String.valueOf(numValueOf));
                        InterfaceC20901816k1 interfaceC20901816k15 = c20915716mGO2.LIZ;
                        if (interfaceC20901816k15 != null) {
                            c20900016jjS0 = interfaceC20901816k15.s0();
                        } else {
                            c20900016jjS0 = null;
                        }
                        String str2 = "";
                        if (c20900016jjS0 == null || (strLIZ = c20900016jjS0.LIZ()) == null) {
                            strLIZ = "";
                        }
                        linkedHashMap.put("audience_connect_cnt", strLIZ);
                        linkedHashMap.put("anchor_connection_type", "invite");
                        InterfaceC20901816k1 interfaceC20901816k16 = c20915716mGO2.LIZ;
                        if (interfaceC20901816k16 != null && (c20900016jjS02 = interfaceC20901816k16.s0()) != null) {
                            InterfaceC20901816k1 interfaceC20901816k17 = c20915716mGO2.LIZ;
                            if (interfaceC20901816k17 != null && (c20893516igU2 = interfaceC20901816k17.u2()) != null) {
                                iLIZIZ = c20893516igU2.LIZIZ();
                            } else {
                                iLIZIZ = 0;
                            }
                            String strLJIILJJIL = c20900016jjS02.LJIILJJIL(iLIZIZ);
                            if (strLJIILJJIL != null) {
                                str2 = strLJIILJJIL;
                            }
                        }
                        linkedHashMap.put("invitee_list", str2);
                        linkedHashMap.put("list_num", "0");
                        tLJIJJLI = linkedHashMap;
                    } else {
                        tLJIJJLI = 0;
                    }
                } else {
                    tLJIJJLI = this.LJJIII.LJIJJLI(7, null, 0L, 0L, null);
                }
                objectRef.element = tLJIJJLI;
            }
            Map map = (Map) objectRef.element;
            if (map != null) {
                if (bizInviteParams.LIZ.LIZ == ILinkMicBizInviteMessage.BizInviteType.BizInviteReStart.ordinal()) {
                    str = ProfileManager.VERSION;
                }
                map.put("is_oncemore", str);
            }
            Map map2 = (Map) objectRef.element;
            if (map2 != null) {
                map2.put("open_game_app_id", bizInviteParams.LIZ.LIZJ);
            }
            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && bizInviteParams.LIZ.LJ) {
                C671240QEl c671240QEl = C671240QEl.LIZ;
                c671240QEl.getClass();
                if (!((C319330CWy) C671240QEl.LIZJ.getValue(c671240QEl, C671240QEl.LIZIZ[0])).LIZ()) {
                    C21198317qk.LIZ(R.string.__res_0x7f119b36, 0);
                    Map map3 = (Map) objectRef.element;
                    if (map3 != null) {
                        map3.put(MiPushCommandMessage.KEY_REASON, "fail_for_device_limited");
                    }
                    LJIL(null, "livesdk_connection_invite_fail", (Map) objectRef.element);
                    return;
                }
            }
            this.LJIIJ = true;
            InterfaceC20938316pu interfaceC20938316puLJIILL = LJIILL();
            long j = 0;
            if (interfaceC20938316puLJIILL != null) {
                channelId = interfaceC20938316puLJIILL.getChannelId();
            } else {
                channelId = 0;
            }
            int iOrdinal = bizInviteParams.LIZ.LIZIZ.ordinal();
            C20923616nX c20923616nX = bizInviteParams.LIZ;
            String str3 = c20923616nX.LIZJ;
            int i = c20923616nX.LIZ;
            InterfaceC20901816k1 interfaceC20901816k18 = this.LJFF;
            if (interfaceC20901816k18 != null && (c20903316kGLLLIIII = interfaceC20901816k18.LLLIIII()) != null && (strLIZLLL = c20903316kGLLLIIII.LIZLLL()) != null) {
                j = Long.parseLong(strLIZLLL);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJIL(null, "livesdk_connection_invite", (Map) objectRef.element);
            InterfaceC20981816wv interfaceC20981816wvLJIIZILJ = LJIIZILJ();
            if (interfaceC20981816wvLJIIZILJ != null && (observableLJIIJ = interfaceC20981816wvLJIIZILJ.LJIIJ(iOrdinal, channelId, i, j, str3)) != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableLJIIJ.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS1S0300100_43(jCurrentTimeMillis, this, bizInviteParams, c0pmn, 3), 595), new AConsumerS130S0100000_43((Object) new AObjectS0S0400100_43(this, objectRef, jCurrentTimeMillis, bizInviteParams, c0pmn, 3), 597))) != null) {
                        this.LJIIIZ.add(disposableSubscribe);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        C21198317qk.LIZ(R.string.__res_0x7f119d03, 0);
    }

    public final void LJIL(String str, String str2, Map map) {
        Map<String, String> mapLIZ;
        C20915716mG c20915716mGO2;
        Map<String, String> mapLIZ2;
        if (this.LIZ.invoke().intValue() == 7) {
            if (map != null) {
                if (str != null && (mapLIZ2 = C0Q6H.LIZ(str)) != null) {
                    map.putAll(mapLIZ2);
                }
                InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
                if (interfaceC20901816k1 != null && (c20915716mGO2 = interfaceC20901816k1.o2()) != null) {
                    c20915716mGO2.LIZIZ(str2, map);
                    return;
                }
                return;
            }
            return;
        }
        if (map != null && str != null && (mapLIZ = C0Q6H.LIZ(str)) != null) {
            map.putAll(mapLIZ);
        }
        this.LJJIII.LJIL(str2, map);
    }

    @Override // X.InterfaceC20920916n6
    public final void LJ(C20926716o2 battleOpenParams, InterfaceC20928816oN interfaceC20928816oN, Map<String, String> map) {
        long channelId;
        String json;
        IBattleConfigSetting iBattleConfigSetting;
        int netFormat;
        Disposable disposableSubscribe;
        C20880916ge c20880916geLLLLZLL;
        C20926216nx c20926216nxLLLIILIL;
        Intrinsics.checkNotNullParameter(battleOpenParams, "battleOpenParams");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20938316pu interfaceC20938316puLJIILL = LJIILL();
        if (interfaceC20938316puLJIILL != null) {
            channelId = interfaceC20938316puLJIILL.getChannelId();
        } else {
            channelId = 0;
        }
        C20927116o6 c20927116o6 = battleOpenParams.LIZ;
        long j = c20927116o6.LIZ;
        int type = c20927116o6.LIZLLL.getType();
        String str = c20927116o6.LJ;
        String str2 = c20927116o6.LJFF;
        AbstractC20915216mB abstractC20915216mB = battleOpenParams.LIZIZ;
        Long lValueOf = null;
        if (abstractC20915216mB instanceof C20918416mh) {
            IBattleConfigSetting iBattleConfigSetting2 = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting2.setModType(PkBaseDataContext.PKModType.Vote.getType());
            iBattleConfigSetting2.setVoteData(((C20918416mh) battleOpenParams.LIZIZ).LIZIZ);
            json = GsonProtectorUtils.toJson(Json.getGson(), iBattleConfigSetting2);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        } else if (abstractC20915216mB instanceof C20917516mY) {
            IBattleConfigSetting iBattleConfigSetting3 = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting3.setModType(PkBaseDataContext.PKModType.Default.getType());
            iBattleConfigSetting3.setSelfData(((C20917516mY) battleOpenParams.LIZIZ).LIZIZ);
            json = GsonProtectorUtils.toJson(Json.getGson(), iBattleConfigSetting3);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        } else if (abstractC20915216mB instanceof C20918116me) {
            IBattleConfigSetting iBattleConfigSetting4 = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting4.setModType(PkBaseDataContext.PKModType.Default.getType());
            iBattleConfigSetting4.setShellConfig(((C20918116me) battleOpenParams.LIZIZ).LIZIZ);
            json = GsonProtectorUtils.toJson(Json.getGson(), iBattleConfigSetting4);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        } else if (abstractC20915216mB instanceof C20918316mg) {
            IBattleConfigSetting iBattleConfigSetting5 = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting5.setModType(PkBaseDataContext.PKModType.Default.getType());
            iBattleConfigSetting5.setSpecifyGiftConfig(((C20918316mg) battleOpenParams.LIZIZ).LIZIZ);
            json = GsonProtectorUtils.toJson(Json.getGson(), iBattleConfigSetting5);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        } else if (abstractC20915216mB instanceof C20915416mD) {
            IBattleConfigSetting iBattleConfigSetting6 = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting6.setModType(PkBaseDataContext.PKModType.Default.getType());
            AbstractC20930516oe value = this.LIZIZ.getValue();
            if (value == null || !(value instanceof C20959416tJ)) {
                iBattleConfigSetting6.setActivityId(((C20915416mD) battleOpenParams.LIZIZ).LIZIZ);
            }
            json = GsonProtectorUtils.toJson(Json.getGson(), iBattleConfigSetting6);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        } else if (abstractC20915216mB instanceof C20915316mC) {
            IBattleConfigSetting iBattleConfigSetting7 = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting7.setModType(PkBaseDataContext.PKModType.BreakThrough.getType());
            json = GsonProtectorUtils.toJson(Json.getGson(), iBattleConfigSetting7);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        } else if (abstractC20915216mB instanceof C20918616mj) {
            IBattleConfigSetting iBattleConfigSetting8 = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting8.setModType(PkBaseDataContext.PKModType.Survival.getType());
            json = GsonProtectorUtils.toJson(Json.getGson(), iBattleConfigSetting8);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        } else if (abstractC20915216mB instanceof C20918516mi) {
            IBattleConfigSetting iBattleConfigSetting9 = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting9.setModType(PkBaseDataContext.PKModType.RobC.getType());
            json = GsonProtectorUtils.toJson(Json.getGson(), iBattleConfigSetting9);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        } else if (abstractC20915216mB instanceof C20918016md) {
            IBattleConfigSetting iBattleConfigSetting10 = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting10.setModType(PkBaseDataContext.PKModType.Custom.getType());
            iBattleConfigSetting10.setCustomConfig(((C20918016md) battleOpenParams.LIZIZ).LIZIZ);
            json = GsonProtectorUtils.toJson(Json.getGson(), iBattleConfigSetting10);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        } else if (abstractC20915216mB instanceof C20915116mA) {
            IBattleConfigSetting iBattleConfigSetting11 = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting11.setModType(PkBaseDataContext.PKModType.SeasonRank.getType());
            json = GsonProtectorUtils.toJson(Json.getGson(), iBattleConfigSetting11);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        } else {
            C20927116o6 c20927116o62 = battleOpenParams.LIZ;
            if (c20927116o62 != null && (iBattleConfigSetting = c20927116o62.LJIIIIZZ) != null) {
                json = GsonProtectorUtils.toJson(Json.getGson(), iBattleConfigSetting);
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
            } else {
                json = null;
            }
        }
        String strJoinToString$default = "";
        if (json == null) {
            json = "";
        }
        List<String> list = c20927116o6.LJI;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str3 : list) {
                if (str3.length() > 0) {
                    arrayList.add(str3);
                }
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        PlayMode playMode = c20927116o6.LIZJ;
        if (playMode != null) {
            netFormat = playMode.toNetFormat();
        } else {
            netFormat = 0;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJFF;
        if (interfaceC20901816k1 != null && (c20926216nxLLLIILIL = interfaceC20901816k1.LLLIILIL()) != null) {
            c20926216nxLLLIILIL.LIZIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(battleOpenParams.LIZJ);
        sb.append(" multiBattleOpen inviteeIds = ");
        sb.append(strJoinToString$default);
        sb.append(", battleConfigSettingStr = ");
        sb.append(json);
        sb.append(", duration = ");
        sb.append(j);
        C21223317um.LIZJ(4, "ttlive_anchor_pk_launcher", StringBuilderCache.release(sb), null);
        InterfaceC20981816wv interfaceC20981816wvLJIIZILJ = LJIIZILJ();
        if (interfaceC20981816wvLJIIZILJ != null) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.LJFF;
            if (interfaceC20901816k12 != null && (c20880916geLLLLZLL = interfaceC20901816k12.LLLLZLL()) != null) {
                lValueOf = Long.valueOf(c20880916geLLLLZLL.LIZLLL());
            }
            Observable observableLJJIII = interfaceC20981816wvLJIIZILJ.LJJIII(channelId, j, str, type, str2, json, lValueOf, strJoinToString$default, netFormat, map);
            if (observableLJJIII != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableLJJIII.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S1300200_43(jCurrentTimeMillis, channelId, interfaceC20928816oN, battleOpenParams, this, strJoinToString$default, 0), 609), new AConsumerS130S0100000_43((Object) new AObjectS0S1300200_43(jCurrentTimeMillis, channelId, interfaceC20928816oN, battleOpenParams, this, strJoinToString$default, 1), 604))) != null) {
                        this.LJIIIZ.add(disposableSubscribe);
                    }
                }
            }
        }
    }

    public PkAnchorLauncher(Function0 scene, MutableLiveData pkState, InterfaceC20912116lg pkBaseService, IRoom iRoom, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA, InterfaceC20897816jN interfaceC20897816jN) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(pkState, "pkState");
        Intrinsics.checkNotNullParameter(pkBaseService, "pkBaseService");
        this.LIZ = scene;
        this.LIZIZ = pkState;
        this.LIZJ = pkBaseService;
        this.LIZLLL = iRoom;
        this.LJ = interfaceC1487320ohL;
        this.LJFF = interfaceC20901816k1;
        this.LJI = interfaceC1641590siA;
        this.LJII = interfaceC20897816jN;
        this.LJIIIZ = new CompositeDisposable();
        MutableLiveData<AbstractC20929016oP> mutableLiveData = new MutableLiveData<>();
        this.LJIILL = mutableLiveData;
        this.LJIILLIIL = mutableLiveData;
        MutableLiveData<C20921716nE> mutableLiveData2 = new MutableLiveData<>();
        this.LJIIZILJ = mutableLiveData2;
        this.LJIJ = mutableLiveData2;
        MutableLiveData<C20921616nD> mutableLiveData3 = new MutableLiveData<>();
        this.LJIJI = mutableLiveData3;
        this.LJIJJ = mutableLiveData3;
        MutableLiveData<C20922016nH> mutableLiveData4 = new MutableLiveData<>();
        this.LJIJJLI = mutableLiveData4;
        this.LJIL = mutableLiveData4;
        MutableLiveData<C20922116nI> mutableLiveData5 = new MutableLiveData<>();
        this.LJJ = mutableLiveData5;
        this.LJJI = mutableLiveData5;
        MutableLiveData<C471390ITu> mutableLiveData6 = new MutableLiveData<>();
        this.LJJIFFI = mutableLiveData6;
        this.LJJII = mutableLiveData6;
        this.LJJIII = new C20910016lL(interfaceC20901816k1, true, iRoom == null ? (IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class)) : iRoom, interfaceC20897816jN);
    }
}
