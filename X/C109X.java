package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.109X, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C109X {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadLogger_");
        sb.append(tag);
        CrashlyticsWrapper.log(3, StringBuilderCache.release(sb), msg);
    }

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadLogger_");
        sb.append(tag);
        CrashlyticsWrapper.log(6, StringBuilderCache.release(sb), msg);
    }

    public static void LIZLLL(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadLogger_");
        sb.append(tag);
        CrashlyticsWrapper.log(4, StringBuilderCache.release(sb), msg);
    }

    public static void LJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadLogger_");
        sb.append(tag);
        CrashlyticsWrapper.log(5, StringBuilderCache.release(sb), msg);
    }

    public static void LIZJ(String tag, Throwable tr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(tr, "tr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadLogger_");
        sb.append(tag);
        CrashlyticsWrapper.log(6, StringBuilderCache.release(sb), tr.getMessage());
    }
}
