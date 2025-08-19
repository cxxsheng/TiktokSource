package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Upf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788480Upf {
    public final double LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C788480Upf)) {
            return false;
        }
        C788480Upf c788480Upf = (C788480Upf) obj;
        return Double.compare(this.LIZ, c788480Upf.LIZ) == 0 && this.LIZIZ == c788480Upf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c788480Upf.LIZJ);
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZ);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) ((j >>> 32) ^ j))) * 31;
        String str = this.LIZJ;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxHeightAnimationModel(height=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C788480Upf(long j, String str, double d) {
        this.LIZ = d;
        this.LIZIZ = j;
        this.LIZJ = str;
    }
}
