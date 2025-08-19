package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* renamed from: X.0aip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950080aip {
    public static int LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        CharsKt.checkRadix(10);
        return Integer.parseInt(str, 10);
    }
}
