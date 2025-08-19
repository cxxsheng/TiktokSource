package X;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* renamed from: X.0uGO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701250uGO {
    public static final long LIZIZ(IntCompanionObject intCompanionObject, int i) {
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        return i;
    }

    public static int LIZ(IntCompanionObject intCompanionObject, String str) {
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "str");
        CharsKt.checkRadix(10);
        return Integer.parseInt(str, 10);
    }
}
