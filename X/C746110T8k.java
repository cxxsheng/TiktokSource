package X;

import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0T8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746110T8k {
    public static String LIZ(String str) {
        if (!StringUtilsKt.isNonNullOrEmpty(str) || str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "--", false, 2, (Object) null) || StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"--"}, false, 0, 6, (Object) null).size() != 2) {
            return str;
        }
        return (String) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"--"}, false, 0, 6, (Object) null).get(1);
    }
}
