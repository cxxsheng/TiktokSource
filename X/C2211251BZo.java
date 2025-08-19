package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1BZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211251BZo {
    public static String LIZ(String str) {
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("android-app://androidx.navigation/");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return "";
    }
}
