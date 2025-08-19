package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dcc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2263951Dcc {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2263951Dcc)) {
            return false;
        }
        C2263951Dcc c2263951Dcc = (C2263951Dcc) obj;
        return Intrinsics.areEqual(this.LIZ, c2263951Dcc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2263951Dcc.LIZIZ) && this.LIZJ == c2263951Dcc.LIZJ && this.LIZLLL == c2263951Dcc.LIZLLL && this.LJ == c2263951Dcc.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostRequestData(uid=");
        sb.append(this.LIZ);
        sb.append(", secUid=");
        sb.append(this.LIZIZ);
        sb.append(", queryType=");
        sb.append(this.LIZJ);
        sb.append(", filterType=");
        sb.append(this.LIZLLL);
        sb.append(", isPreload=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2263951Dcc(String str, String str2, int i, int i2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z;
    }
}
