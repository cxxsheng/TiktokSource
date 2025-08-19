package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ULong;

/* renamed from: X.0F7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389220F7t {
    public final float LIZ;
    public final float LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageBorderOption(borderWidth=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZ));
        sb.append(", radius=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZIZ));
        sb.append(", borderColor=");
        sb.append((Object) C0FBA.LJII(this.LIZJ));
        sb.append(", asCircle=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C389220F7t() {
        long j = C0FBA.LJI;
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = j;
        this.LIZLLL = true;
    }

    public final int hashCode() {
        int i;
        int iFloatToIntBits = ((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        long j = this.LIZJ;
        int i2 = C0FBA.LJIIIIZZ;
        int iM2052hashCodeimpl = (iFloatToIntBits + ULong.m2052hashCodeimpl(j)) * 31;
        if (this.LIZLLL) {
            i = 1231;
        } else {
            i = 1237;
        }
        return iM2052hashCodeimpl + i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C389220F7t)) {
            return false;
        }
        C389220F7t c389220F7t = (C389220F7t) obj;
        if (!C386750EzG.LIZIZ(this.LIZ, c389220F7t.LIZ) || !C386750EzG.LIZIZ(this.LIZIZ, c389220F7t.LIZIZ)) {
            return false;
        }
        long j = this.LIZJ;
        long j2 = c389220F7t.LIZJ;
        int i = C0FBA.LJIIIIZZ;
        if (ULong.m2047equalsimpl0(j, j2) && this.LIZLLL == c389220F7t.LIZLLL) {
            return true;
        }
        return false;
    }
}
