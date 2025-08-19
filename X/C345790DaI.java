package X;

import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0DaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345790DaI {
    public static String LIZ(Long l) {
        String strValueOf = "";
        if (l != null) {
            l.longValue();
            if (l.longValue() > 0) {
                strValueOf = String.valueOf(l.longValue() / 100);
                if (StringsKt__StringsKt.contains$default((CharSequence) strValueOf, '.', false, 2, (Object) null)) {
                    while (true) {
                        Character chLastOrNull = StringsKt___StringsKt.lastOrNull(strValueOf);
                        if (chLastOrNull == null || chLastOrNull.charValue() != '0') {
                            break;
                        }
                        strValueOf = StringsKt__StringsKt.removeRange((CharSequence) strValueOf, strValueOf.length() - 1, strValueOf.length()).toString();
                    }
                    Character chLastOrNull2 = StringsKt___StringsKt.lastOrNull(strValueOf);
                    if (chLastOrNull2 != null && chLastOrNull2.charValue() == '.') {
                        return StringsKt__StringsKt.removeRange((CharSequence) strValueOf, strValueOf.length() - 1, strValueOf.length()).toString();
                    }
                }
            }
        }
        return strValueOf;
    }
}
