package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.117I, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C117I {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        RelationLog.i("cf_relation", msg);
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cf_relation, ");
        sb.append(msg);
        RelationLog.i("cf_relation", StringBuilderCache.release(sb));
    }
}
