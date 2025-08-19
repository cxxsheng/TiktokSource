package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.watson.assist.utils.DebugLog;
import com.bytedance.watson.assist.utils.FileUtils;

/* renamed from: X.0jMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282260jMb {
    public static void LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Janna_");
        sb.append(str);
        DebugLog.LIZLLL(StringBuilderCache.release(sb), str2);
    }

    public static void LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Janna_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (DebugLog.LIZIZ) {
            FileUtils.alog(5, strRelease, str2);
        }
    }
}
