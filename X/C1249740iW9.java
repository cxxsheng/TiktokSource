package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249740iW9 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean LIZ(String value, String str, String str2) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1485074773:
                    if (str2.equals("not_equals") && !Intrinsics.areEqual(str, value)) {
                        return true;
                    }
                    break;
                case -1295482945:
                    if (str2.equals("equals")) {
                        return Intrinsics.areEqual(str, value);
                    }
                    break;
                case -1082075331:
                    if (str2.equals("not_starts")) {
                        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, value, false, 2, null)) {
                            return false;
                        }
                        return true;
                    }
                    break;
                case -892483503:
                    if (str2.equals("starts") && str != null && StringsKt__StringsJVMKt.startsWith$default(str, value, false, 2, null)) {
                        return true;
                    }
                    break;
                case -567445985:
                    if (str2.equals("contains") && str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) value, false, 2, (Object) null)) {
                        return true;
                    }
                    break;
                case 3117816:
                    if (str2.equals("ends") && str != null && StringsKt__StringsJVMKt.endsWith$default(str, value, false, 2, null)) {
                        return true;
                    }
                    break;
                case 108392519:
                    if (str2.equals("regex") && str != null) {
                        return new Regex(value).matches(str);
                    }
                    break;
                case 1576103140:
                    if (str2.equals("not_ends")) {
                        if (str != null && StringsKt__StringsJVMKt.endsWith$default(str, value, false, 2, null)) {
                            return false;
                        }
                        return true;
                    }
                    break;
                case 1626297307:
                    if (str2.equals("not_regex")) {
                        if (str != null) {
                            return new Regex(value).matches(str);
                        }
                        return true;
                    }
                    break;
                case 1918401035:
                    if (str2.equals("not_contains")) {
                        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) value, false, 2, (Object) null)) {
                            return false;
                        }
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
