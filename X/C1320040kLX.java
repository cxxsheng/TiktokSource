package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0kLX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320040kLX {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str, String str2) {
        if (str == null) {
            return "";
        }
        if (str2 == null) {
            str2 = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(";;;");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(int i, String str, String str2) {
        if (str == null) {
            return "";
        }
        if (str2 == null) {
            str2 = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(";;;");
        sb.append(str2);
        sb.append(i);
        return StringBuilderCache.release(sb);
    }
}
