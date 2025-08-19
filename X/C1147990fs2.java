package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.0fs2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147990fs2 {
    public static void LIZ(String str, String str2) {
        if (str2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeDog_");
        sb.append(str);
        ALog.d(StringBuilderCache.release(sb), str2);
    }

    public static void LIZIZ(String str, String str2) {
        if (str2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeDog_");
        sb.append(str);
        ALog.e(StringBuilderCache.release(sb), str2);
    }

    public static void LIZLLL(String str, String str2) {
        if (str2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeDog_");
        sb.append(str);
        ALog.i(StringBuilderCache.release(sb), str2);
    }

    public static void LJ(String str, String str2) {
        if (str2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeDog_");
        sb.append(str);
        ALog.w(StringBuilderCache.release(sb), str2);
    }

    public static void LIZJ(String str, String str2, Throwable th) {
        if (str2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeDog_");
        sb.append(str);
        ALog.e(StringBuilderCache.release(sb), str2, th);
    }
}
