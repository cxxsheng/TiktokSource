package X;

import Y.AObjectS484S0100000_1;
import androidx.lifecycle.LifecycleOwner;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03WC, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WC {
    public static final void LIZ(Disposable disposable, CompositeDisposable compositeDisposable) {
        if (disposable != null && compositeDisposable != null) {
            compositeDisposable.add(disposable);
        }
    }

    public static final void LIZIZ(Disposable disposable, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        if (lifecycleOwner == null) {
            return;
        }
        C03V8 c03v8 = new C03V8(lifecycleOwner);
        c03v8.b = new AObjectS484S0100000_1(disposable, 5);
        lifecycleOwner.getLifecycle().addObserver(c03v8);
    }
}
