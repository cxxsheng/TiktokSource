package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0EZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370930EZk {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public final int hashCode() {
        return (((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RippleAlpha(draggedAlpha=");
        sb.append(this.LIZ);
        sb.append(", focusedAlpha=");
        sb.append(this.LIZIZ);
        sb.append(", hoveredAlpha=");
        sb.append(this.LIZJ);
        sb.append(", pressedAlpha=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C370930EZk)) {
            return false;
        }
        C370930EZk c370930EZk = (C370930EZk) obj;
        if (this.LIZ == c370930EZk.LIZ && this.LIZIZ == c370930EZk.LIZIZ && this.LIZJ == c370930EZk.LIZJ && this.LIZLLL == c370930EZk.LIZLLL) {
            return true;
        }
        return false;
    }

    public C370930EZk(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
