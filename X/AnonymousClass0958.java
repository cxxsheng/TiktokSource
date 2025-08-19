package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0958, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0958 {
    public static final String LIZ(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        boolean z = false;
        if (str2.length() != 0 && str3 != null && str3.length() != 0) {
            int length = str.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (str.charAt(i) == '?') {
                    if (i > 0) {
                        z = true;
                    }
                } else {
                    i++;
                }
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('&');
                sb.append(str2);
                sb.append('=');
                sb.append(str3);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('?');
            sb2.append(str2);
            sb2.append('=');
            sb2.append(str3);
            return StringBuilderCache.release(sb2);
        }
        return str;
    }
}
