package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20458214uf {
    public final int[] LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullSorter(): ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C20458214uf(int[] positions) {
        Intrinsics.checkNotNullParameter(positions, "positions");
        this.LIZ = positions;
    }
}
