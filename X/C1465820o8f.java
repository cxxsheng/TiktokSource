package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcastgame.opengame.test.OpenPlatformPerformancePanel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* renamed from: X.0o8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465820o8f implements InterfaceC1464810o72 {
    public OpenPlatformPerformancePanel LIZ;
    public WeakReference<Context> LIZIZ;
    public WeakReference<ViewGroup> LIZJ;
    public final CompositeDisposable LIZLLL = new CompositeDisposable();

    @Override // X.InterfaceC1464810o72
    public final void release() {
        OpenPlatformPerformancePanel openPlatformPerformancePanel = this.LIZ;
        if (openPlatformPerformancePanel != null) {
            Disposable disposable = openPlatformPerformancePanel.b;
            if (disposable != null) {
                disposable.dispose();
            }
            openPlatformPerformancePanel.b = null;
            openPlatformPerformancePanel.a.LIZIZ();
        }
        this.LIZLLL.clear();
    }

    public final void LIZ(Context context, ViewGroup viewGroup) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        this.LIZIZ = new WeakReference<>(context);
        this.LIZJ = new WeakReference<>(viewGroup);
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1162204ZtOl1 = c1462970o44LIZ.ol1()) != null && (observableOnValueChanged = interfaceC1162204ZtOl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 652), 296), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(68), 296))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZLLL);
        }
    }
}
