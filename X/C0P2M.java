package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2M, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2M {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public int LJFF;
    public int LJI;
    public String LJII;

    public C0P2M() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0P2M)) {
            return false;
        }
        C0P2M c0p2m = (C0P2M) obj;
        return Intrinsics.areEqual(this.LIZ, c0p2m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0p2m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0p2m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0p2m.LIZLLL) && Intrinsics.areEqual(this.LJ, c0p2m.LJ) && this.LJFF == c0p2m.LJFF && this.LJI == c0p2m.LJI && Intrinsics.areEqual(this.LJII, c0p2m.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str6 = this.LJII;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRTCEngineConfig(rtcAppId=");
        sb.append(this.LIZ);
        sb.append(", rtcChannelId=");
        sb.append(this.LIZIZ);
        sb.append(", rtcAppSign=");
        sb.append(this.LIZJ);
        sb.append(", rtcToken=");
        sb.append(this.LIZLLL);
        sb.append(", rtcUserId=");
        sb.append(this.LJ);
        sb.append(", rtcUserIdMode=");
        sb.append(this.LJFF);
        sb.append(", rtcVendor=");
        sb.append(this.LJI);
        sb.append(", userId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0P2M(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = 0;
        this.LJI = 0;
        this.LJII = null;
    }
}
