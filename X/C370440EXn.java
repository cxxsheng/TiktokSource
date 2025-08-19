package X;

import com.bytedance.kmp.live.util.LiveALog;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370440EXn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(", ");
        sb.append(msg);
        LiveALog.LIZ(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(", ");
        sb.append(msg);
        LiveALog.LIZIZ(StringBuilderCache.release(sb));
    }

    public static void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(", ");
        sb.append(msg);
        LiveALog.LIZJ("LiveTabALogger", StringBuilderCache.release(sb));
    }
}
