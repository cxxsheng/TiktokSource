package X;

import Y.AFunctionS464S0100000_32;
import com.bytedance.android.live.room.api.messagewindow.state.MsgWindowState;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sGU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624430sGU<T, R> {
    public final MsgWindowState<T> LIZ;
    public final Function1<T, R> LIZIZ;

    public final Observable<R> LIZ() {
        Observable<R> map = this.LIZ.LIZ().map(new AFunctionS464S0100000_32((Function1) this.LIZIZ, 56));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1624430sGU(MsgWindowState<T> original, Function1<? super T, ? extends R> transformer) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.LIZ = original;
        this.LIZIZ = transformer;
    }
}
