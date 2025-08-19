package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0HIU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HIU {
    public static String LIZ(String str) {
        if (str != null && !str.isEmpty()) {
            String str2 = File.separator;
            if (!str.endsWith(str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(str2);
                return StringBuilderCache.release(sb);
            }
            return str;
        }
        return str;
    }
}
