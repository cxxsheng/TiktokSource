package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161460gDl {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void LIZ(int i, String message, String tag, String level, String file, String function) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(function, "function");
        StringBuilder sb = new StringBuilder(message.length() + 100);
        sb.append("[");
        sb.append(file);
        sb.append(", ");
        sb.append(function);
        sb.append(", ");
        sb.append(i);
        sb.append("]");
        sb.append(message);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("web_");
        sb2.append(tag);
        String strRelease = StringBuilderCache.release(sb2);
        switch (level.hashCode()) {
            case 3237038:
                if (level.equals("info")) {
                    ALog.i(strRelease, string);
                    return;
                }
                break;
            case 3641990:
                if (level.equals("warn")) {
                    ALog.w(strRelease, string);
                    return;
                }
                break;
            case 95458899:
                if (level.equals("debug")) {
                    ALog.d(strRelease, string);
                    return;
                }
                break;
            case 96784904:
                if (level.equals("error")) {
                    ALog.e(strRelease, string);
                    return;
                }
                break;
            case 351107458:
                if (level.equals("verbose")) {
                    ALog.v(strRelease, string);
                    return;
                }
                break;
        }
        throw new IllegalArgumentException("Illegal level!");
    }
}
