package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fV1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133720fV1 {
    public static final C1133670fUw LIZ(C1134720fWd uiData, Object obj) {
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        if (obj instanceof C1133670fUw) {
            C1133670fUw c1133670fUwLIZ = C1133670fUw.LIZ((C1133670fUw) obj);
            c1133670fUwLIZ.LIZLLL(uiData.LIZ);
            c1133670fUwLIZ.LJ(0);
            return c1133670fUwLIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has not data return ");
        sb.append(uiData);
        C1137170faa.LIZ(4, "AdCoinTaskManager", StringBuilderCache.release(sb));
        return new C1133670fUw(null, uiData.LIZ, 20, 0, null, null, null, null, null, null, null, Boolean.FALSE, true, null, null, null, null, null, false, false, false, null, null);
    }
}
