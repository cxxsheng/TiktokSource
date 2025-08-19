package X;

import X.C14G8;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cgg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240991Cgg<T extends C14G8> {
    public final T LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2240991Cgg)) {
            return false;
        }
        C2240991Cgg c2240991Cgg = (C2240991Cgg) obj;
        return Intrinsics.areEqual(this.LIZ, c2240991Cgg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2240991Cgg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2240991Cgg.LIZJ) && this.LIZLLL == c2240991Cgg.LIZLLL && this.LJ == c2240991Cgg.LJ;
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        int iHashCode = (((t2 == null ? 0 : t2.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataSourcePayLoads(response=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", reqSubType=");
        sb.append(this.LIZJ);
        sb.append(", detailType=");
        sb.append(this.LIZLLL);
        sb.append(", group=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2240991Cgg(T t2, String type, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = t2;
        this.LIZIZ = type;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
