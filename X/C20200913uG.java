package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13uG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20200913uG {
    public final String LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;
    public String LJI;
    public String LJII;

    public C20200913uG() {
        this(null, 0, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20200913uG)) {
            return false;
        }
        C20200913uG c20200913uG = (C20200913uG) obj;
        return Intrinsics.areEqual(this.LIZ, c20200913uG.LIZ) && this.LIZIZ == c20200913uG.LIZIZ && this.LIZJ == c20200913uG.LIZJ && this.LIZLLL == c20200913uG.LIZLLL && this.LJ == c20200913uG.LJ && this.LJFF == c20200913uG.LJFF && Intrinsics.areEqual(this.LJI, c20200913uG.LJI) && Intrinsics.areEqual(this.LJII, c20200913uG.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        long j = this.LJFF;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LJI;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoSafetyMobParam(eventType=");
        sb.append(this.LIZ);
        sb.append(", pageType=");
        sb.append(this.LIZIZ);
        sb.append(", videoSafetyType=");
        sb.append(this.LIZJ);
        sb.append(", currentIsNotFeedCurrent=");
        sb.append(this.LIZLLL);
        sb.append(", checkItemCount=");
        sb.append(this.LJ);
        sb.append(", dyqLive=");
        sb.append(this.LJFF);
        sb.append(", reason=");
        sb.append(this.LJI);
        sb.append(", aid=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20200913uG(String str, int i, int i2) {
        long j;
        str = (i2 & 1) != 0 ? null : str;
        i = (i2 & 2) != 0 ? 0 : i;
        if ((i2 & 32) != 0) {
            j = -1;
        } else {
            j = 0;
        }
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = j;
        this.LJI = null;
        this.LJII = null;
    }
}
