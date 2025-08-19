package X;

import Y.AConsumerS119S0100000_32;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sFB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623620sFB extends C1623630sFC<AbstractC1625090sHY> {
    public Disposable LIZJ;

    public final void LIZ() {
        Disposable disposable = this.LIZJ;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1623620sFB(AbstractC1625090sHY msgWindow) {
        super(msgWindow);
        Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
    }

    public final void LIZIZ(long j, Function0 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        if (j <= 0) {
            Intrinsics.checkNotNull(Disposables.empty());
            return;
        }
        Disposable disposableSubscribe = Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, (C1623620sFB) task, (Function0<Unit>) 20), 60));
        this.LIZJ = disposableSubscribe;
        Intrinsics.checkNotNull(disposableSubscribe);
    }
}
