package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aGW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932530aGW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(',');
        sb.append(msg);
        C1EWD.LIZJ(3, "LiveTabFeedALogger", StringBuilderCache.release(sb));
    }

    public static void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(',');
        sb.append(msg);
        C1EWD.LIZJ(6, "LiveTabFeedALogger", StringBuilderCache.release(sb));
    }

    public static void LJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(',');
        sb.append(msg);
        C1EWD.LIZJ(4, "LiveTabFeedALogger", StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String tag, String msg, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(',');
        sb.append(msg);
        C1EWD.LIZLLL("LiveTabFeedALogger", StringBuilderCache.release(sb), throwable);
    }
}
