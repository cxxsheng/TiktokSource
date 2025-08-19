package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968740bCv {
    public static volatile Set<String> LIZ;

    public static String LIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("homepage_tab_layout_preload_");
        sb.append(tabId);
        return StringBuilderCache.release(sb);
    }
}
