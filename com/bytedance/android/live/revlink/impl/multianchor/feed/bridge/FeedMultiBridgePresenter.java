package com.bytedance.android.live.revlink.impl.multianchor.feed.bridge;

import X.C17D9;
import X.C17DA;
import X.C21031517Bu;
import X.C2481609hD;
import X.InterfaceC1638720sdX;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import android.text.TextUtils;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.link.model.IBattleEffectContainerMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicMessage;
import com.bytedance.android.livesdk.link.model.bridge.IBattleEffectContainerMessageBridget;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FeedMultiBridgePresenter {
    public final C21031517Bu LIZ;
    public boolean LIZIZ;
    public C17DA LIZJ;
    public boolean LIZLLL;
    public final CompositeDisposable LJ;
    public final AObjectS180S0100000_43 LJFF;

    public FeedMultiBridgePresenter(C21031517Bu scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = scope;
        this.LJ = new CompositeDisposable();
        this.LJFF = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 153);
    }

    public final void LIZ(C17D9 c17d9) {
        if (this.LIZLLL) {
            return;
        }
        C2481609hD.LIZIZ.getClass();
        Disposable disposableSubscribe = c17d9.LIZ(C2481609hD.LIZLLL).subscribe(new AConsumerS130S0100000_43((Function1) new FeedMultiBridgePresenter$doMessageListen$1(this), 913));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LJ);
        }
        Disposable disposableSubscribe2 = c17d9.LIZ(C2481609hD.LJIIJ).subscribe(new AConsumerS130S0100000_43((Function1) new FeedMultiBridgePresenter$doMessageListen$2(this), 914));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.LJ);
        }
        Disposable disposableSubscribe3 = c17d9.LIZ(C2481609hD.LJ).subscribe(new AConsumerS130S0100000_43((Function1) new FeedMultiBridgePresenter$doMessageListen$3(this), 915));
        if (disposableSubscribe3 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.LJ);
        }
        this.LIZLLL = true;
    }

    public final void LIZIZ(InterfaceC1638720sdX interfaceC1638720sdX) {
        C17DA c17da;
        C17DA c17da2;
        if (interfaceC1638720sdX instanceof ILinkMicMessageBridge) {
            ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) ((ILinkMicMessageBridge) interfaceC1638720sdX).castTo(ILinkMicMessage.class);
            if (((int) iLinkMicMessage.getType()) == 202 && (c17da2 = this.LIZJ) != null) {
                c17da2.LIZLLL(iLinkMicMessage);
                return;
            }
            return;
        }
        if (interfaceC1638720sdX instanceof IBattleEffectContainerMessageBridget) {
            IBattleEffectContainerMessage iBattleEffectContainerMessage = (IBattleEffectContainerMessage) ((FlexModel) interfaceC1638720sdX).castTo(IBattleEffectContainerMessage.class);
            if (TextUtils.isEmpty(iBattleEffectContainerMessage.getBattleEffectInfo()) || (c17da = this.LIZJ) == null) {
                return;
            }
            c17da.LIZ(iBattleEffectContainerMessage);
            return;
        }
        if (!(interfaceC1638720sdX instanceof ILinkMicBattleTeamTaskMessageBridge)) {
            return;
        }
        ILinkMicBattleTeamTaskMessage iLinkMicBattleTeamTaskMessage = (ILinkMicBattleTeamTaskMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleTeamTaskMessage.class);
        C17DA c17da3 = this.LIZJ;
        if (c17da3 == null) {
            return;
        }
        c17da3.LIZIZ(iLinkMicBattleTeamTaskMessage);
    }
}
