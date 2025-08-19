package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vwa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765850vwa {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1765850vwa)) {
            return false;
        }
        C1765850vwa c1765850vwa = (C1765850vwa) obj;
        return this.LIZ == c1765850vwa.LIZ && this.LIZIZ == c1765850vwa.LIZIZ && Float.compare(this.LIZJ, c1765850vwa.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c1765850vwa.LIZLLL);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((this.LIZ * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        String str = this.LIZLLL;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompileErrorEvent(error=");
        sb.append(this.LIZ);
        sb.append(", ext=");
        sb.append(this.LIZIZ);
        sb.append(", f=");
        sb.append(this.LIZJ);
        sb.append(", msg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1765850vwa(int i, int i2, float f, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = str;
    }
}
