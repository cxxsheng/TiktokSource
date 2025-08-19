package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nzq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616430Nzq extends AbstractC616440Nzr {
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DirectDescriptor(uniqueId='");
        sb.append(this.LIZIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C616430Nzq(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.LIZIZ = uniqueId;
    }
}
