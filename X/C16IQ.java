package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.16IQ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16IQ {
    public static boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!StringsKt__StringsJVMKt.startsWith$default(key, "$q$", false, 2, null) || key.length() <= 3) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!StringsKt__StringsJVMKt.startsWith$default(key, "mergekey_", false, 2, null) || key.length() <= 9) {
            return false;
        }
        return true;
    }
}
