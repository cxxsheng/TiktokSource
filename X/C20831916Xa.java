package X;

import com.ss.android.ugc.aweme.poi.model.PoiActivityStruct;
import com.ss.android.ugc.aweme.poi.model.SearchPOI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Xa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20831916Xa {
    public static final SearchPOI LJIIL = new SearchPOI();
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final C16XU LJ;
    public final String LJFF;
    public final SearchPOI LJI;
    public final int LJII;
    public final List<C16XU> LJIIIIZZ;
    public final PoiActivityStruct LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20831916Xa)) {
            return false;
        }
        C20831916Xa c20831916Xa = (C20831916Xa) obj;
        return this.LIZ == c20831916Xa.LIZ && this.LIZIZ == c20831916Xa.LIZIZ && this.LIZJ == c20831916Xa.LIZJ && this.LIZLLL == c20831916Xa.LIZLLL && Intrinsics.areEqual(this.LJ, c20831916Xa.LJ) && Intrinsics.areEqual(this.LJFF, c20831916Xa.LJFF) && Intrinsics.areEqual(this.LJI, c20831916Xa.LJI) && this.LJII == c20831916Xa.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c20831916Xa.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20831916Xa.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20831916Xa.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20831916Xa.LJIIJJI);
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        C16XU c16xu = this.LJ;
        int iHashCode = (((((((((i + (c16xu == null ? 0 : c16xu.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        PoiActivityStruct poiActivityStruct = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (poiActivityStruct == null ? 0 : poiActivityStruct.hashCode())) * 31;
        String str = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIJJI;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "RecommendData(isRecommendEnable=" + this.LIZ + ", isSuccess=" + this.LIZIZ + ", hasGuessTag=" + this.LIZJ + ", hasLocationStickerInsert=" + this.LIZLLL + ", defaultSelectedPoi=" + this.LJ + ", defaultSelectedRule=" + this.LJFF + ", result=" + this.LJI + ", responseCount=" + this.LJII + ", items=" + this.LJIIIIZZ + ", activityInfo=" + this.LJIIIZ + ", tickerId=" + this.LJIIJ + ", mvThemeId=" + this.LJIIJJI + ')';
    }

    public C20831916Xa(boolean z, boolean z2, boolean z3, boolean z4, C16XU c16xu, String defaultSelectedRule, SearchPOI result, int i, List<C16XU> items, PoiActivityStruct poiActivityStruct, String str, String str2) {
        Intrinsics.checkNotNullParameter(defaultSelectedRule, "defaultSelectedRule");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = c16xu;
        this.LJFF = defaultSelectedRule;
        this.LJI = result;
        this.LJII = i;
        this.LJIIIIZZ = items;
        this.LJIIIZ = poiActivityStruct;
        this.LJIIJ = str;
        this.LJIIJJI = str2;
    }
}
