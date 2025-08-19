package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ue5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781300Ue5 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;
    public final C781310Ue6 LJ;
    public final Boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781300Ue5)) {
            return false;
        }
        C781300Ue5 c781300Ue5 = (C781300Ue5) obj;
        return this.LIZ == c781300Ue5.LIZ && Intrinsics.areEqual(this.LIZIZ, c781300Ue5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c781300Ue5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c781300Ue5.LIZLLL) && Intrinsics.areEqual(this.LJ, c781300Ue5.LJ) && Intrinsics.areEqual(this.LJFF, c781300Ue5.LJFF);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        C781310Ue6 c781310Ue6 = this.LJ;
        int iHashCode4 = (iHashCode3 + (c781310Ue6 == null ? 0 : c781310Ue6.hashCode())) * 31;
        Boolean bool2 = this.LJFF;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogCanShowResult(canShow=");
        sb.append(this.LIZ);
        sb.append(", avoidDialogId=");
        sb.append(this.LIZIZ);
        sb.append(", avoidDialogType=");
        sb.append(this.LIZJ);
        sb.append(", limited=");
        sb.append(this.LIZLLL);
        sb.append(", nearbyPopupInfo=");
        sb.append(this.LJ);
        sb.append(", avoidBySchema=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C781300Ue5(boolean z, String str, String str2, Boolean bool, C781310Ue6 c781310Ue6, Boolean bool2, int i) {
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        bool = (i & 8) != 0 ? null : bool;
        c781310Ue6 = (i & 16) != 0 ? null : c781310Ue6;
        bool2 = (i & 32) != 0 ? null : bool2;
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = bool;
        this.LJ = c781310Ue6;
        this.LJFF = bool2;
    }
}
