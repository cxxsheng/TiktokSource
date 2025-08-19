package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dxk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074650dxk {
    public final String LIZ = null;
    public final int LIZIZ = 12;
    public final String LIZJ = "#80FFFFFF";
    public final String LIZLLL = "#99161823";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1074650dxk)) {
            return false;
        }
        C1074650dxk c1074650dxk = (C1074650dxk) obj;
        return Intrinsics.areEqual(this.LIZ, c1074650dxk.LIZ) && this.LIZIZ == c1074650dxk.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1074650dxk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1074650dxk.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuffixText(text=");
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
}
