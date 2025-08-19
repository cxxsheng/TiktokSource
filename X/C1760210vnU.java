package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760210vnU {
    public final String LIZ;
    public boolean LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1760210vnU)) {
            return false;
        }
        C1760210vnU c1760210vnU = (C1760210vnU) obj;
        return Intrinsics.areEqual(this.LIZ, c1760210vnU.LIZ) && this.LIZIZ == c1760210vnU.LIZIZ && this.LIZJ == c1760210vnU.LIZJ && this.LIZLLL == c1760210vnU.LIZLLL && Intrinsics.areEqual(this.LJ, c1760210vnU.LJ) && Intrinsics.areEqual(this.LJFF, c1760210vnU.LJFF) && Intrinsics.areEqual(this.LJI, c1760210vnU.LJI) && Intrinsics.areEqual(this.LJII, c1760210vnU.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        int i = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        int i2 = (((((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31;
        Integer num = this.LJ;
        int iHashCode2 = (i2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.LJII;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColorRingItemInfo(itemId=");
        sb.append(this.LIZ);
        sb.append(", read=");
        sb.append(this.LIZIZ);
        sb.append(", createTime=");
        sb.append(this.LIZJ);
        sb.append(", scope=");
        sb.append(this.LIZLLL);
        sb.append(", cfItemType=");
        sb.append(this.LJ);
        sb.append(", storyItemType=");
        sb.append(this.LJFF);
        sb.append(", contentType=");
        sb.append(this.LJI);
        sb.append(", isStrangerStory=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1760210vnU(String str, long j, boolean z, int i, Integer num, int i2) {
        this(str, j, z, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? null : num, null, null, null);
    }

    public C1760210vnU(String itemId, long j, boolean z, int i, Integer num, Integer num2, Integer num3, Boolean bool) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LIZ = itemId;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = num3;
        this.LJII = bool;
    }
}
