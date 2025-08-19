package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.028C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028C {
    public static final Map<String, String> LIZ = new LinkedHashMap();

    public static String LIZ(String name) {
        String strSubstring;
        boolean z;
        Intrinsics.checkNotNullParameter(name, "name");
        int i = 0;
        if (StringsKt__StringsJVMKt.startsWith$default(name, "algo_", false, 2, null)) {
            return name;
        }
        String str = (String) ((LinkedHashMap) LIZ).get(name);
        if (str != null) {
            return str;
        }
        String str2 = ".model";
        if (StringsKt__StringsJVMKt.endsWith$default(name, ".model", false, 2, null)) {
            strSubstring = name.substring(0, name.length() - 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            z = true;
        } else {
            strSubstring = name;
            z = false;
        }
        StringBuilder sb = new StringBuilder();
        int length = strSubstring.length();
        while (i < length) {
            char cCharAt = strSubstring.charAt(i);
            i++;
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789_", cCharAt, 0, false, 6, (Object) null);
            if (iIndexOf$default != -1) {
                cCharAt = "CQTZKHGJYMUWPBDEVRASONFILXp4qvh1a053s98cti27ugkrnm6_yjfbxdewozl".charAt(iIndexOf$default);
            }
            sb.append(cCharAt);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("algo_");
        sb2.append((Object) sb);
        if (!z) {
            str2 = "";
        }
        sb2.append(str2);
        String strRelease = StringBuilderCache.release(sb2);
        LIZ.put(name, strRelease);
        return strRelease;
    }
}
