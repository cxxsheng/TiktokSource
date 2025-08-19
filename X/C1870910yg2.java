package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.yoga.YogaUnit;

/* renamed from: X.0yg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870910yg2 {
    public final float LIZ;
    public final YogaUnit LIZIZ;

    public final int hashCode() {
        return Float.floatToIntBits(this.LIZ) + this.LIZIZ.intValue();
    }

    public final String toString() {
        int i = C1870900yg1.LIZ[this.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "auto";
                    }
                    throw new IllegalStateException();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append("%");
                return StringBuilderCache.release(sb);
            }
            return Float.toString(this.LIZ);
        }
        return "undefined";
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1870910yg2)) {
            return false;
        }
        C1870910yg2 c1870910yg2 = (C1870910yg2) obj;
        YogaUnit yogaUnit = this.LIZIZ;
        if (yogaUnit != c1870910yg2.LIZIZ) {
            return false;
        }
        if (yogaUnit != YogaUnit.UNDEFINED && yogaUnit != YogaUnit.AUTO && Float.compare(this.LIZ, c1870910yg2.LIZ) != 0) {
            return false;
        }
        return true;
    }

    public C1870910yg2(float f, YogaUnit yogaUnit) {
        this.LIZ = f;
        this.LIZIZ = yogaUnit;
    }
}
