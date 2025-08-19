package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074640dxj {
    public final int LIZIZ;
    public final String LIZ = null;
    public final String LIZJ = "#E6FFFFFF";
    public final String LIZLLL = "#161823";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1074640dxj)) {
            return false;
        }
        C1074640dxj c1074640dxj = (C1074640dxj) obj;
        return Intrinsics.areEqual(this.LIZ, c1074640dxj.LIZ) && this.LIZIZ == c1074640dxj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1074640dxj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1074640dxj.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefixText(text=");
        sb.append(this.LIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZIZ);
        sb.append(", dark=");
        sb.append(this.LIZJ);
        sb.append(", light=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1074640dxj(int i) {
        this.LIZIZ = i;
    }
}
