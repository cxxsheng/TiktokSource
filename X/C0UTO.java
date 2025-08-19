package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTO, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTO {
    public final C1024710cfC LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UTO) && Intrinsics.areEqual(this.LIZ, ((C0UTO) obj).LIZ);
    }

    public final int hashCode() {
        C1024710cfC c1024710cfC = this.LIZ;
        if (c1024710cfC == null) {
            return 0;
        }
        return c1024710cfC.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarPublishNoticeClick(event=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UTO(C1024710cfC c1024710cfC) {
        this.LIZ = c1024710cfC;
    }
}
