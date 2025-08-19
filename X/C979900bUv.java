package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979900bUv {
    public final boolean LIZ;
    public final NearbyPageType LIZIZ;
    public final C979930bUy LIZJ;
    public final C979950bV0 LIZLLL;
    public final String LJ;
    public final List<Integer> LJFF;

    public C979900bUv() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C979900bUv)) {
            return false;
        }
        C979900bUv c979900bUv = (C979900bUv) obj;
        return this.LIZ == c979900bUv.LIZ && this.LIZIZ == c979900bUv.LIZIZ && Intrinsics.areEqual(this.LIZJ, c979900bUv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c979900bUv.LIZLLL) && Intrinsics.areEqual(this.LJ, c979900bUv.LJ) && Intrinsics.areEqual(this.LJFF, c979900bUv.LJFF);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<Integer> list = this.LJFF;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestParam(isColdStart=");
        sb.append(this.LIZ);
        sb.append(", pageType=");
        sb.append(this.LIZIZ);
        sb.append(", cityParams=");
        sb.append(this.LIZJ);
        sb.append(", transParams=");
        sb.append(this.LIZLLL);
        sb.append(", resourceTransInfo=");
        sb.append(this.LJ);
        sb.append(", requestResourceType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C979900bUv(NearbyPageType pageType) {
        String str;
        C979930bUy cityParams = C983380baX.LIZ(pageType);
        C979950bV0 transParams = C983380baX.LIZIZ(pageType, false);
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(pageType);
        if (c993790brKLJIIL != null) {
            str = c993790brKLJIIL.LJIIIZ;
        } else {
            str = null;
        }
        str = str == null ? "" : str;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(cityParams, "cityParams");
        Intrinsics.checkNotNullParameter(transParams, "transParams");
        this.LIZ = true;
        this.LIZIZ = pageType;
        this.LIZJ = cityParams;
        this.LIZLLL = transParams;
        this.LJ = str;
        this.LJFF = null;
    }
}
