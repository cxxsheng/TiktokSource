package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119880f8h {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(message);
        sb.append(" and throwable: ");
        sb.append((Object) null);
        CrashlyticsWrapper.log("closeFriends-widget", StringBuilderCache.release(sb));
    }

    public static void LIZJ(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(message);
        sb.append(" and throwable: ");
        sb.append(th);
        CrashlyticsWrapper.log("closeFriends-widget", StringBuilderCache.release(sb));
    }

    public static void LIZ(String tag, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(message);
        sb.append(" and throwable: ");
        sb.append(th);
        CrashlyticsWrapper.log(tag, StringBuilderCache.release(sb));
    }
}
