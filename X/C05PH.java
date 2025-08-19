package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05PH, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05PH<T> implements Observer<T>, SingleObserver<T> {
    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t2) {
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }
}
