package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ehP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102960ehP {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1102960ehP)) {
            return false;
        }
        C1102960ehP c1102960ehP = (C1102960ehP) obj;
        return Intrinsics.areEqual(this.LIZ, c1102960ehP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1102960ehP.LIZIZ) && this.LIZJ == c1102960ehP.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1102960ehP.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoInfo(id=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", awemeType=");
        sb.append(this.LIZJ);
        sb.append(", seriesId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1102960ehP(String str, String type, int i, String str2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = str;
        this.LIZIZ = type;
        this.LIZJ = i;
        this.LIZLLL = str2;
    }
}
