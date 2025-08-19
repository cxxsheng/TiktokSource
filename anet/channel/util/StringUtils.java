package anet.channel.util;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class StringUtils {
    public static String stringNull2Empty(String str) {
        return str == null ? "" : str;
    }

    public static String concatString(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static String concatString(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return StringBuilderCache.release(sb);
    }
}
