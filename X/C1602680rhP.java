package X;

import Y.AActionS415S0200000_32;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602680rhP {
    public static final <T extends InterfaceC1591640rPb> Disposable LIZ(InterfaceC1602720rhT<T> interfaceC1602720rhT, InterfaceC1602710rhS<T> listener) {
        Intrinsics.checkNotNullParameter(interfaceC1602720rhT, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        interfaceC1602720rhT.LIZIZ(listener);
        Disposable disposableLIZ = Disposables.LIZ(new AActionS415S0200000_32(interfaceC1602720rhT, listener, 0));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }
}
