package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754220TbV extends AbstractC754200TbT {
    public final Exception LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed error:");
        sb.append(this.LIZ.getMessage());
        return StringBuilderCache.release(sb);
    }

    public C754220TbV(Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ = error;
    }
}
