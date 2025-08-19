package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.o.common.logger.LoggerType;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341530kuC {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final LoggerType LIZIZ;

    public C1341530kuC(String host, LoggerType type) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = host;
        this.LIZIZ = type;
    }

    public final String LJ(String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('[');
        sb2.append(this.LIZIZ.getTag());
        sb2.append("] [");
        sb2.append(this.LIZ);
        sb2.append(']');
        sb.append(StringBuilderCache.release(sb2));
        sb.append(str);
        if (th != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('\n');
            sb3.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            sb.append(StringBuilderCache.release(sb3));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LIZ(C1341530kuC c1341530kuC, String tag, String msg) {
        c1341530kuC.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.d(tag, c1341530kuC.LJ(msg, null));
    }

    public static void LIZIZ(C1341530kuC c1341530kuC, String tag, String msg) {
        c1341530kuC.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.e(tag, c1341530kuC.LJ(msg, null));
    }

    public static void LIZJ(C1341530kuC c1341530kuC, String tag, String msg) {
        c1341530kuC.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i(tag, c1341530kuC.LJ(msg, null));
    }

    public static void LIZLLL(C1341530kuC c1341530kuC, String tag, String msg) {
        c1341530kuC.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.w(tag, c1341530kuC.LJ(msg, null));
    }
}
