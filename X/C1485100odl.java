package X;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0odl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485100odl {
    public static Observable LIZ(AbstractC1633080sUR abstractC1633080sUR) {
        Observable<T> observableObserveOn = abstractC1633080sUR.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
