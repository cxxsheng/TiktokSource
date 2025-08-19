package X;

import Y.AConsumerS109S0100000_22;
import Y.AObjectS313S0100000_22;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZSE, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZSE {
    public static final <T> Disposable LIZ(InterfaceC1162204Zt<T> interfaceC1162204Zt, Function1<? super T, Unit> notify) {
        Intrinsics.checkNotNullParameter(interfaceC1162204Zt, "<this>");
        Intrinsics.checkNotNullParameter(notify, "notify");
        notify.invoke(interfaceC1162204Zt.getValue());
        Disposable disposableSubscribe = interfaceC1162204Zt.onValueChanged().subscribe(new AConsumerS109S0100000_22((Object) new AObjectS313S0100000_22(notify, 1), 10));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static final <T> Disposable LIZIZ(InterfaceC1162704Zy<T> interfaceC1162704Zy, Function1<? super T, Unit> notify) {
        Intrinsics.checkNotNullParameter(interfaceC1162704Zy, "<this>");
        Intrinsics.checkNotNullParameter(notify, "notify");
        notify.invoke(interfaceC1162704Zy.getValue());
        Disposable disposableSubscribe = interfaceC1162704Zy.onValueChanged().subscribe(new AConsumerS109S0100000_22((Object) new AObjectS313S0100000_22(notify, 0), 9));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
