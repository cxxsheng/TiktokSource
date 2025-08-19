package X;

import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Ffc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400050Ffc {
    public static final Integer LIZ(String str) {
        Integer intOrNull;
        if (str == null || str.length() == 0 || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() < 0) {
            return null;
        }
        return intOrNull;
    }
}
