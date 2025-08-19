package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revlink.impl.multianchor.feed.machine.presenter.FeedMultiMachinePresenter$onStartMessageListen$1;
import com.bytedance.android.live.revlink.impl.multianchor.feed.machine.presenter.FeedMultiMachinePresenter$onStartMessageListen$2;
import com.bytedance.android.live.revlink.impl.multianchor.feed.machine.presenter.FeedMultiMachinePresenter$onStartMessageListen$3;
import com.bytedance.android.live.revlink.impl.multianchor.feed.machine.presenter.FeedMultiMachinePresenter$onStartMessageListen$4;
import com.bytedance.android.live.revlink.impl.multianchor.feed.machine.presenter.FeedMultiMachinePresenter$onStartMessageListen$5;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleEndPunishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge;
import com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17B1, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17B1 {
    public final C21031517Bu LIZ;
    public final C17CV LIZIZ;
    public final CompositeDisposable LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public boolean LJFF;
    public C21042017Fv LJI;
    public final MutableLiveData<List<IAnchorLinkUser>> LJII;
    public final List<IAnchorLinkUser> LJIIIIZZ;
    public final Lazy LJIIIZ;
    public Long LJIIJ;
    public InterfaceC21033517Co LJIIJJI;
    public final AObjectS180S0100000_43 LJIIL;
    public final AObjectS180S0100000_43 LJIILIIL;
    public final AObjectS332S0100000_43 LJIILJJIL;
    public final AObjectS332S0100000_43 LJIILL;
    public final AObjectS332S0100000_43 LJIILLIIL;
    public final AObjectS332S0100000_43 LJIIZILJ;

    public final C17E3 LIZLLL() {
        Long l = this.LJIIJ;
        C17D6 state = this.LIZIZ.getState();
        if (l != null) {
            return new C17E3(l.longValue(), true);
        }
        if (state instanceof C17D7) {
            C17E3 c17e3 = ((C17D7) state).LIZIZ;
            return new C17E3(c17e3.LIZ, c17e3.LIZIZ);
        }
        return new C17E3(C946800adX.LIZ(), false);
    }

    public final void LJFF(AbstractC21029917Be abstractC21029917Be) {
        if (abstractC21029917Be instanceof InterfaceC21036317Dq) {
            this.LJIIJ = null;
        }
        this.LIZIZ.LJ(abstractC21029917Be);
    }

    public static C21034617Cz LIZIZ(IBattleDataSetting iBattleDataSetting) {
        long jCurrentTimeMillis;
        long jLIZIZ = C20892816iZ.LIZIZ(iBattleDataSetting);
        if (iBattleDataSetting.getPunishStartTimeMs() != 0) {
            jCurrentTimeMillis = iBattleDataSetting.getPunishStartTimeMs();
        } else if (iBattleDataSetting.getStartTimeMs() != 0) {
            jCurrentTimeMillis = iBattleDataSetting.getStartTimeMs() + (iBattleDataSetting.getDuration() * 1000);
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return new C21034617Cz(jCurrentTimeMillis, (int) jLIZIZ, iBattleDataSetting);
    }

    public final void LIZ(final Function1<? super IAnchorLinkUserList, Unit> function1) {
        long id;
        Observable observableLJIJJ;
        Disposable disposableSubscribe;
        IRoom iRoom = this.LIZ.LIZJ;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        long j = this.LJ;
        if (id != 0 && j != 0) {
            C1758300vkP c1758300vkP = new C1758300vkP(id, j);
            if (this.LIZLLL) {
                long j2 = c1758300vkP.LIZ;
                long j3 = c1758300vkP.LIZIZ;
                InterfaceC21037217Dz interfaceC21037217Dz = new InterfaceC21037217Dz() { // from class: X.17Bt
                    @Override // X.InterfaceC21037217Dz
                    public final void onFailed() {
                        function1.invoke(null);
                    }

                    @Override // X.InterfaceC21037217Dz
                    public final void LIZ(IAnchorLinkUserList iAnchorLinkUserList) {
                        List<IAnchorLinkUser> linkUsers;
                        function1.invoke(iAnchorLinkUserList);
                        if (iAnchorLinkUserList != null && (linkUsers = iAnchorLinkUserList.getLinkUsers()) != null) {
                            this.LJII.setValue(linkUsers);
                        }
                    }
                };
                InterfaceC20981816wv interfaceC20981816wv = (InterfaceC20981816wv) this.LJIIIZ.getValue();
                if (interfaceC20981816wv != null && (observableLJIJJ = interfaceC20981816wv.LJIJJ(j3, 4L, 7, false, "multi_anchor_feed_view", j2)) != null) {
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    Observable observableCompose = observableLJIJJ.compose(new C945080aal());
                    if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(interfaceC21037217Dz, this, 17), 281), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(interfaceC21037217Dz, 122), 282))) != null) {
                        this.LIZJ.add(disposableSubscribe);
                    }
                }
            }
        }
    }

    public final void LIZJ(C17D9 c17d9) {
        if (this.LJFF) {
            return;
        }
        C2481609hD.LIZIZ.getClass();
        Disposable disposableSubscribe = c17d9.LIZ(C2481609hD.LIZJ).subscribe(new AConsumerS130S0100000_43((Function1) new FeedMultiMachinePresenter$onStartMessageListen$1(this), 276));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZJ);
        }
        Disposable disposableSubscribe2 = c17d9.LIZ(C2481609hD.LJFF).subscribe(new AConsumerS130S0100000_43((Function1) new FeedMultiMachinePresenter$onStartMessageListen$2(this), 277));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.LIZJ);
        }
        Disposable disposableSubscribe3 = c17d9.LIZ(C2481609hD.LJI).subscribe(new AConsumerS130S0100000_43((Function1) new FeedMultiMachinePresenter$onStartMessageListen$3(this), 278));
        if (disposableSubscribe3 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.LIZJ);
        }
        Disposable disposableSubscribe4 = c17d9.LIZ(C2481609hD.LJIIL).subscribe(new AConsumerS130S0100000_43((Function1) new FeedMultiMachinePresenter$onStartMessageListen$4(this), 279));
        if (disposableSubscribe4 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, this.LIZJ);
        }
        Disposable disposableSubscribe5 = c17d9.LIZ(C2481609hD.LJII).subscribe(new AConsumerS130S0100000_43((Function1) new FeedMultiMachinePresenter$onStartMessageListen$5(this), 280));
        if (disposableSubscribe5 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe5, this.LIZJ);
        }
        this.LJFF = true;
    }

    public final void LJ(InterfaceC1638720sdX interfaceC1638720sdX) {
        IBattleMessageSetting battleSetting;
        IBattleMessageSetting battleSetting2;
        if (interfaceC1638720sdX instanceof ILinkMicBattleMessageBridge) {
            final ILinkMicBattleMessage iLinkMicBattleMessage = (ILinkMicBattleMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleMessage.class);
            IBattleMessageSetting battleSetting3 = iLinkMicBattleMessage.getBattleSetting();
            if (battleSetting3 != null) {
                long battleId = battleSetting3.getBattleId();
                long startTimeMs = battleSetting3.getStartTimeMs();
                long duration = battleSetting3.getDuration();
                if (startTimeMs > 0 && duration > 0) {
                    C17D6 state = this.LIZIZ.getState();
                    if ((state instanceof C17D5) && startTimeMs < ((C17D5) state).LIZIZ.LIZIZ) {
                        return;
                    }
                    final C21033717Cq c21033717Cq = new C21033717Cq(battleId, startTimeMs, (int) duration, battleSetting3);
                    LJFF(new AbstractC21029917Be(c21033717Cq, iLinkMicBattleMessage) { // from class: X.17C5
                        public final C21033717Cq LIZIZ;
                        public final ILinkMicBattleMessage LIZJ;

                        public final C21033717Cq LIZLLL() {
                            return this.LIZIZ;
                        }

                        @Override // X.C17GB
                        public final C17D6 LIZ() {
                            return new C17D5(LIZLLL());
                        }

                        @Override // X.C17GB
                        public final C17DC LIZIZ() {
                            return new C21034417Cx(this.LIZJ, null, 2);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super("BattleOpen");
                            Intrinsics.checkNotNullParameter(c21033717Cq, "pkInfo");
                            Intrinsics.checkNotNullParameter(iLinkMicBattleMessage, "message");
                            this.LIZIZ = c21033717Cq;
                            this.LIZJ = iLinkMicBattleMessage;
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        if (interfaceC1638720sdX instanceof ILinkMicBattleFinishMessageBridge) {
            ILinkMicBattleFinishMessage iLinkMicBattleFinishMessage = (ILinkMicBattleFinishMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleFinishMessage.class);
            C17D6 state2 = this.LIZIZ.getState();
            if (!(state2 instanceof C17D5) || (battleSetting2 = iLinkMicBattleFinishMessage.getBattleSetting()) == null || ((C17D5) state2).LIZIZ.LIZ != battleSetting2.getBattleId()) {
                return;
            }
            this.LIZIZ.LIZLLL();
            int endReason = iLinkMicBattleFinishMessage.getEndReason();
            if (endReason != 0) {
                if (endReason != 13) {
                    if (endReason != 6 && endReason != 7) {
                        return;
                    }
                    LIZ(this.LJIIZILJ);
                    return;
                }
                LJFF(new C21035717Dk(LIZLLL()));
                return;
            }
            LIZ(this.LJIILLIIL);
            return;
        }
        if (interfaceC1638720sdX instanceof ILinkerMessageBridge) {
            if (((int) ((ILinkerMessageBridge) ((ILinkerMessageBridge) interfaceC1638720sdX).castTo(ILinkerMessage.class)).getType()) != 7) {
                return;
            }
            C17D6 state3 = this.LIZIZ.getState();
            if (!(state3 instanceof C17D5) && !(state3 instanceof C17D4)) {
                return;
            }
            LJFF(new C21035817Dl(LIZLLL()));
            return;
        }
        if (interfaceC1638720sdX instanceof IProfitInteractionScoreMessageBridge) {
            IProfitInteractionScoreMessage iProfitInteractionScoreMessage = (IProfitInteractionScoreMessage) ((FlexModel) interfaceC1638720sdX).castTo(IProfitInteractionScoreMessage.class);
            C17D6 state4 = this.LIZIZ.getState();
            long linkStartTime = iProfitInteractionScoreMessage.getLinkStartTime();
            InterfaceC21033517Co interfaceC21033517Co = this.LJIIJJI;
            if (interfaceC21033517Co != null) {
                interfaceC21033517Co.LJFF(iProfitInteractionScoreMessage.getAnchorInfoMap());
            }
            if (state4 instanceof C17D7) {
                C17E3 c17e3 = ((C17D7) state4).LIZIZ;
                if (c17e3.LIZIZ && linkStartTime < c17e3.LIZ) {
                    return;
                }
                this.LIZIZ.LIZJ(linkStartTime);
                InterfaceC21033517Co interfaceC21033517Co2 = this.LJIIJJI;
                if (interfaceC21033517Co2 == null) {
                    return;
                }
                interfaceC21033517Co2.LJ(linkStartTime);
                return;
            }
            if (!(state4 instanceof C21034817Db)) {
                return;
            }
            this.LJIIJ = Long.valueOf(linkStartTime);
            InterfaceC21033517Co interfaceC21033517Co3 = this.LJIIJJI;
            if (interfaceC21033517Co3 == null) {
                return;
            }
            interfaceC21033517Co3.LJ(linkStartTime);
            return;
        }
        if (!(interfaceC1638720sdX instanceof ILinkMicBattleEndPunishMessage)) {
            return;
        }
        ILinkMicBattleEndPunishMessage iLinkMicBattleEndPunishMessage = (ILinkMicBattleEndPunishMessage) interfaceC1638720sdX;
        C17D6 state5 = this.LIZIZ.getState();
        if (!(state5 instanceof C17D4) || (battleSetting = iLinkMicBattleEndPunishMessage.getBattleSetting()) == null || ((C17D4) state5).LIZIZ.LIZJ.getBattleId() != battleSetting.getBattleId()) {
            return;
        }
        LJFF(new C21035717Dk(LIZLLL()));
    }

    public C17B1(C21031517Bu scope, C17BJ machine) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(machine, "machine");
        this.LIZ = scope;
        this.LIZIZ = machine;
        this.LIZJ = new CompositeDisposable();
        this.LJII = new MutableLiveData<>();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(142));
        this.LJIIL = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 51);
        this.LJIILIIL = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 52);
        this.LJIILJJIL = new AObjectS332S0100000_43(this, 118);
        this.LJIILL = new AObjectS332S0100000_43(this, 119);
        this.LJIILLIIL = new AObjectS332S0100000_43(this, 120);
        this.LJIIZILJ = new AObjectS332S0100000_43(this, BuildConfig.VERSION_CODE);
    }
}
