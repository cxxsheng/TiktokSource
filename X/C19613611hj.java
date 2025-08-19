package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11hj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19613611hj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(" -> ");
        sb.append(msg);
        C1EWE.LIZIZ(6, "TeamPlay", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(" -> ");
        sb.append(msg);
        C1EWE.LIZIZ(4, "TeamPlay", StringBuilderCache.release(sb));
    }
}
