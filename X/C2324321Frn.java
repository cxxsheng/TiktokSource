package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Frn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324321Frn {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2324321Frn)) {
            return false;
        }
        C2324321Frn c2324321Frn = (C2324321Frn) obj;
        return Intrinsics.areEqual(this.LIZ, c2324321Frn.LIZ) && this.LIZIZ == c2324321Frn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2324321Frn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2324321Frn.LIZLLL) && this.LJ == c2324321Frn.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetCard(data=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", searchId=");
        sb.append(this.LIZJ);
        sb.append(", cardId=");
        sb.append(this.LIZLLL);
        sb.append(", status=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2324321Frn(String data, int i, String str, String str2, int i2) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i2;
    }
}
