package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379350EnK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        RelationLog.i("user_center_log", msg);
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("db_operate, ");
        sb.append(msg);
        RelationLog.i("user_center_log", StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read, ");
        sb.append(msg);
        RelationLog.i("user_center_log", StringBuilderCache.release(sb));
    }

    public static void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report, ");
        sb.append(msg);
        RelationLog.i("user_center_log", StringBuilderCache.release(sb));
    }

    public static void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync, ");
        sb.append(msg);
        RelationLog.i("user_center_log", StringBuilderCache.release(sb));
    }

    public static void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("write, ");
        sb.append(msg);
        RelationLog.i("user_center_log", StringBuilderCache.release(sb));
    }
}
