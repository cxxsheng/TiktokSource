package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1131604Nz {
    public Boolean LIZ;
    public Boolean LIZIZ;
    public Boolean LIZJ;
    public String LIZLLL = "";
    public String LJ;
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1131604Nz)) {
            return false;
        }
        C1131604Nz c1131604Nz = (C1131604Nz) obj;
        return Intrinsics.areEqual(this.LIZ, c1131604Nz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1131604Nz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1131604Nz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1131604Nz.LIZLLL) && Intrinsics.areEqual(this.LJ, c1131604Nz.LJ) && Intrinsics.areEqual(this.LJFF, c1131604Nz.LJFF);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSessionNodeMonitor(isNewInstanceSuccess=");
        sb.append(this.LIZ);
        sb.append(", isOnCreateSuccess=");
        sb.append(this.LIZIZ);
        sb.append(", firstStartRoomSuccess=");
        sb.append(this.LIZJ);
        sb.append(", firstStartRoomFailureRec=");
        sb.append(this.LIZLLL);
        sb.append(", enterMethod=");
        sb.append(this.LJ);
        sb.append(", enterFromMerge=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1131604Nz(Boolean bool, String str, Boolean bool2, String str2, Boolean bool3) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LJ = str;
        this.LJFF = str2;
    }
}
