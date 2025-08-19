package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DMG, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DMG {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1DMG)) {
            return false;
        }
        C1DMG c1dmg = (C1DMG) obj;
        return Intrinsics.areEqual(this.LIZ, c1dmg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1dmg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1dmg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1dmg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1dmg.LJ) && Intrinsics.areEqual(this.LJFF, c1dmg.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchMusicIntermediateParam(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", creationId=");
        sb.append(this.LIZIZ);
        sb.append(", previousPage=");
        sb.append(this.LIZJ);
        sb.append(", contentSource=");
        sb.append(this.LIZLLL);
        sb.append(", contentType=");
        sb.append(this.LJ);
        sb.append(", shootWay=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1DMG() {
        this("", "", null, null, null, null);
    }

    public C1DMG(String enterFrom, String creationId, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = enterFrom;
        this.LIZIZ = creationId;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
