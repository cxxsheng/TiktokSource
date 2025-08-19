package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033870cty {
    public static Long LIZ;

    public static boolean LIZ(String viewTag) {
        boolean z;
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = LIZ;
        if (l != null && jCurrentTimeMillis - l.longValue() < 500) {
            z = true;
        } else {
            z = false;
        }
        LIZ = Long.valueOf(jCurrentTimeMillis);
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(viewTag);
            sb.append(", result: true, timeGap: ");
            sb.append(500L);
            C1053000dOp.LJFF(StringBuilderCache.release(sb));
        }
        return z;
    }
}
