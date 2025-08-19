package com.bytedance.android.live.revlink.impl.pk.feedview.machine;

import X.AbstractC21030417Bj;
import X.AbstractC21034217Cv;
import X.C1637570sbg;
import X.C1639270seQ;
import X.C17BH;
import X.C17BP;
import X.C17CB;
import X.C17CC;
import X.C17CD;
import X.C17CU;
import X.C17D1;
import X.C17D3;
import X.C17D9;
import X.C17DD;
import X.C17DE;
import X.C17DF;
import X.C17DG;
import X.C17DH;
import X.C17DI;
import X.C17E4;
import X.C17E8;
import X.C17E9;
import X.C20892816iZ;
import X.C20901916k2;
import X.C20915516mE;
import X.C21030717Bm;
import X.C21032217Cb;
import X.C21032817Ch;
import X.C21032917Ci;
import X.C21033017Cj;
import X.C21033317Cm;
import X.C21034717Da;
import X.C2481609hD;
import X.C945080aal;
import X.C946800adX;
import X.InterfaceC1638720sdX;
import X.InterfaceC20910516lQ;
import X.InterfaceC20981816wv;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.model.extension.IRoomLinkExt;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;
import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.IBattleSkinConfig;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage;
import com.bytedance.android.livesdk.link.model.IRoomLinkInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge;
import com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FeedPkMachinePresenter {
    public final C17E8 LIZ;
    public final CompositeDisposable LIZIZ;
    public IRoom LIZJ;
    public C17D9 LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public List<? extends InterfaceC1638720sdX> LJII;
    public Long LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final void LIZLLL() {
        List<? extends InterfaceC1638720sdX> list = this.LJII;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                LJI((InterfaceC1638720sdX) it.next());
            }
        }
        this.LJII = null;
    }

    public final C17E4 LJ() {
        AbstractC21034217Cv state = this.LIZ.getState();
        if (state instanceof C17D1) {
            C17E4 c17e4 = ((C17D1) state).LIZJ;
            return new C17E4(c17e4.LIZ, c17e4.LIZIZ);
        }
        if (state instanceof C21034717Da) {
            Long l = this.LJIIIIZZ;
            if (l != null) {
                return new C17E4(l.longValue(), true);
            }
            return new C17E4(C946800adX.LIZ(), false);
        }
        return new C17E4(C946800adX.LIZ(), false);
    }

    public FeedPkMachinePresenter(C17BH machine) {
        Intrinsics.checkNotNullParameter(machine, "machine");
        this.LIZ = machine;
        this.LIZIZ = new CompositeDisposable();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(359));
    }

    public final void LJIIIIZZ(AbstractC21030417Bj abstractC21030417Bj) {
        Intrinsics.checkNotNullParameter(abstractC21030417Bj, "<this>");
        if ((abstractC21030417Bj instanceof C17DG) || (abstractC21030417Bj instanceof C21032217Cb) || (abstractC21030417Bj instanceof C17DF) || (abstractC21030417Bj instanceof C17DI) || (abstractC21030417Bj instanceof C17DE) || (abstractC21030417Bj instanceof C17DD) || (abstractC21030417Bj instanceof C17DH)) {
            this.LJIIIIZZ = null;
        }
        this.LIZ.LJFF(abstractC21030417Bj);
    }

    public final void LJFF(IBattleStatsMeta iBattleStatsMeta) {
        IBattleSkinConfig skinConfig;
        int skinType;
        IBattleDataSetting battleSetting;
        if (iBattleStatsMeta != null && (battleSetting = iBattleStatsMeta.getBattleSetting()) != null) {
            if (C20892816iZ.LIZLLL(battleSetting)) {
                LJIIIIZZ(new C17DF(LJ()));
                return;
            } else {
                LJIIIIZZ(new C21033017Cj(new C21030717Bm(LIZ(battleSetting, iBattleStatsMeta.getSkinConfig(), iBattleStatsMeta.getSkinType()), iBattleStatsMeta)));
                return;
            }
        }
        AbstractC21034217Cv state = this.LIZ.getState();
        if (state instanceof C17D3) {
            InterfaceC20910516lQ interfaceC20910516lQ = ((C17D3) state).LIZJ.LIZLLL;
            if (iBattleStatsMeta != null) {
                skinConfig = iBattleStatsMeta.getSkinConfig();
                skinType = iBattleStatsMeta.getSkinType();
            } else {
                skinConfig = null;
                skinType = 0;
            }
            LJIIIIZZ(new C21033017Cj(new C21030717Bm(LIZ(interfaceC20910516lQ, skinConfig, skinType), null)));
        }
    }

    public final void LJII(ILinkMicBattleFinishMessage iLinkMicBattleFinishMessage) {
        IBattleMessageSetting battleSetting;
        AbstractC21034217Cv state = this.LIZ.getState();
        if ((state instanceof C17D3) && (battleSetting = iLinkMicBattleFinishMessage.getBattleSetting()) != null) {
            if (((C17D3) state).LIZJ.LIZ == battleSetting.getBattleId()) {
                IBattleMessageSetting battleSetting2 = iLinkMicBattleFinishMessage.getBattleSetting();
                if (battleSetting2 != null && C20892816iZ.LIZLLL(battleSetting2)) {
                    LJIIIIZZ(new C17DI(LJ()));
                    return;
                }
                IBattleMessageSetting battleSetting3 = iLinkMicBattleFinishMessage.getBattleSetting();
                if (battleSetting3 == null) {
                    return;
                }
                LJIIIIZZ(new C21033317Cm(new C17CD(LIZ(battleSetting3, iLinkMicBattleFinishMessage.getSkinConfig(), iLinkMicBattleFinishMessage.getSkinType()), iLinkMicBattleFinishMessage)));
            }
        }
    }

    public final void LIZIZ(C17D9 c17d9) {
        if (this.LJ) {
            return;
        }
        C2481609hD.LIZIZ.getClass();
        Disposable disposableSubscribe = c17d9.LIZ(C2481609hD.LJFF).subscribe(new AConsumerS130S0100000_43((Function1) new FeedPkMachinePresenter$doMessageListen$1(this), 867));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZIZ);
        }
        Disposable disposableSubscribe2 = c17d9.LIZ(C2481609hD.LJI).subscribe(new AConsumerS130S0100000_43((Function1) new FeedPkMachinePresenter$doMessageListen$2(this), 868));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.LIZIZ);
        }
        Disposable disposableSubscribe3 = c17d9.LIZ(C2481609hD.LJIIL).subscribe(new AConsumerS130S0100000_43((Function1) new FeedPkMachinePresenter$doMessageListen$3(this), 869));
        if (disposableSubscribe3 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.LIZIZ);
        }
        Disposable disposableSubscribe4 = c17d9.LIZ(C2481609hD.LJII).subscribe(new AConsumerS130S0100000_43((Function1) new FeedPkMachinePresenter$doMessageListen$4(this), 870));
        if (disposableSubscribe4 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, this.LIZIZ);
        }
        this.LJ = true;
    }

    public final void LJI(InterfaceC1638720sdX interfaceC1638720sdX) {
        long jLongValue;
        IBattleMessageSetting battleSetting;
        if (interfaceC1638720sdX instanceof ILinkMicBattleMessageBridge) {
            ILinkMicBattleMessage iLinkMicBattleMessage = (ILinkMicBattleMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleMessage.class);
            IBattleMessageSetting battleSetting2 = iLinkMicBattleMessage.getBattleSetting();
            if (battleSetting2 != null) {
                long battleId = battleSetting2.getBattleId();
                long startTimeMs = battleSetting2.getStartTimeMs();
                long duration = battleSetting2.getDuration();
                if (startTimeMs > 0 && duration > 0) {
                    AbstractC21034217Cv state = this.LIZ.getState();
                    if ((state instanceof C17D3) && startTimeMs < ((C17D3) state).LIZJ.LIZIZ) {
                        return;
                    }
                    LJIIIIZZ(new C21032817Ch(new C17CC(new C17CU(battleId, startTimeMs, (int) duration, battleSetting2, iLinkMicBattleMessage.getSkinConfig(), iLinkMicBattleMessage.getSkinType()), iLinkMicBattleMessage)));
                    return;
                }
                return;
            }
            return;
        }
        if (interfaceC1638720sdX instanceof ILinkMicBattleFinishMessageBridge) {
            ILinkMicBattleFinishMessage iLinkMicBattleFinishMessage = (ILinkMicBattleFinishMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleFinishMessage.class);
            AbstractC21034217Cv state2 = this.LIZ.getState();
            if (!(state2 instanceof C17D3) || (battleSetting = iLinkMicBattleFinishMessage.getBattleSetting()) == null) {
                return;
            }
            if (((C17D3) state2).LIZJ.LIZ != battleSetting.getBattleId()) {
                return;
            }
            this.LIZ.LIZLLL();
            int endReason = iLinkMicBattleFinishMessage.getEndReason();
            if (endReason != 0) {
                if (endReason != 4 && endReason != 16) {
                    if (endReason != 6) {
                        if (endReason != 7) {
                            return;
                        }
                        LJII(iLinkMicBattleFinishMessage);
                        return;
                    }
                    RxUtilKt.LIZIZ(Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, iLinkMicBattleFinishMessage, 92), 866)), this.LIZIZ);
                    return;
                }
                LJIIIIZZ(new C17DH(LJ()));
                return;
            }
            IBattleMessageSetting battleSetting3 = iLinkMicBattleFinishMessage.getBattleSetting();
            if (battleSetting3 != null && C20892816iZ.LIZLLL(battleSetting3)) {
                LJIIIIZZ(new C17DE(LJ()));
                return;
            }
            IBattleMessageSetting battleSetting4 = iLinkMicBattleFinishMessage.getBattleSetting();
            if (battleSetting4 == null) {
                return;
            }
            LJIIIIZZ(new C21032917Ci(new C17CB(LIZ(battleSetting4, iLinkMicBattleFinishMessage.getSkinConfig(), iLinkMicBattleFinishMessage.getSkinType()), iLinkMicBattleFinishMessage)));
            return;
        }
        if (!(interfaceC1638720sdX instanceof IProfitInteractionScoreMessageBridge)) {
            return;
        }
        IProfitInteractionScoreMessage iProfitInteractionScoreMessage = (IProfitInteractionScoreMessage) ((FlexModel) interfaceC1638720sdX).castTo(IProfitInteractionScoreMessage.class);
        Long l = this.LJIIIIZZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (iProfitInteractionScoreMessage.getLinkStartTime() - jLongValue < 0) {
            return;
        }
        this.LJIIIIZZ = Long.valueOf(iProfitInteractionScoreMessage.getLinkStartTime());
        if (!(this.LIZ.getState() instanceof C17D1)) {
            return;
        }
        this.LIZ.LIZJ(iProfitInteractionScoreMessage.getLinkStartTime());
    }

    public final void LIZJ(IRoom iRoom, C17E9 c17e9) {
        long channelId;
        String strLIZJ;
        Disposable disposableSubscribe;
        IRoomLinkInfo linkMicInfo = ((IRoomLinkExt) iRoom.castTo(IRoomLinkExt.class)).getLinkMicInfo();
        if (linkMicInfo != null) {
            channelId = linkMicInfo.getChannelId();
        } else {
            channelId = 0;
        }
        InterfaceC20981816wv interfaceC20981816wv = (InterfaceC20981816wv) this.LJIIIZ.getValue();
        if (interfaceC20981816wv != null) {
            if (C20901916k2.LJIIZILJ() != null) {
                strLIZJ = C20915516mE.LIZJ(PkDoubleAudienceDataContext.BattleStatsFromType.Feed.ordinal());
            } else {
                strLIZJ = null;
            }
            Observable observableLJIJ = interfaceC20981816wv.LJIJ(channelId, 2L, 1, true, strLIZJ, iRoom.getRoomId(), C1639270seQ.LIZ(iRoom.getOwner()));
            if (observableLJIJ != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable observableCompose = observableLJIJ.compose(new C945080aal());
                if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c17e9, 509), 871), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c17e9, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 872))) != null) {
                    this.LIZIZ.add(disposableSubscribe);
                }
            }
        }
    }

    public static C17BP LIZ(InterfaceC20910516lQ interfaceC20910516lQ, IBattleSkinConfig iBattleSkinConfig, int i) {
        long jLIZ;
        long jCurrentTimeMillis;
        if (interfaceC20910516lQ.getPunishDuration() != 0) {
            jLIZ = interfaceC20910516lQ.getPunishDuration();
        } else {
            jLIZ = C20892816iZ.LIZ(interfaceC20910516lQ);
        }
        if (interfaceC20910516lQ.getPunishStartTimeMs() != 0) {
            jCurrentTimeMillis = interfaceC20910516lQ.getPunishStartTimeMs();
        } else if (interfaceC20910516lQ.getStartTimeMs() != 0) {
            jCurrentTimeMillis = interfaceC20910516lQ.getStartTimeMs() + (interfaceC20910516lQ.getDuration() * 1000);
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return new C17BP(jCurrentTimeMillis, (int) jLIZ, interfaceC20910516lQ, iBattleSkinConfig, i);
    }
}
