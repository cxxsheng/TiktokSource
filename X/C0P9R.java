package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P9R, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P9R {
    public static void LIZ(Object obj, String msg) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceChat#");
        sb.append(obj.getClass().getSimpleName());
        sb.append('#');
        sb.append("");
        ALogger.d(StringBuilderCache.release(sb), msg);
    }

    public static final void LIZLLL(Object obj, String msg, String str) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceChat#");
        sb.append(obj.getClass().getSimpleName());
        sb.append('#');
        if (str == null) {
            str = "";
        }
        sb.append(str);
        ALogger.d(StringBuilderCache.release(sb), msg);
    }

    public static final void LIZIZ(Object obj, String msg, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceChat#");
        sb.append(obj.getClass().getSimpleName());
        sb.append('#');
        if (str == null) {
            str = "";
        }
        sb.append(str);
        ALogger.e(StringBuilderCache.release(sb), msg, th);
    }
}
