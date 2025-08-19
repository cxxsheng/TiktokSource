package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546670LPi {
    public static final void LIZ(String function, String msg) {
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZIZ(function, msg);
        FeedCommonLogger.LIZ.i(function, msg);
    }

    public static final void LIZIZ(String function, String msg) {
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(function);
        sb.append(' ');
        sb.append(msg);
        String info = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(info, "info");
    }
}
