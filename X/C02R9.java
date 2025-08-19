package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02R9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02R9 {
    public static Object LIZ(Object obj, String str) {
        String strSubstring;
        Object obj2;
        String input = str;
        Intrinsics.checkNotNullParameter(input, "input");
        if (StringsKt__StringsJVMKt.startsWith$default(input, "$", false, 2, null)) {
            input = input.substring(2);
            Intrinsics.checkNotNullExpressionValue(input, "substring(...)");
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) input, ".", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            strSubstring = "";
        } else {
            strSubstring = input.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        int i = iIndexOf$default + 1;
        String strSubstring2 = input.substring(i);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        if (obj instanceof Map) {
            if (strSubstring.length() == 0) {
                return ((Map) obj).get(input);
            }
            Map map = (Map) obj;
            if (map.containsKey(strSubstring)) {
                Object obj3 = map.get(strSubstring);
                if (obj3 == null) {
                    return null;
                }
                return LIZ(obj3, strSubstring2);
            }
        }
        if (obj instanceof String) {
            if (Intrinsics.areEqual(input, "length")) {
                return Integer.valueOf(((String) obj).length());
            }
            int i2 = Integer.parseInt(input);
            String str2 = (String) obj;
            if (i2 >= str2.length()) {
                return null;
            }
            return String.valueOf(str2.charAt(i2));
        }
        if (!(obj instanceof List)) {
            return null;
        }
        if (Intrinsics.areEqual(input, "length")) {
            return Integer.valueOf(((List) obj).size());
        }
        if (iIndexOf$default < 0) {
            List list = (List) obj;
            int i3 = Integer.parseInt(input);
            if (i3 >= list.size()) {
                return null;
            }
            return list.get(i3);
        }
        List list2 = (List) obj;
        int i4 = Integer.parseInt(strSubstring);
        if (i4 >= list2.size() || (obj2 = list2.get(i4)) == null) {
            return null;
        }
        String strSubstring3 = input.substring(i);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        return LIZ(obj2, strSubstring3);
    }
}
