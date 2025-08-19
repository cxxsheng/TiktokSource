package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sBK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621230sBK {
    public static final /* synthetic */ C1621230sBK LIZ = new C1621230sBK();

    public static InterfaceC1621240sBL LIZ(Function0 provider, Function1 function1) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        InterfaceC1621240sBL interfaceC1621240sBL = (InterfaceC1621240sBL) provider.invoke();
        if (function1 != null) {
            function1.invoke(interfaceC1621240sBL);
        }
        return interfaceC1621240sBL;
    }
}
