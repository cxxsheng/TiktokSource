package X;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Random;

/* renamed from: X.0HKR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKR {
    public static String LIZIZ(String str) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append("T");
        }
        sb.append(Long.toString(System.currentTimeMillis()));
        sb.append("T");
        sb.append(Integer.toString((int) (Math.random() * 65535.0d)));
        return sb.toString();
    }

    public static String LIZ(String str) {
        String str2 = new String();
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str);
            str2 = StringBuilderCache.release(sb);
        }
        Random random = new Random();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append(random.nextInt());
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(System.currentTimeMillis());
        return Base64.encodeToString(StringBuilderCache.release(sb3).getBytes(), 2);
    }
}
