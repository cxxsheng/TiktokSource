package X;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q7U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541970q7U {
    public static String LIZ() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        return string;
    }
}
