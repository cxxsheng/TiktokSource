package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02jD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C710402jD {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        int i;
        boolean z;
        if (str != null && str.length() != 0 && (!StringsKt__StringsKt.isBlank(str))) {
            int length = str.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else {
                    if (!z) {
                        break;
                    }
                    length--;
                }
            }
            String string = str.subSequence(i2, length + 1).toString();
            if (StringsKt__StringsJVMKt.startsWith$default(string, "{", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(string, "}", false, 2, null)) {
                return true;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(string, "[", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(string, "]", false, 2, null)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
