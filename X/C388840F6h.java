package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388840F6h {
    public static final C0F8P LIZ;

    static {
        final float f = 50;
        C0F8Y c0f8y = new C0F8Y(f) { // from class: X.0F6i
            public final float LIZ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C388850F6i) && Float.compare(this.LIZ, ((C388850F6i) obj).LIZ) == 0;
            }

            public final int hashCode() {
                return Float.floatToIntBits(this.LIZ);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CornerSize(size = ");
                sb.append(this.LIZ);
                sb.append("%)");
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = f;
                if (f >= 0.0f && f <= 100.0f) {
                } else {
                    throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
                }
            }

            @Override // X.C0F8Y
            public final float LIZ(InterfaceC371120Ea3 interfaceC371120Ea3, long j) {
                return C387000Ezf.LIZJ(j) * (this.LIZ / 100.0f);
            }
        };
        LIZ = new C0F8P(c0f8y, c0f8y, c0f8y, c0f8y);
    }

    public static final C0F8P LIZ(float f) {
        C388860F6j c388860F6j = new C388860F6j(f);
        return new C0F8P(c388860F6j, c388860F6j, c388860F6j, c388860F6j);
    }

    public static final C0F8P LIZIZ(float f, float f2, float f3, float f4) {
        return new C0F8P(new C388860F6j(f), new C388860F6j(f2), new C388860F6j(f3), new C388860F6j(f4));
    }

    public static C0F8P LIZJ(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        if ((i & 4) != 0) {
            f3 = 0;
        }
        if ((i & 8) != 0) {
            f4 = 0;
        }
        return LIZIZ(f, f2, f3, f4);
    }
}
