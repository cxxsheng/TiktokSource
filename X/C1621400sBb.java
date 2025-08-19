package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sBb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621400sBb {
    public static final /* synthetic */ C1621400sBb LIZ = new C1621400sBb();

    public static InterfaceC1621410sBc LIZ(Function0 provider, Function1 function1) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        InterfaceC1621410sBc interfaceC1621410sBc = (InterfaceC1621410sBc) provider.invoke();
        if (function1 != null) {
            function1.invoke(interfaceC1621410sBc);
        }
        return interfaceC1621410sBc;
    }
}
