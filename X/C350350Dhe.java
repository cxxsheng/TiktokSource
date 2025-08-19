package X;

import Y.AConsumerS95S0100000_7;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS78S0110000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dhe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350350Dhe {
    public static Observable LIZ(Observable observable, InterfaceC337280D3z interfaceC337280D3z) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable observableDoOnNext = observable.doOnNext(new AConsumerS95S0100000_7((Function1) new ALambdaS78S0110000_7(interfaceC337280D3z, false, 2), 50));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }
}
