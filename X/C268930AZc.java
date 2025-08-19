package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268930AZc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPlatformLog_");
        sb.append(tag);
        ALogger.d(StringBuilderCache.release(sb), msg);
    }

    public static void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPlatformLog_");
        sb.append(tag);
        ALogger.i(StringBuilderCache.release(sb), msg);
    }

    public static void LIZIZ(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPlatformLog_");
        sb.append(tag);
        ALogger.e(StringBuilderCache.release(sb), msg, th);
    }
}
