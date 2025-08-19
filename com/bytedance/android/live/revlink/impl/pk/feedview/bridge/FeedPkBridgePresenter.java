package com.bytedance.android.live.revlink.impl.pk.feedview.bridge;

import X.C17D9;
import X.C20467914wE;
import X.C20875116fi;
import X.C2481609hD;
import X.InterfaceC1638720sdX;
import X.InterfaceC21033917Cs;
import Y.AConsumerS130S0100000_43;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.link.model.IBattleEffectContainerMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicMessage;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreAnchorInfo;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage;
import com.bytedance.android.livesdk.link.model.bridge.IBattleEffectContainerMessageBridget;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FeedPkBridgePresenter {
    public boolean LIZ;
    public InterfaceC21033917Cs LIZIZ;
    public C17D9 LIZJ;
    public boolean LJ;
    public IRoom LJFF;
    public int LJI;
    public Disposable LJIIIIZZ;
    public Map<String, ? extends IProfitInteractionScoreAnchorInfo> LJIIJ;
    public Disposable LJIILIIL;
    public final CompositeDisposable LIZLLL = new CompositeDisposable();
    public boolean LJII = true;
    public boolean LJIIIZ = true;
    public final MutableLiveData<String> LJIIJJI = new MutableLiveData<>();
    public final MutableLiveData<String> LJIIL = new MutableLiveData<>();

    public final void LIZJ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LJIIIZ = true;
        Disposable disposable = this.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJIILIIL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void LIZ(C17D9 c17d9) {
        if (this.LJ) {
            return;
        }
        C2481609hD.LIZIZ.getClass();
        Disposable disposableSubscribe = c17d9.LIZ(C2481609hD.LIZLLL).subscribe(new AConsumerS130S0100000_43((Function1) new FeedPkBridgePresenter$doMessageListen$1(this), 667));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZLLL);
        }
        Disposable disposableSubscribe2 = c17d9.LIZ(C2481609hD.LJ).subscribe(new AConsumerS130S0100000_43((Function1) new FeedPkBridgePresenter$doMessageListen$2(this), 668));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.LIZLLL);
        }
        Disposable disposableSubscribe3 = c17d9.LIZ(C2481609hD.LJIIJ).subscribe(new AConsumerS130S0100000_43((Function1) new FeedPkBridgePresenter$doMessageListen$3(this), 669));
        if (disposableSubscribe3 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.LIZLLL);
        }
        Disposable disposableSubscribe4 = c17d9.LIZ(C2481609hD.LJIIIZ).subscribe(new AConsumerS130S0100000_43((Function1) new FeedPkBridgePresenter$doMessageListen$4(this), 670));
        if (disposableSubscribe4 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, this.LIZLLL);
        }
        this.LJ = true;
    }

    public final void LIZIZ(InterfaceC1638720sdX interfaceC1638720sdX) {
        InterfaceC21033917Cs interfaceC21033917Cs;
        boolean zLIZ;
        InterfaceC21033917Cs interfaceC21033917Cs2;
        InterfaceC21033917Cs interfaceC21033917Cs3;
        if (interfaceC1638720sdX instanceof ILinkMicMessageBridge) {
            ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) ((ILinkMicMessageBridge) interfaceC1638720sdX).castTo(ILinkMicMessage.class);
            if (((int) iLinkMicMessage.getType()) == 202 && (interfaceC21033917Cs3 = this.LIZIZ) != null) {
                interfaceC21033917Cs3.LIZLLL(iLinkMicMessage);
                return;
            }
            return;
        }
        if (interfaceC1638720sdX instanceof ILinkMicBattleTeamTaskMessageBridge) {
            ILinkMicBattleTeamTaskMessage iLinkMicBattleTeamTaskMessage = (ILinkMicBattleTeamTaskMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleTeamTaskMessage.class);
            InterfaceC21033917Cs interfaceC21033917Cs4 = this.LIZIZ;
            if (interfaceC21033917Cs4 == null) {
                return;
            }
            interfaceC21033917Cs4.LIZIZ(iLinkMicBattleTeamTaskMessage);
            return;
        }
        if (interfaceC1638720sdX instanceof IProfitInteractionScoreMessageBridge) {
            IProfitInteractionScoreMessage iProfitInteractionScoreMessage = (IProfitInteractionScoreMessage) ((FlexModel) interfaceC1638720sdX).castTo(IProfitInteractionScoreMessage.class);
            int scoreUpdateType = iProfitInteractionScoreMessage.getScoreUpdateType();
            this.LJI = scoreUpdateType;
            boolean z = true;
            if (!this.LJIIIZ && scoreUpdateType != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scoreStatus_");
                sb.append(this.LJI);
                LIZJ(StringBuilderCache.release(sb));
            }
            IRoom iRoom = this.LJFF;
            if ((iRoom != null && iRoom.isLiveTypeAudio()) || !C20467914wE.LIZ.LIZ()) {
                zLIZ = false;
            } else {
                zLIZ = C20875116fi.LIZ(this.LJI);
            }
            if (zLIZ == this.LJII) {
                z = false;
            }
            this.LJII = zLIZ;
            if (this.LJIIIZ) {
                this.LJIIJ = iProfitInteractionScoreMessage.getAnchorInfoMap();
            }
            this.LJIIJJI.setValue(String.valueOf(iProfitInteractionScoreMessage.getLinkStartTime()));
            if ((!z && !this.LJIIIZ) || (interfaceC21033917Cs2 = this.LIZIZ) == null) {
                return;
            }
            interfaceC21033917Cs2.LJ();
            return;
        }
        if (!(interfaceC1638720sdX instanceof IBattleEffectContainerMessageBridget)) {
            return;
        }
        IBattleEffectContainerMessage iBattleEffectContainerMessage = (IBattleEffectContainerMessage) ((FlexModel) interfaceC1638720sdX).castTo(IBattleEffectContainerMessage.class);
        if (TextUtils.isEmpty(iBattleEffectContainerMessage.getBattleEffectInfo()) || (interfaceC21033917Cs = this.LIZIZ) == null) {
            return;
        }
        interfaceC21033917Cs.LIZ(iBattleEffectContainerMessage);
    }
}
