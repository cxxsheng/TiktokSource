package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jBJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275260jBJ implements InterfaceC1275300jBN<Number> {
    public static final C1275260jBJ LIZ = new C1275260jBJ();

    @Override // X.InterfaceC1275300jBN
    public final boolean LIZ(Number number, Number number2) {
        Number expectState = number;
        Number terminalState = number2;
        Intrinsics.checkNotNullParameter(expectState, "expectState");
        Intrinsics.checkNotNullParameter(terminalState, "terminalState");
        if (terminalState.longValue() > expectState.longValue()) {
            return true;
        }
        return false;
    }
}
