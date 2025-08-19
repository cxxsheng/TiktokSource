package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.minigame.MiniGameStartLiveViewModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0neV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447120neV extends AbstractC1446310ndC {
    public MiniGameStartLiveViewModel LIZ;
    public Disposable LIZIZ;

    @Override // X.AbstractC1446310ndC, X.InterfaceC1446410ndM
    public final void onInterceptFinish() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(C1446400ndL chain) {
        Disposable disposableSubscribe;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Intrinsics.checkNotNullParameter(chain, "chain");
        MiniGameStartLiveViewModel miniGameStartLiveViewModel = this.LIZ;
        if (miniGameStartLiveViewModel != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) miniGameStartLiveViewModel.r.LIZ(miniGameStartLiveViewModel, MiniGameStartLiveViewModel.v[8])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, chain, 18), 100));
        } else {
            disposableSubscribe = null;
        }
        this.LIZIZ = disposableSubscribe;
        MiniGameStartLiveViewModel miniGameStartLiveViewModel2 = this.LIZ;
        if (miniGameStartLiveViewModel2 != null) {
            miniGameStartLiveViewModel2.il1();
        }
    }
}
