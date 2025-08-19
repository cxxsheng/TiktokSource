package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.plugin.Plugin;
import java.util.Iterator;

/* renamed from: X.0Hs7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458760Hs7 {
    public static boolean LIZ;

    public static boolean LIZ(String str, String str2) {
        if (LIZ) {
            int length = str2.length();
            if (str.length() >= length + 1 && str.charAt(length) == '.' && str.startsWith(str2)) {
                return true;
            }
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(".");
        return str.startsWith(StringBuilderCache.release(sb));
    }

    public static boolean LIZIZ(Plugin plugin, String str) {
        if (plugin == null) {
            return false;
        }
        if (LIZ(str, plugin.a)) {
            return true;
        }
        Iterator<String> it = plugin.i.iterator();
        while (it.hasNext()) {
            if (LIZ(str, it.next())) {
                return true;
            }
        }
        return false;
    }
}
