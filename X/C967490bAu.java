package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967490bAu {
    public static final C967490bAu LIZ = new C967490bAu();

    public static String LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || !StringsKt__StringsJVMKt.startsWith$default(str, "a", false, 2, null)) {
            return "";
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) listSplit$default.get(0));
        sb.append(".");
        sb.append((String) listSplit$default.get(1));
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(String str) {
        String strRelease = str;
        if (strRelease != null) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strRelease, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() > 4) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) listSplit$default.get(0));
                sb.append(".");
                sb.append((String) listSplit$default.get(1));
                sb.append(".");
                sb.append((String) listSplit$default.get(2));
                sb.append(".");
                sb.append((String) listSplit$default.get(3));
                strRelease = StringBuilderCache.release(sb);
                if (strRelease == null) {
                    return "";
                }
            }
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) strRelease, new String[]{"_i"}, false, 0, 6, (Object) null);
            if (true ^ listSplit$default2.isEmpty()) {
                return (String) listSplit$default2.get(0);
            }
            return strRelease;
        }
        return "";
    }
}
