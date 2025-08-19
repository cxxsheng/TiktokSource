package X;

import Y.AConsumerS135S0100000_48;
import Y.AOSubscribeS783S0100000_48;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Clr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244201Clr {
    public C2244211Cls LIZ;
    public Disposable LIZIZ;

    public final void LIZIZ(C2244171Clo onReceiveMsgListener, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(onReceiveMsgListener, "onReceiveMsgListener");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        Observable observableCreate = Observable.create(new AOSubscribeS783S0100000_48(this, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        this.LIZIZ = observableCreate.debounce(0L, timeUnit, Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(onReceiveMsgListener, 239), 37));
    }

    public final void LIZ(String msg, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C2244211Cls c2244211Cls = this.LIZ;
        if (c2244211Cls != null && !c2244211Cls.LIZ.isDisposed()) {
            c2244211Cls.LIZ.onNext(new C1759310vm2(msg, z, z2));
        }
    }
}
