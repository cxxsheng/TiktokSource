package X;

import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPT, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PPT<T> implements SingleOnSubscribe {
    public final /* synthetic */ Function0<Unit> LIZ;

    public C0PPT(Function0<Unit> function0) {
        this.LIZ = function0;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<Object> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this.LIZ.invoke();
    }
}
