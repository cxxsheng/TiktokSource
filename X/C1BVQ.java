package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVQ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BVQ {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final int LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final Map<String, Object> LJII;
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BVQ)) {
            return false;
        }
        C1BVQ c1bvq = (C1BVQ) obj;
        return this.LIZ == c1bvq.LIZ && Intrinsics.areEqual(this.LIZIZ, c1bvq.LIZIZ) && this.LIZJ == c1bvq.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1bvq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1bvq.LJ) && Intrinsics.areEqual(this.LJFF, c1bvq.LJFF) && this.LJI == c1bvq.LJI && Intrinsics.areEqual(this.LJII, c1bvq.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1bvq.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int iHashCode2 = (((((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31;
        Integer num = this.LJIIIIZZ;
        return iHashCode2 + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterTabBadgeData(hasRedDot=");
        sb.append(this.LIZ);
        sb.append(", componentId=");
        sb.append(this.LIZIZ);
        sb.append(", lastDotTime=");
        sb.append(this.LIZJ);
        sb.append(", dotType=");
        sb.append(this.LIZLLL);
        sb.append(", dotNumber=");
        sb.append(this.LJ);
        sb.append(", dotText=");
        sb.append(this.LJFF);
        sb.append(", downgradeType=");
        sb.append(this.LJI);
        sb.append(", mobExtra=");
        sb.append(this.LJII);
        sb.append(", badgeBackgroundStyle=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1BVQ(int i, String componentId, long j, String dotType, String dotNumber, String dotText, int i2, Map<String, ? extends Object> mobExtra, Integer num) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(dotType, "dotType");
        Intrinsics.checkNotNullParameter(dotNumber, "dotNumber");
        Intrinsics.checkNotNullParameter(dotText, "dotText");
        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        this.LIZ = i;
        this.LIZIZ = componentId;
        this.LIZJ = j;
        this.LIZLLL = dotType;
        this.LJ = dotNumber;
        this.LJFF = dotText;
        this.LJI = i2;
        this.LJII = mobExtra;
        this.LJIIIIZZ = num;
    }
}
