package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ndp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446700ndp {
    public static final void LIZ(InterfaceC1447060neP interfaceC1447060neP, ArrayList tasks, Function0 function0) {
        Intrinsics.checkNotNullParameter(interfaceC1447060neP, "<this>");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        if (function0 == null || ((Boolean) function0.invoke()).booleanValue()) {
            tasks.add(interfaceC1447060neP);
        }
    }
}
