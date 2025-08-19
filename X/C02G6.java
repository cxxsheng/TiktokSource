package X;

import android.text.TextUtils;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02G6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02G6 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (!TextUtils.isEmpty(str) && str != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "://", false, 2, (Object) null)) {
                return "url";
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "[", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str, "]", false, 2, null)) {
                if (StringsKt__StringsJVMKt.startsWith$default(str, "{", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str, "}", false, 2, null)) {
                    return "json";
                }
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if ('0' > cCharAt || '9' < cCharAt || i > 32) {
                        return "str";
                    }
                }
                return "integer";
            }
            return "json";
        }
        return "str";
    }
}
