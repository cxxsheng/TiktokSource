package X;

import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524950pg2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Argus_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        hybridLogger.getClass();
        HybridLogger.LIZIZ(strRelease, msg, null, null);
    }

    public static void LIZJ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Argus_");
        sb.append(str);
        hybridLogger.i(StringBuilderCache.release(sb), msg, null, null);
    }

    public static void LIZIZ(String str, String msg, Exception exc, int i) {
        if ((i & 8) != 0) {
            exc = null;
        }
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (exc == null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Argus_");
            sb.append(str);
            hybridLogger.e(StringBuilderCache.release(sb), msg, null, null);
            return;
        }
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Argus_");
        sb2.append(str);
        sb2.append("_crash");
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(msg);
        sb3.append(",e=");
        sb3.append(exc);
        sb3.append(',');
        sb3.append(ExceptionsKt__ExceptionsKt.stackTraceToString(exc));
        hybridLogger2.e(strRelease, StringBuilderCache.release(sb3), null, null);
    }
}
