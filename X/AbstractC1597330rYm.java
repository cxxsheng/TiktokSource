package X;

import Y.AConsumerS119S0100000_32;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1597330rYm implements InterfaceC1594150rTe {
    public InterfaceC1594180rTh LIZ;
    public C2489709iW LIZIZ;
    public final CompositeDisposable LIZJ = new CompositeDisposable();

    public abstract void LIZJ();

    @Override // X.InterfaceC1594150rTe
    public final void LIZIZ(InterfaceC1594180rTh callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    @Override // X.InterfaceC1594150rTe
    public final void LIZ(C2489709iW triggerInfo) {
        Intrinsics.checkNotNullParameter(triggerInfo, "triggerInfo");
        this.LIZIZ = triggerInfo;
        LIZJ();
    }

    public final void LIZLLL(Class event, Function1 onEvent) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(event).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS903S0100000_19(onEvent, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 47), 265));
        DisposableKt.bind(disposableSubscribe, this.LIZJ);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "also(...)");
    }
}
