package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQ2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BQ2 {
    public static String LIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomTabNitaView_");
        sb.append(tabId);
        return StringBuilderCache.release(sb);
    }
}
