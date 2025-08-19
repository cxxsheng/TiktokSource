package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VWN, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VWN {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VWN)) {
            return false;
        }
        C0VWN c0vwn = (C0VWN) obj;
        return Intrinsics.areEqual(this.LIZ, c0vwn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vwn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vwn.LIZJ) && this.LIZLLL == c0vwn.LIZLLL && this.LJ == c0vwn.LJ && this.LJFF == c0vwn.LJFF && this.LJI == c0vwn.LJI && this.LJII == c0vwn.LJII;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogoutDetainMobParams(eventName=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(", periodTimes=");
        sb.append(this.LIZLLL);
        sb.append(", showCountInPeriod=");
        sb.append(this.LJ);
        sb.append(", maxCountInPeriod=");
        sb.append(this.LJFF);
        sb.append(", historyShowCount=");
        sb.append(this.LJI);
        sb.append(", period=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0VWN(String eventName, String str, String str2, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = i5;
    }
}
