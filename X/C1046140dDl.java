package X;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046140dDl {
    public static final <T> void LIZ(Single<T> single, final InterfaceC1046060dDd responseListener) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        single.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<T>() { // from class: X.0dDe
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                responseListener.onSuccess(e);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(T resp) {
                Intrinsics.checkNotNullParameter(resp, "resp");
                responseListener.onSuccess(resp);
            }
        });
    }
}
