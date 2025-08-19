package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FIZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIZ {
    public static final C0FIZ LIZJ = new C0FIZ(1.0f, 0.0f);
    public final float LIZ;
    public final float LIZIZ;

    public C0FIZ() {
        this(1.0f, 0.0f);
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextGeometricTransform(scaleX=");
        sb.append(this.LIZ);
        sb.append(", skewX=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FIZ)) {
            return false;
        }
        C0FIZ c0fiz = (C0FIZ) obj;
        if (this.LIZ == c0fiz.LIZ && this.LIZIZ == c0fiz.LIZIZ) {
            return true;
        }
        return false;
    }

    public C0FIZ(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
