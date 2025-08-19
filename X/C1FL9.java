package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FL9, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FL9 {
    public static final /* synthetic */ C1FL9 LIZ = new C1FL9();

    public static C1FLA LIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        String key = LIZIZ(tabId);
        Intrinsics.checkNotNullParameter(key, "key");
        C788130Up6.LIZ.getClass();
        return (C1FLA) C788130Up6.LJI(C1FLA.class, key);
    }

    public static String LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IActivityTabAbility_");
        sb.append(tabId);
        return StringBuilderCache.release(sb);
    }
}
