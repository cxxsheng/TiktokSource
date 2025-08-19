package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FtE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408490FtE {
    public final Float LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C408490FtE) && Intrinsics.areEqual((Object) this.LIZ, (Object) ((C408490FtE) obj).LIZ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        if (f == null) {
            return 0;
        }
        return f.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpeedEvent(speed=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408490FtE() {
        this(null);
    }

    public C408490FtE(Float f) {
        this.LIZ = f;
    }
}
