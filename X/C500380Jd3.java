package X;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jd3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500380Jd3 {
    public static String LIZ() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        return string;
    }
}
