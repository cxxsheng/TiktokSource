package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764990Tss {
    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProgressCalculator | ");
        sb.append(msg);
        C2381321I3r.LIZ(StringBuilderCache.release(sb));
    }
}
