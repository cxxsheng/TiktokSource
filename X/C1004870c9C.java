package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c9C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004870c9C {
    public final int LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final boolean LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final NearbyGeneralBubbleStruct LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1004870c9C)) {
            return false;
        }
        C1004870c9C c1004870c9C = (C1004870c9C) obj;
        return this.LIZ == c1004870c9C.LIZ && this.LIZIZ == c1004870c9C.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1004870c9C.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1004870c9C.LIZLLL) && Intrinsics.areEqual(this.LJ, c1004870c9C.LJ) && Intrinsics.areEqual(this.LJFF, c1004870c9C.LJFF) && this.LJI == c1004870c9C.LJI && this.LJII == c1004870c9C.LJII && this.LJIIIIZZ == c1004870c9C.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1004870c9C.LJIIIZ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode4 = (((((((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = this.LJIIIZ;
        return iHashCode4 + (nearbyGeneralBubbleStruct != null ? nearbyGeneralBubbleStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyBubbleShowQualityMobData(bubbleType=");
        sb.append(this.LIZ);
        sb.append(", isShow=");
        sb.append(this.LIZIZ);
        sb.append(", reason=");
        sb.append(this.LIZJ);
        sb.append(", scene=");
        sb.append(this.LIZLLL);
        sb.append(", action=");
        sb.append(this.LJ);
        sb.append(", attribute=");
        sb.append(this.LJFF);
        sb.append(", isDot=");
        sb.append(this.LJI);
        sb.append(", dotFrom=");
        sb.append(this.LJII);
        sb.append(", isReboot=");
        sb.append(this.LJIIIIZZ);
        sb.append(", generalBubbleStruct=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1004870c9C(int i, boolean z, String str, Integer num, String str2, Integer num2, boolean z2, int i2, boolean z3, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = str2;
        this.LJFF = num2;
        this.LJI = z2;
        this.LJII = i2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = nearbyGeneralBubbleStruct;
    }
}
