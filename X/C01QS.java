package X;

import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01QS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QS {
    public static Map<String, String> LIZ;
    public static Map<String, Set<String>> LIZIZ;

    public static String LIZ(String str) {
        String str2 = (String) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"@"}, false, 0, 6, (Object) null).get(0);
        Map<String, String> map = LIZ;
        if (map == null) {
            Intrinsics.throwNpe();
        }
        String str3 = map.get(str2);
        if (str3 == null) {
            return null;
        }
        return StringsKt__StringsJVMKt.replace$default(str, str2, str3, false, 4, (Object) null);
    }
}
