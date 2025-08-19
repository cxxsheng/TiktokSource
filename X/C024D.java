package X;

import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.024D, reason: invalid class name */
/* loaded from: classes.dex */
public final class C024D<T> implements ObservableOnSubscribe {
    public static final C024D<T> LIZ = new C024D<>();

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Unit> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.onNext(Unit.INSTANCE);
    }
}
