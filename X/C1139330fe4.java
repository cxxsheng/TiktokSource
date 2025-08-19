package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fe4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139330fe4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg, String msgPrefix) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(msgPrefix, "msgPrefix");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("**");
        sb.append(msgPrefix);
        sb.append("** ");
        sb.append(msg);
        ALog.d(tag, StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String tag, String msg, String msgPrefix) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(msgPrefix, "msgPrefix");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("**");
        sb.append(msgPrefix);
        sb.append("** ");
        sb.append(msg);
        ALog.i(tag, StringBuilderCache.release(sb));
    }

    public static void LIZJ(String tag, String msg, String msgPrefix) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(msgPrefix, "msgPrefix");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("**");
        sb.append(msgPrefix);
        sb.append("** ");
        sb.append(msg);
        ALog.w(tag, StringBuilderCache.release(sb));
    }
}
