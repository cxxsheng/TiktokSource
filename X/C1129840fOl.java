package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129840fOl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String classTag, String message) {
        Intrinsics.checkNotNullParameter(classTag, "classTag");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(classTag);
        sb.append("(),");
        sb.append(message);
        ALog.d("PlayletALogHelper", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String classTag, String message) {
        Intrinsics.checkNotNullParameter(classTag, "classTag");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(classTag);
        sb.append("(),");
        sb.append(message);
        ALog.e("PlayletALogHelper", StringBuilderCache.release(sb));
    }

    public static void LIZJ(String classTag, String message) {
        Intrinsics.checkNotNullParameter(classTag, "classTag");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(classTag);
        sb.append("(),");
        sb.append(message);
        ALog.i("PlayletALogHelper", StringBuilderCache.release(sb));
    }
}
