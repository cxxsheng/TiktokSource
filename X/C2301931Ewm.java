package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ewm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301931Ewm {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final C2301951Ewo LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301931Ewm)) {
            return false;
        }
        C2301931Ewm c2301931Ewm = (C2301931Ewm) obj;
        return this.LIZ == c2301931Ewm.LIZ && Intrinsics.areEqual(this.LIZIZ, c2301931Ewm.LIZIZ) && this.LIZJ == c2301931Ewm.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2301931Ewm.LIZLLL) && Intrinsics.areEqual(this.LJ, c2301931Ewm.LJ) && this.LJFF == c2301931Ewm.LJFF && Intrinsics.areEqual(this.LJI, c2301931Ewm.LJI) && Intrinsics.areEqual(this.LJII, c2301931Ewm.LJII);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode()) * 31;
        String str4 = this.LJII;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarBegForStayShowMobParam(showByBackPress=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", hasPublishStoryButton=");
        sb.append(this.LIZJ);
        sb.append(", sheetType=");
        sb.append(this.LIZLLL);
        sb.append(", enterMethod=");
        sb.append(this.LJ);
        sb.append(", hasSaveDraftBtn=");
        sb.append(this.LJFF);
        sb.append(", familiarNormalMobParam=");
        sb.append(this.LJI);
        sb.append(", harRecord=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2301931Ewm(boolean z, String str, boolean z2, String str2, String str3, boolean z3, C2301951Ewo familiarNormalMobParam, String str4, int i) {
        z2 = (i & 4) != 0 ? true : z2;
        str2 = (i & 8) != 0 ? null : str2;
        str3 = (i & 16) != 0 ? null : str3;
        z3 = (i & 32) != 0 ? true : z3;
        str4 = (i & 128) != 0 ? null : str4;
        Intrinsics.checkNotNullParameter(familiarNormalMobParam, "familiarNormalMobParam");
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = z2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = z3;
        this.LJI = familiarNormalMobParam;
        this.LJII = str4;
    }
}
