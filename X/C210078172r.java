package X;

import Y.AConsumerS128S0100000_41;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS132S0000000_41;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.172r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210078172r extends C06GX<InterfaceC210019170k> {
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        this.b.clear();
    }

    public final void LJJJJL(InterfaceC210019170k interfaceC210019170k) {
        super.attachView(interfaceC210019170k);
    }

    @Override // X.C06GX
    public final void attachView(InterfaceC1530705sE interfaceC1530705sE) {
        super.attachView(interfaceC1530705sE);
    }

    public final void LJJJJLI(String str, Function1<? super IBaseUser, Unit> onSuccess) {
        Single<R> map;
        Single singleSubscribeOn;
        Single singleObserveOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        C17PT c17pt = (C17PT) C658270Pl8.LIZ(C17PT.class);
        if (str == null) {
            str = "";
        }
        Single<C1430760nE7<IBaseUser, UserExtra>> singleLLILZ = c17pt.LLILZ(str);
        if (singleLLILZ != null && (map = singleLLILZ.map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(109), 69))) != 0 && (singleSubscribeOn = map.subscribeOn(Schedulers.io())) != null && (singleObserveOn = singleSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = singleObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43((Function1) onSuccess, 209), 433), new AConsumerS128S0100000_41((Object) new AObjectS132S0000000_41(6), 67))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.b);
        }
    }
}
