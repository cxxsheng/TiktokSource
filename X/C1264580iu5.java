package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0iu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264580iu5 {
    public static String LIZ = "https://mon.zijieapi.com";

    public static void LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDomainName:");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (!str.startsWith("http")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            sb2.append(str);
            LIZ = StringBuilderCache.release(sb2);
        } else {
            LIZ = str;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("setDomainName:");
        sb3.append(LIZ);
        StringBuilderCache.release(sb3);
    }
}
