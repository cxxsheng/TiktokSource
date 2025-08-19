package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPO, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPO {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public boolean LJ;

    public C0ZPO() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final boolean LIZ() {
        float f = this.LIZ;
        if (-1.0f <= f && f <= 1.0f) {
            float f2 = this.LIZIZ;
            if (-1.0f <= f2 && f2 <= 1.0f) {
                float f3 = this.LIZJ;
                if (f3 > 0.0f && f3 <= 1.0f) {
                    float f4 = this.LIZLLL;
                    if (f4 > 0.0f && f4 <= 1.0f) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return (((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderAreaInfo(x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(", w=");
        sb.append(this.LIZJ);
        sb.append(", h=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C0ZPO.class, cls) || !(obj instanceof C0ZPO)) {
            return false;
        }
        C0ZPO c0zpo = (C0ZPO) obj;
        if (this.LIZ == c0zpo.LIZ && this.LIZIZ == c0zpo.LIZIZ && this.LIZJ == c0zpo.LIZJ && this.LIZLLL == c0zpo.LIZLLL) {
            return true;
        }
        return false;
    }

    public C0ZPO(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
