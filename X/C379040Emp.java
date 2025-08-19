package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Emp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379040Emp {
    public final C376530Eim LIZ;

    public C379040Emp(C376530Eim clearParam) {
        Intrinsics.checkNotNullParameter(clearParam, "clearParam");
        this.LIZ = clearParam;
    }

    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear_table_task,");
        sb.append(str);
        RelationLog.i("localize_log", StringBuilderCache.release(sb));
    }
}
