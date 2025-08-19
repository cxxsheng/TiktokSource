package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Esn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382740Esn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe");
        sb.append(", ");
        sb.append(msg);
        RelationLog.i("social_relation", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read,");
        sb.append(tag);
        sb.append(", ");
        sb.append(msg);
        RelationLog.i("social_relation", StringBuilderCache.release(sb));
    }
}
