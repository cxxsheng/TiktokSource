package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UsI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790110UsI {
    public final String LIZ;
    public final long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageAttachEvent(name=");
        sb.append(this.LIZ);
        sb.append(", timestamp=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C790110UsI) {
            return Intrinsics.areEqual(this.LIZ, ((C790110UsI) obj).LIZ);
        }
        return false;
    }

    public C790110UsI(String name, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = j;
    }
}
