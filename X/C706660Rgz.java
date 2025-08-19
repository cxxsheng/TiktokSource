package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rgz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706660Rgz {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C706660Rgz)) {
            return false;
        }
        C706660Rgz c706660Rgz = (C706660Rgz) obj;
        return this.LIZ == c706660Rgz.LIZ && this.LIZIZ == c706660Rgz.LIZIZ && Float.compare(this.LIZJ, c706660Rgz.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c706660Rgz.LIZLLL);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((this.LIZ * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        String str = this.LIZLLL;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECommerceIMCompileErrorEvent(error=");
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

    public C706660Rgz(int i, int i2, float f, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = str;
    }
}
