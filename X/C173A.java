package X;

import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revlink.impl.multianchor.network.MultiAnchorPkPanelIMWatcher$attach$1;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.173A, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C173A {
    public IBattleConfigSetting LIZ;
    public final CompositeDisposable LIZIZ = new CompositeDisposable();
    public InterfaceC1095700eVh LIZJ;
    public InterfaceC1641580si9 LIZLLL;

    public final void LIZ(C210108173v listener) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1641580si9 interfaceC1641580si9 = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.LIZLLL = interfaceC1641580si9;
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1641580si9.i91(C2481609hD.LIZJ, false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new MultiAnchorPkPanelIMWatcher$attach$1(this), 766))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.LIZIZ);
            }
        }
    }
}
