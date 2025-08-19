package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797320wlL {
    public static int LIZ(InterfaceC1797330wlM interfaceC1797330wlM, InterfaceC1797330wlM other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (interfaceC1797330wlM.getPriority() != other.getPriority()) {
            return other.getPriority() - interfaceC1797330wlM.getPriority();
        }
        return (int) (interfaceC1797330wlM.getTimestamp() - other.getTimestamp());
    }
}
