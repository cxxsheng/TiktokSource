package X;

import android.util.Log;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11LO, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11LO {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZLLL(String str) {
        if (str == null || str.length() == 0) {
            return "msg is isNullOrEmpty";
        }
        return str;
    }

    @JvmStatic
    public static final void LJ(String str) {
        GameCPLogger.LIZJ(LIZJ("tag_order_download"), LIZLLL(str));
    }

    @JvmStatic
    public static final String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderDownload_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        GameCPLogger.LIZ(LIZJ(tag), LIZLLL(str));
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        String strLIZJ = LIZJ(tag);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL(str));
        sb.append(" _throwable = ");
        sb.append(Log.getStackTraceString(th));
        GameCPLogger.LIZIZ(strLIZJ, StringBuilderCache.release(sb));
    }
}
