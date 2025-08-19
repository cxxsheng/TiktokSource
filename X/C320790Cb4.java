package X;

import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Cb4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320790Cb4 {
    public static int LIZ(String str) {
        String str2;
        Integer intOrNull;
        if (str != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null))) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
            return intOrNull.intValue();
        }
        return 0;
    }
}
