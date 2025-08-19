package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0vMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743750vMw {
    public static String LIZ(String str) {
        String str2 = File.separator;
        if (str.endsWith(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("config.json");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(str2);
        sb2.append("config.json");
        return StringBuilderCache.release(sb2);
    }
}
