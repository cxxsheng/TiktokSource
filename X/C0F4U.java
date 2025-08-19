package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ULong;

/* renamed from: X.0F4U, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F4U extends C0F22 {
    public final long LIZIZ;

    public final int hashCode() {
        long j = this.LIZIZ;
        int i = C0FBA.LJIIIIZZ;
        return ULong.m2052hashCodeimpl(j);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SolidColor(value=");
        sb.append((Object) C0FBA.LJII(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0F4U(long j) {
        this.LIZIZ = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F4U)) {
            return false;
        }
        long j = this.LIZIZ;
        long j2 = ((C0F4U) obj).LIZIZ;
        int i = C0FBA.LJIIIIZZ;
        if (ULong.m2047equalsimpl0(j, j2)) {
            return true;
        }
        return false;
    }

    @Override // X.C0F22
    public final void LIZ(float f, long j, C0FJN c0fjn) {
        long jLIZIZ;
        c0fjn.setAlpha(1.0f);
        if (f == 1.0f) {
            jLIZIZ = this.LIZIZ;
        } else {
            long j2 = this.LIZIZ;
            jLIZIZ = C0FBA.LIZIZ(j2, C0FBA.LIZJ(j2) * f);
        }
        c0fjn.LJII(jLIZIZ);
        if (c0fjn.LIZJ != null) {
            c0fjn.LJIIIZ(null);
        }
    }
}
