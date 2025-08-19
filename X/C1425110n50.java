package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n50, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1425110n50 {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1425110n50)) {
            return false;
        }
        C1425110n50 c1425110n50 = (C1425110n50) obj;
        return Intrinsics.areEqual(this.LIZ, c1425110n50.LIZ) && this.LIZIZ == c1425110n50.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1425110n50.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1425110n50.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractToolsMobInfo(name=");
        sb.append(this.LIZ);
        sb.append(", interactID=");
        sb.append(this.LIZIZ);
        sb.append(", eventPage=");
        sb.append(this.LIZJ);
        sb.append(", extras=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1425110n50(String str, int i, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
