package X;

import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0S6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720120S6l {
    public static final boolean LIZ(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null);
    }
}
