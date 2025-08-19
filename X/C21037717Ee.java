package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.17Ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21037717Ee {
    public static final /* synthetic */ int LJ = 0;
    public final double LIZ;
    public final double LIZIZ;
    public final double LIZJ;
    public final double LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21037717Ee)) {
            return false;
        }
        C21037717Ee c21037717Ee = (C21037717Ee) obj;
        return Double.compare(this.LIZ, c21037717Ee.LIZ) == 0 && Double.compare(this.LIZIZ, c21037717Ee.LIZIZ) == 0 && Double.compare(this.LIZJ, c21037717Ee.LIZJ) == 0 && Double.compare(this.LIZLLL, c21037717Ee.LIZLLL) == 0;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZ);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.LIZIZ);
        int i2 = (i + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.LIZJ);
        int i3 = (i2 + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.LIZLLL);
        return i3 + ((int) ((jDoubleToLongBits4 >>> 32) ^ jDoubleToLongBits4));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seiLayout[ratioLeft = ");
        sb.append(this.LIZ);
        sb.append(", ratioTop = ");
        sb.append(this.LIZIZ);
        sb.append(", ratioRight = ");
        sb.append(this.LIZJ);
        sb.append(", ratioBottom = ");
        sb.append(this.LIZLLL);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C21037717Ee(double d, double d2, double d3, double d4) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = d3;
        this.LIZLLL = d4;
    }
}
