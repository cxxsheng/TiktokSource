package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQ8, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FQ8 {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FQ8)) {
            return false;
        }
        C0FQ8 c0fq8 = (C0FQ8) obj;
        return this.LIZ == c0fq8.LIZ && this.LIZIZ == c0fq8.LIZIZ && Float.compare(this.LIZJ, c0fq8.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c0fq8.LIZLLL);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((this.LIZ * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        String str = this.LIZLLL;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECommerceCompileErrorEvent(error=");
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

    public C0FQ8(int i, int i2, float f, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = str;
    }
}
