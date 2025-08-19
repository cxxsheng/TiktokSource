package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355010lFw {
    public String LIZ = "";

    public final String LIZ() {
        if (Intrinsics.areEqual(this.LIZ, "")) {
            return "{}";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"entry_config\": ");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
