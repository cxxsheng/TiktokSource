package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.common.log.DefaultLogger;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.0Hz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463080Hz5 {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final DefaultLogger LIZJ = new DefaultLogger();

    public static void LIZ(String str, String str2) {
        if (LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("\t>>>\t");
            sb.append(str2);
            ALog.d("UserEngagement", StringBuilderCache.release(sb));
            return;
        }
        if (!LIZ) {
            return;
        }
        DefaultLogger defaultLogger = LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("\t>>>\t");
        sb2.append(str2);
        defaultLogger.d("UserEngagement", StringBuilderCache.release(sb2));
    }

    public static void LIZIZ(String str, String str2) {
        if (LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("\t>>>\t");
            sb.append(str2);
            ALog.e("UserEngagement", StringBuilderCache.release(sb));
            return;
        }
        if (!LIZ) {
            return;
        }
        DefaultLogger defaultLogger = LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("\t>>> ");
        sb2.append(str2);
        defaultLogger.e("UserEngagement", StringBuilderCache.release(sb2));
    }

    public static void LIZLLL(String str, String str2) {
        if (LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("\t>>>\t");
            sb.append(str2);
            ALog.i("UserEngagement", StringBuilderCache.release(sb));
            return;
        }
        if (!LIZ) {
            return;
        }
        DefaultLogger defaultLogger = LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("\t>>>\t");
        sb2.append(str2);
        defaultLogger.i("UserEngagement", StringBuilderCache.release(sb2));
    }

    public static void LJ(String str, String str2) {
        if (LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("\t>>>\t");
            sb.append(str2);
            ALog.w("UserEngagement", StringBuilderCache.release(sb));
            return;
        }
        if (!LIZ) {
            return;
        }
        DefaultLogger defaultLogger = LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("\t>>>\t");
        sb2.append(str2);
        defaultLogger.w("UserEngagement", StringBuilderCache.release(sb2));
    }

    public static void LIZJ(String str, String str2, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        sb.append(str2);
        sb.append(th.getMessage());
        LIZIZ("UserEngagement", StringBuilderCache.release(sb));
    }
}
