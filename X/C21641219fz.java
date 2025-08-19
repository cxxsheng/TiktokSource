package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19fz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21641219fz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZIZ("FeedAnchorFramework", msg);
    }

    public static void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZLLL("FeedAnchorFramework", msg);
    }

    public static void LIZLLL(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        FeedCommonLogger.LIZ.LJIIIZ(4, tag, msg);
    }

    public static void LIZJ(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(": ");
        sb.append(Log.getStackTraceString(th));
        feedCommonLogger.LJIIIZ(6, "FeedAnchorFramework", StringBuilderCache.release(sb));
    }
}
