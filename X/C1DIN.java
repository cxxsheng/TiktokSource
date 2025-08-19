package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DIN, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DIN extends C1DIM {
    public final String LIZ;

    public C1DIN(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Disconnect: ");
        sb.append(reason);
        StringBuilderCache.release(sb);
        this.LIZ = reason;
    }
}
