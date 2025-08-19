package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1GBK, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GBK {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LIZLLL(6, message, null);
    }

    @JvmStatic
    public static final void LIZJ(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        LIZLLL(4, message, th);
    }

    @JvmStatic
    public static final void LJFF(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LJI(6, message, null);
    }

    @JvmStatic
    public static final void LJIIIIZZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LJIIIZ(6, message, null);
    }

    public static String LJ(String str) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, "[PIA]", false, 2, null)) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PIA] ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LJII(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String strLJ = LJ(message);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJ);
        sb.append(Log.getStackTraceString(null));
        ALog.v("PiaCore", StringBuilderCache.release(sb));
    }

    public static void LIZ(int i, String message, Throwable th) {
        String tag = null;
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            tag = "PiaCore";
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        String strLJ = LJ(message);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJ);
        sb.append(Log.getStackTraceString(th));
        ALog.d(tag, StringBuilderCache.release(sb));
    }

    public static void LIZLLL(int i, String message, Throwable th) {
        String tag = null;
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            tag = "PiaCore";
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        String strLJ = LJ(message);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJ);
        sb.append(Log.getStackTraceString(th));
        ALog.e(tag, StringBuilderCache.release(sb));
    }

    public static void LJI(int i, String message, Throwable th) {
        String tag = null;
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            tag = "PiaCore";
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        String strLJ = LJ(message);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJ);
        sb.append(Log.getStackTraceString(th));
        ALog.i(tag, StringBuilderCache.release(sb));
    }

    public static void LJIIIZ(int i, String message, Throwable th) {
        String tag = null;
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            tag = "PiaCore";
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        String strLJ = LJ(message);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJ);
        sb.append(Log.getStackTraceString(th));
        ALog.w(tag, StringBuilderCache.release(sb));
    }
}
