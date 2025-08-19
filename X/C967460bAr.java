package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967460bAr {
    public static String LIZ(String str) {
        List listSplit$default;
        String str2;
        if (str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null)) == null || (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 2)) == null) {
            return "";
        }
        return str2;
    }
}
