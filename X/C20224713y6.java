package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13y6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20224713y6 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CrashlyticsWrapper.log(4, "FeedAnchorDetailPage", msg);
    }

    public static void LIZ(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(": ");
        sb.append(Log.getStackTraceString(th));
        CrashlyticsWrapper.log(6, tag, StringBuilderCache.release(sb));
    }
}
