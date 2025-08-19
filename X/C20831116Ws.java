package X;

import com.ss.android.ugc.aweme.poi.IPoiSearchService;
import com.ss.android.ugc.aweme.poi.bean.PoiCpsInfo;
import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20831116Ws {
    public final IPoiSearchService.ResultType LIZ;
    public final PoiStruct LIZIZ;
    public final PoiCpsInfo LIZJ;
    public final C1490100olp LIZLLL;
    public final int LJ;
    public final SearchTab LJFF;
    public final String LJI;
    public final Map<String, String> LJII;
    public final Map<String, String> LJIIIIZZ;
    public final Map<String, String> LJIIIZ;
    public final String LJIIJ;
    public final Map<String, Object> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20831116Ws)) {
            return false;
        }
        C20831116Ws c20831116Ws = (C20831116Ws) obj;
        return this.LIZ == c20831116Ws.LIZ && Intrinsics.areEqual(this.LIZIZ, c20831116Ws.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20831116Ws.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20831116Ws.LIZLLL) && this.LJ == c20831116Ws.LJ && this.LJFF == c20831116Ws.LJFF && Intrinsics.areEqual(this.LJI, c20831116Ws.LJI) && Intrinsics.areEqual(this.LJII, c20831116Ws.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20831116Ws.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20831116Ws.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20831116Ws.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20831116Ws.LJIIJJI);
    }

    public final int hashCode() {
        IPoiSearchService.ResultType resultType = this.LIZ;
        int iHashCode = (resultType == null ? 0 : resultType.hashCode()) * 31;
        PoiStruct poiStruct = this.LIZIZ;
        int iHashCode2 = (iHashCode + (poiStruct == null ? 0 : poiStruct.hashCode())) * 31;
        PoiCpsInfo poiCpsInfo = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (poiCpsInfo == null ? 0 : poiCpsInfo.hashCode())) * 31;
        C1490100olp c1490100olp = this.LIZLLL;
        int iHashCode4 = (((((iHashCode3 + (c1490100olp == null ? 0 : c1490100olp.hashCode())) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode5 = (((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        Map<String, String> map = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map3 = this.LJIIJJI;
        return iHashCode8 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        return "PoiChangeParams(type=" + this.LIZ + ", poiStruct=" + this.LIZIZ + ", cpsInfo=" + this.LIZJ + ", poiListInfo=" + this.LIZLLL + ", searchTabId=" + this.LJ + ", searchTab=" + this.LJFF + ", searchRegionType=" + this.LJI + ", eventParams=" + this.LJII + ", publishParams=" + this.LJIIIIZZ + ", selectParams=" + this.LJIIIZ + ", scenes=" + this.LJIIJ + ", lynxCacheMap=" + this.LJIIJJI + ')';
    }

    public C20831116Ws(IPoiSearchService.ResultType resultType, PoiStruct poiStruct, PoiCpsInfo poiCpsInfo, C1490100olp c1490100olp, int i, SearchTab searchTab, String str, Map<String, String> eventParams, Map<String, String> map, Map<String, String> map2, String str2, Map<String, ? extends Object> map3) {
        Intrinsics.checkNotNullParameter(searchTab, "searchTab");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        this.LIZ = resultType;
        this.LIZIZ = poiStruct;
        this.LIZJ = poiCpsInfo;
        this.LIZLLL = c1490100olp;
        this.LJ = i;
        this.LJFF = searchTab;
        this.LJI = str;
        this.LJII = eventParams;
        this.LJIIIIZZ = map;
        this.LJIIIZ = map2;
        this.LJIIJ = str2;
        this.LJIIJJI = map3;
    }
}
