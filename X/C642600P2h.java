package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642600P2h {
    public C642330P1g LIZ;

    public C642600P2h() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C642600P2h) && Intrinsics.areEqual(this.LIZ, ((C642600P2h) obj).LIZ);
    }

    public final int hashCode() {
        C642330P1g c642330P1g = this.LIZ;
        if (c642330P1g == null) {
            return 0;
        }
        return c642330P1g.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCPerformanceProfiles(performanceLowVideoParam=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C642600P2h(int i) {
        this.LIZ = null;
    }
}
