package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.bytedance.timonbase.TMEnv;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0iMR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243720iMR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJFF(String str) {
        ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Timon-");
        sb.append("ClipboardSuite");
        iLoggerLIZLLL.v(StringBuilderCache.release(sb), str);
    }

    public static void LIZ(String str, String str2) {
        if (TMEnv.LIZ) {
            ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Timon-");
            sb.append(str);
            iLoggerLIZLLL.d(StringBuilderCache.release(sb), str2);
        }
    }

    public static void LIZJ(String str, String str2) {
        ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Timon-");
        sb.append(str);
        iLoggerLIZLLL.e(StringBuilderCache.release(sb), str2, null);
    }

    public static void LJ(String str, String str2) {
        ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Timon-");
        sb.append(str);
        iLoggerLIZLLL.i(StringBuilderCache.release(sb), str2);
    }

    public static void LIZLLL(String str, String str2, Throwable th) {
        ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Timon-");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (str2 == null) {
            str2 = "";
        }
        iLoggerLIZLLL.e(strRelease, str2, th);
    }

    public static void LIZIZ(String str, String str2, Object... objArr) {
        if (TMEnv.LIZ) {
            ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Timon-");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(" ");
            sb2.append(ArraysKt___ArraysKt.joinToString$default(objArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
            iLoggerLIZLLL.d(strRelease, StringBuilderCache.release(sb2));
        }
    }
}
