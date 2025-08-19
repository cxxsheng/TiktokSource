package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881950yxq extends AbstractC1881930yxo {
    public final Exception LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed error:");
        sb.append(this.LIZ.getMessage());
        return StringBuilderCache.release(sb);
    }

    public C1881950yxq(Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ = error;
    }
}
