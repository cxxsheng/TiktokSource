package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mtg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587130Mtg {
    public final boolean LIZ;
    public final String LIZIZ;
    public final ECHybridNetworkVO LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final Throwable LJI;
    public final long LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C587130Mtg)) {
            return false;
        }
        C587130Mtg c587130Mtg = (C587130Mtg) obj;
        return this.LIZ == c587130Mtg.LIZ && Intrinsics.areEqual(this.LIZIZ, c587130Mtg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c587130Mtg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c587130Mtg.LIZLLL) && this.LJ == c587130Mtg.LJ && Intrinsics.areEqual(this.LJFF, c587130Mtg.LJFF) && Intrinsics.areEqual(this.LJI, c587130Mtg.LJI) && this.LJII == c587130Mtg.LJII;
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        ECHybridNetworkVO eCHybridNetworkVO = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (eCHybridNetworkVO == null ? 0 : eCHybridNetworkVO.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Throwable th = this.LJI;
        int iHashCode4 = (iHashCode3 + (th != null ? th.hashCode() : 0)) * 31;
        long j = this.LJII;
        return iHashCode4 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return ECHybridGsonUtilKt.toJSONString(this);
    }

    public /* synthetic */ C587130Mtg(boolean z, String str, ECHybridNetworkVO eCHybridNetworkVO, String str2, String str3, Throwable th) {
        this(z, str, eCHybridNetworkVO, str2, false, str3, th, System.currentTimeMillis());
    }

    public C587130Mtg(boolean z, String apiKey, ECHybridNetworkVO eCHybridNetworkVO, String requestKey, boolean z2, String str, Throwable th, long j) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        this.LIZ = z;
        this.LIZIZ = apiKey;
        this.LIZJ = eCHybridNetworkVO;
        this.LIZLLL = requestKey;
        this.LJ = z2;
        this.LJFF = str;
        this.LJI = th;
        this.LJII = j;
    }
}
