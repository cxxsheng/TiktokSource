package X;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331610CsW {
    public static final C331610CsW LIZ = new C331610CsW();

    public static String LIZ() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
