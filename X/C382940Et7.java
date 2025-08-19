package X;

import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* renamed from: X.0Et7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382940Et7<T> {
    public final Observable<T> LIZ;

    public final Flow<T> LIZ() {
        return C382950Et8.LIZ(this.LIZ);
    }

    public C382940Et7(Observable<T> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = from;
    }
}
