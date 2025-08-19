package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTX {
    public static final /* synthetic */ int LIZIZ = 0;
    public Long LIZ;

    public C0UTX() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UTX) && Intrinsics.areEqual(this.LIZ, ((C0UTX) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XBizPerfData(pushTime=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UTX(int i) {
        this.LIZ = null;
    }
}
