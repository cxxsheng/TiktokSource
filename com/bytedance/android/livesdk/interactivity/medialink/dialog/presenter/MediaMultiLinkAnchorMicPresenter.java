package com.bytedance.android.livesdk.interactivity.medialink.dialog.presenter;

import X.C06GX;
import X.C1463590o54;
import X.InterfaceC1448760nh9;
import X.InterfaceC1530705sE;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MediaMultiLinkAnchorMicPresenter extends C06GX<InterfaceC1448760nh9> {
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        this.b.clear();
    }

    public final void LJJJJL(InterfaceC1448760nh9 interfaceC1448760nh9) {
        super.attachView(interfaceC1448760nh9);
    }

    @Override // X.C06GX
    public final void attachView(InterfaceC1530705sE interfaceC1530705sE) {
        super.attachView(interfaceC1530705sE);
    }

    public final void LJJJJLI(String uid, Function1<? super IUser, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        RxUtilKt.LIZIZ(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().LLILZ(uid).map(new AFunctionS463S0100000_30((Function1) AFLambdaS357S0000000_5.get$arr$(60), 44)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(onSuccess, (Function1<? super C1463590o54, Unit>) 1129), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), new AConsumerS117S0100000_30((Function1) AFLambdaS356S0000000_4.get$arr$(92), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)), this.b);
    }
}
