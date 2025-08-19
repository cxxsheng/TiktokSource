package X;

import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0263, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0263 {
    public static final boolean LIZ(String str) {
        if (StringsKt__StringsJVMKt.startsWith(str, "http", true) || StringsKt__StringsJVMKt.startsWith(str, "https", true) || StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
            return true;
        }
        return false;
    }
}
