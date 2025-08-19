package X;

import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.SuggestionCity;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpPoiInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2176551A0c implements BdpLocator.ISearchTask, PoiSearch.OnPoiSearchListener {
    public final BdpLatLng LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final BdpLocator.PoiResultCallback LJ;
    public String LJFF;
    public volatile boolean LJI;
    public final /* synthetic */ C1A0N LJII;

    @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator.ISearchTask
    public final void cancel() {
        this.LJI = true;
    }

    @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
    public final void onPoiItemSearched(PoiItem poiItem, int i) {
        Intrinsics.checkNotNullParameter(poiItem, "poiItem");
    }

    @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
    public final void onPoiSearched(PoiResult poiResult, int i) {
        List<SuggestionCity> searchSuggestionCitys;
        if (!this.LJI) {
            if (poiResult != null && i == 1000) {
                ArrayList<PoiItem> pois = poiResult.getPois();
                if ((pois == null || pois.isEmpty()) && TextUtils.isEmpty(this.LJFF) && (searchSuggestionCitys = poiResult.getSearchSuggestionCitys()) != null && !searchSuggestionCitys.isEmpty() && !this.LJI) {
                    LIZ(this.LIZ, this.LIZIZ, searchSuggestionCitys.get(0).getCityName(), this.LIZJ, this.LIZLLL);
                    return;
                }
                ArrayList arrayList = new ArrayList(this.LIZJ);
                if (pois != null && !pois.isEmpty()) {
                    Iterator<PoiItem> it = poiResult.getPois().iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        PoiItem next = it.next();
                        BdpPoiInfo bdpPoiInfo = new BdpPoiInfo();
                        bdpPoiInfo.poiName = next.getTitle();
                        LatLonPoint latLonPoint = next.getLatLonPoint();
                        bdpPoiInfo.latLng = new BdpLatLng(latLonPoint.getLatitude(), latLonPoint.getLongitude());
                        bdpPoiInfo.distanceInMeter = next.getDistance();
                        C1A0N c1a0n = this.LJII;
                        Intrinsics.checkNotNull(next);
                        c1a0n.getClass();
                        bdpPoiInfo.poiAddress = C1A0N.LIZIZ(next);
                        arrayList.add(bdpPoiInfo);
                    }
                }
                if (!this.LJI) {
                    this.LJ.onSucceed(arrayList);
                    return;
                }
                return;
            }
            this.LJ.onFailed();
        }
    }

    public final void LIZ(BdpLatLng bdpLatLng, String str, String str2, int i, int i2) {
        this.LJFF = str2;
        PoiSearch.Query query = new PoiSearch.Query(str, "", str2);
        query.setPageSize(i);
        if (bdpLatLng != null) {
            query.setLocation(new LatLonPoint(bdpLatLng.latitude, bdpLatLng.longitude));
        }
        query.setPageNum(i2);
        query.setDistanceSort(false);
        try {
            PoiSearch poiSearch = new PoiSearch(this.LJII.LIZ, query);
            poiSearch.setOnPoiSearchListener(this);
            poiSearch.searchPOIAsyn();
        } catch (AMapException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.loc2.bdp117", "dosea", "com/amap/api/services/core/AMapException", ProfileManager.VERSION);
            BdpLogger.e("BdpLocatorAwemeImpl", e.getErrorMessage());
        }
    }

    public C2176551A0c(C1A0N c1a0n, BdpLatLng bdpLatLng, String keyword, String str, int i, int i2, BdpLocator.PoiResultCallback callback) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJII = c1a0n;
        this.LIZ = bdpLatLng;
        this.LIZIZ = keyword;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = callback;
        LIZ(bdpLatLng, keyword, str, i, i2);
    }
}
