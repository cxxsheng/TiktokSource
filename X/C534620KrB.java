package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534620KrB {
    public final C534630KrC LIZ;
    public final C534630KrC LIZIZ;
    public final C534630KrC LIZJ;
    public final C534630KrC LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534620KrB)) {
            return false;
        }
        C534620KrB c534620KrB = (C534620KrB) obj;
        return Intrinsics.areEqual(this.LIZ, c534620KrB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534620KrB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c534620KrB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c534620KrB.LIZLLL) && Intrinsics.areEqual(this.LJ, c534620KrB.LJ);
    }

    public final int hashCode() {
        C534630KrC c534630KrC = this.LIZ;
        int iHashCode = (c534630KrC == null ? 0 : c534630KrC.hashCode()) * 31;
        C534630KrC c534630KrC2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c534630KrC2 == null ? 0 : c534630KrC2.hashCode())) * 31;
        C534630KrC c534630KrC3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c534630KrC3 == null ? 0 : c534630KrC3.hashCode())) * 31;
        C534630KrC c534630KrC4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c534630KrC4 == null ? 0 : c534630KrC4.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Locations(country=");
        sb.append(this.LIZ);
        sb.append(", subdivision=");
        sb.append(this.LIZIZ);
        sb.append(", city=");
        sb.append(this.LIZJ);
        sb.append(", district=");
        sb.append(this.LIZLLL);
        sb.append(", poi=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C534620KrB(C534630KrC c534630KrC, C534630KrC c534630KrC2, C534630KrC c534630KrC3, C534630KrC c534630KrC4, String str) {
        this.LIZ = c534630KrC;
        this.LIZIZ = c534630KrC2;
        this.LIZJ = c534630KrC3;
        this.LIZLLL = c534630KrC4;
        this.LJ = str;
    }
}
