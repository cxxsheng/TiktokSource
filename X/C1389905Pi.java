package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1389905Pi implements InterfaceC1390105Pk {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final long LJI = System.currentTimeMillis();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389905Pi)) {
            return false;
        }
        C1389905Pi c1389905Pi = (C1389905Pi) obj;
        return Intrinsics.areEqual(this.LIZ, c1389905Pi.LIZ) && this.LIZIZ == c1389905Pi.LIZIZ && this.LIZJ == c1389905Pi.LIZJ && this.LIZLLL == c1389905Pi.LIZLLL && this.LJ == c1389905Pi.LJ && Intrinsics.areEqual(this.LJFF, c1389905Pi.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((((((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenReward(appId=");
        sb.append(this.LIZ);
        sb.append(", startId=");
        sb.append(this.LIZIZ);
        sb.append(", rewardId=");
        sb.append(this.LIZJ);
        sb.append(", rewardCount=");
        sb.append(this.LIZLLL);
        sb.append(", rewardDiamonds=");
        sb.append(this.LJ);
        sb.append(", rewardName=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1389905Pi(int i, int i2, int i3, String str, long j, String str2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = str2;
    }
}
