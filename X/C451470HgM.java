package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451470HgM {
    public static void LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>> ");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PushNotification");
        sb2.append("\t>>>\t");
        sb2.append(strRelease);
        C0HZA.LIZIZ("PushNotification", StringBuilderCache.release(sb2));
    }
}
