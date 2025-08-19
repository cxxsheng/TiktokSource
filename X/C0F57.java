package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ULong;

/* renamed from: X.0F57, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F57 {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final float LJI;
    public final float LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuxButtonVariant(contentColor=");
        sb.append((Object) C0FBA.LJII(this.LIZ));
        sb.append(", backgroundColor=");
        sb.append((Object) C0FBA.LJII(this.LIZIZ));
        sb.append(", borderColor=");
        sb.append((Object) C0FBA.LJII(this.LIZJ));
        sb.append(", disableContentColor=");
        sb.append((Object) C0FBA.LJII(this.LIZLLL));
        sb.append(", disableBackgroundColor=");
        sb.append((Object) C0FBA.LJII(this.LJ));
        sb.append(", disableBorderColor=");
        sb.append((Object) C0FBA.LJII(this.LJFF));
        sb.append(", pressedMaskAlpha=");
        sb.append(this.LJI);
        sb.append(", shadowElevation=");
        sb.append((Object) C386750EzG.LIZJ(this.LJII));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = C0FBA.LJIIIIZZ;
        return (((((((((((((ULong.m2052hashCodeimpl(j) * 31) + ULong.m2052hashCodeimpl(this.LIZIZ)) * 31) + ULong.m2052hashCodeimpl(this.LIZJ)) * 31) + ULong.m2052hashCodeimpl(this.LIZLLL)) * 31) + ULong.m2052hashCodeimpl(this.LJ)) * 31) + ULong.m2052hashCodeimpl(this.LJFF)) * 31) + Float.floatToIntBits(this.LJI)) * 31) + Float.floatToIntBits(this.LJII);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F57)) {
            return false;
        }
        C0F57 c0f57 = (C0F57) obj;
        long j = this.LIZ;
        long j2 = c0f57.LIZ;
        int i = C0FBA.LJIIIIZZ;
        if (ULong.m2047equalsimpl0(j, j2) && ULong.m2047equalsimpl0(this.LIZIZ, c0f57.LIZIZ) && ULong.m2047equalsimpl0(this.LIZJ, c0f57.LIZJ) && ULong.m2047equalsimpl0(this.LIZLLL, c0f57.LIZLLL) && ULong.m2047equalsimpl0(this.LJ, c0f57.LJ) && ULong.m2047equalsimpl0(this.LJFF, c0f57.LJFF) && Float.compare(this.LJI, c0f57.LJI) == 0 && C386750EzG.LIZIZ(this.LJII, c0f57.LJII)) {
            return true;
        }
        return false;
    }

    public C0F57(long j, long j2, long j3, long j4, long j5, long j6, float f, float f2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
        this.LJFF = j6;
        this.LJI = f;
        this.LJII = f2;
    }
}
