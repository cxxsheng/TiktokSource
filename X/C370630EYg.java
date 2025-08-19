package X;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0EYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370630EYg {
    public static final List<Character> LIZ = CollectionsKt__CollectionsKt.mutableListOf(':', (char) 65306);

    @JvmStatic
    public static final String LIZ(String str) {
        if (str.length() == 0) {
            return str;
        }
        Iterator<T> it = LIZ.iterator();
        while (it.hasNext()) {
            char cCharValue = ((Character) it.next()).charValue();
            String string = StringsKt__StringsKt.trimEnd((CharSequence) str).toString();
            if (StringsKt__StringsKt.endsWith$default((CharSequence) string, cCharValue, false, 2, (Object) null)) {
                int i = 0;
                for (int i2 = 0; i2 < string.length(); i2++) {
                    if (string.charAt(i2) == cCharValue) {
                        i++;
                    }
                }
                if (i == 1) {
                    return StringsKt__StringsKt.removeSuffix(string, (CharSequence) String.valueOf(cCharValue));
                }
            }
        }
        return str;
    }
}
