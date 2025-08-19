package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561240qcZ {
    public static ALog.LogInstance LIZIZ;
    public static final C1561240qcZ LIZ = new C1561240qcZ();
    public static String LIZJ = "_";

    public final void LIZIZ(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        ALog.LogInstance logInstance = LIZIZ;
        if (logInstance != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ);
            sb.append('.');
            sb.append("AdPreload");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) t2.getMessage());
            sb2.append('\n');
            sb2.append(Log.getStackTraceString(t2));
            logInstance.d(strRelease, StringBuilderCache.release(sb2));
        }
    }

    public static void LIZ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        ALog.LogInstance logInstance = LIZIZ;
        if (logInstance != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ);
            sb.append('.');
            sb.append(tag);
            logInstance.i(StringBuilderCache.release(sb), message);
        }
    }
}
