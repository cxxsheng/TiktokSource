package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C744850T3o {
    public static final int LIZ(InterfaceC744940T3x interfaceC744940T3x) {
        Intrinsics.checkNotNullParameter(interfaceC744940T3x, "<this>");
        if (!Intrinsics.areEqual(interfaceC744940T3x.Nq(), "beautyme")) {
            return 0;
        }
        Integer numVl = interfaceC744940T3x.Vl();
        if (numVl != null && numVl.intValue() == 1) {
            return 1;
        }
        return 2;
    }
}
