package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CCE, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CCE {
    public Integer LJ;
    public String LIZ = "";
    public boolean LIZIZ = false;
    public boolean LIZJ = false;
    public boolean LIZLLL = false;
    public final long LJFF = 0;
    public long LJI = 0;
    public long LJII = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1CCE)) {
            return false;
        }
        C1CCE c1cce = (C1CCE) obj;
        return Intrinsics.areEqual(this.LIZ, c1cce.LIZ) && this.LIZIZ == c1cce.LIZIZ && this.LIZJ == c1cce.LIZJ && this.LIZLLL == c1cce.LIZLLL && Intrinsics.areEqual(this.LJ, c1cce.LJ) && this.LJFF == c1cce.LJFF && this.LJI == c1cce.LJI && this.LJII == c1cce.LJII;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Integer num = this.LJ;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJII;
        return i2 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTWebPluginInfo(pluginId=");
        sb.append(this.LIZ);
        sb.append(", isPreCreated=");
        sb.append(this.LIZIZ);
        sb.append(", isUsed=");
        sb.append(this.LIZJ);
        sb.append(", isDestroyed=");
        sb.append(this.LIZLLL);
        sb.append(", requestId=");
        sb.append(this.LJ);
        sb.append(", pluginStartCreateTimestamp=");
        sb.append(this.LJFF);
        sb.append(", pluginCreatedTimestamp=");
        sb.append(this.LJI);
        sb.append(", surfaceCreatedTimestamp=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1CCE(Integer num) {
        this.LJ = num;
    }
}
