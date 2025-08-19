package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Rqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712670Rqg {
    public final float LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C712670Rqg) && Float.compare(this.LIZ, ((C712670Rqg) obj).LIZ) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(volume=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C712670Rqg(float f) {
        this.LIZ = f;
    }
}
