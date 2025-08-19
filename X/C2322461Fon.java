package X;

import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322461Fon {
    public static final void LIZ(HunterContext hunterContext, String latch, long j) {
        Intrinsics.checkNotNullParameter(hunterContext, "<this>");
        Intrinsics.checkNotNullParameter(latch, "latch");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordLatchAwait: latch = ");
        sb.append(latch);
        sb.append(", await = ");
        sb.append(j);
        C1536150py6.LIZ(StringBuilderCache.release(sb));
        C2322871FpS c2322871FpS = hunterContext.LJFF;
        if (c2322871FpS != null) {
            c2322871FpS.LJI("load_schema_latch_record", latch);
        }
        C2322871FpS c2322871FpS2 = hunterContext.LJFF;
        if (c2322871FpS2 != null) {
            c2322871FpS2.LJFF(Long.valueOf(j));
        }
    }
}
