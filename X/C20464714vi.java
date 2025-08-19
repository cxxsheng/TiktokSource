package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.14vi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20464714vi {
    public static boolean LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public static String LIZ(String str, String str2) {
        if (!str.endsWith("}")) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str.substring(0, str.length() - 1));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("\"");
        sb2.append("vid");
        sb2.append("\":\"");
        sb2.append(str2);
        sb2.append("\"}");
        return StringBuilderCache.release(sb2);
    }
}
