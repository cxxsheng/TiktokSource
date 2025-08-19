package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16pY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20936116pY implements InterfaceC20913916ly, InterfaceC20973716vc {
    public final String LIZ;
    public final InterfaceC20901616jz LIZIZ;
    public final CompositeDisposable LIZJ;
    public final NextLiveData<Boolean> LIZLLL;

    @Override // X.InterfaceC20973716vc
    public final void detach() {
        this.LIZJ.clear();
    }

    @Override // X.InterfaceC20913916ly
    public final int LJFF() {
        Boolean value = this.LIZLLL.getValue();
        if (Intrinsics.areEqual(value, Boolean.FALSE)) {
            int i = C20983716xE.LIZIZ;
            return 1;
        }
        if (Intrinsics.areEqual(value, Boolean.TRUE)) {
            int i2 = C20983716xE.LIZIZ;
            return 2;
        }
        int i3 = C20983716xE.LIZIZ;
        return 0;
    }

    @Override // X.InterfaceC20973716vc
    public final void LIZIZ() {
        Single<IBaseUser> singleQd1;
        Disposable disposableSubscribe;
        if (!Intrinsics.areEqual(this.LIZ, this.LIZIZ.LLZLL()) && (singleQd1 = ((C17PT) C658270Pl8.LIZ(C17PT.class)).Qd1(this.LIZ)) != null) {
            Scheduler schedulerIo = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
            Single<IBaseUser> singleSubscribeOn = singleQd1.subscribeOn(schedulerIo);
            if (singleSubscribeOn != null) {
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                Single<IBaseUser> singleObserveOn = singleSubscribeOn.observeOn(schedulerMainThread);
                if (singleObserveOn != null && (disposableSubscribe = singleObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 12), 32), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(8), 33))) != null) {
                    DisposableKt.bind(disposableSubscribe, this.LIZJ);
                }
            }
        }
    }

    public C20936116pY(String uid, InterfaceC20901616jz context) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = uid;
        this.LIZIZ = context;
        this.LIZJ = new CompositeDisposable();
        this.LIZLLL = new NextLiveData<>();
    }
}
