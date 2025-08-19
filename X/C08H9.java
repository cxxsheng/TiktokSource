package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.URLEncoder;

/* renamed from: X.08H9, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08H9 {
    public static void LIZ(int i, String str) {
        if (!TextUtils.isEmpty(str) && i >= 0 && i < str.length()) {
            String strEncode = URLEncoder.encode(String.valueOf(str.charAt(i)));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str.substring(0, i));
            sb.append(strEncode);
            sb.append(str.substring(i + 1));
            StringBuilderCache.release(sb);
        }
    }
}
