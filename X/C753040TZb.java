package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0TZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753040TZb {
    public final float LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C753040TZb) && Float.compare(this.LIZ, ((C753040TZb) obj).LIZ) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("progress:");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C753040TZb(float f) {
        this.LIZ = f;
    }
}
