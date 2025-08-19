package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03AC, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AC {
    public final Float LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C03AC) && Intrinsics.areEqual((Object) this.LIZ, (Object) ((C03AC) obj).LIZ);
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
        sb.append("VolumeEvent(volume=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C03AC() {
        this(null);
    }

    public C03AC(Float f) {
        this.LIZ = f;
    }
}
