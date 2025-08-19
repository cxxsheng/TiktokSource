package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vkp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758560vkp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("--LearningA-->>");
        sb.append(tag);
        ALog.i(StringBuilderCache.release(sb), msg);
    }
}
