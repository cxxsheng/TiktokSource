package X;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpPoiInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2176561A0d implements BdpLocator.ISearchTask, PoiSearch.OnPoiSearchListener {
    public final int LIZ;
    public final BdpLocator.PoiResultCallback LIZIZ;
    public volatile boolean LIZJ;
    public final /* synthetic */ C1A0N LIZLLL;

    @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator.ISearchTask
    public final void cancel() {
        this.LIZJ = true;
    }

    @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
    public final void onPoiItemSearched(PoiItem poiItem, int i) {
        Intrinsics.checkNotNullParameter(poiItem, "poiItem");
    }

    @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
    public final void onPoiSearched(PoiResult poiResult, int i) {
        ArrayList<PoiItem> pois;
        BdpLocator.PoiResultCallback poiResultCallback;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPoiSearched poiResult:");
        if (poiResult != null) {
            pois = poiResult.getPois();
        } else {
            pois = null;
        }
        sb.append(pois);
        sb.append(" isCancel ");
        sb.append(this.LIZJ);
        sb.append(" code ");
        sb.append(i);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("BdpLocatorAwemeImpl", objArr);
        if (!this.LIZJ) {
            if (poiResult != null && i == 1000) {
                ArrayList arrayList = new ArrayList(this.LIZ);
                if (poiResult.getPois() != null) {
                    Iterator<PoiItem> it = poiResult.getPois().iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        PoiItem next = it.next();
                        BdpPoiInfo bdpPoiInfo = new BdpPoiInfo();
                        bdpPoiInfo.poiName = next.getTitle();
                        LatLonPoint latLonPoint = next.getLatLonPoint();
                        bdpPoiInfo.latLng = new BdpLatLng(latLonPoint.getLatitude(), latLonPoint.getLongitude());
                        bdpPoiInfo.distanceInMeter = next.getDistance();
                        C1A0N c1a0n = this.LIZLLL;
                        Intrinsics.checkNotNull(next);
                        c1a0n.getClass();
                        bdpPoiInfo.poiAddress = C1A0N.LIZIZ(next);
                        arrayList.add(bdpPoiInfo);
                    }
                }
                if (!this.LIZJ && (poiResultCallback = this.LIZIZ) != null) {
                    poiResultCallback.onSucceed(arrayList);
                    return;
                }
                return;
            }
            BdpLocator.PoiResultCallback poiResultCallback2 = this.LIZIZ;
            if (poiResultCallback2 != null) {
                poiResultCallback2.onFailed();
            }
        }
    }

    public C2176561A0d(C1A0N c1a0n, BdpLatLng bdpLatLng, int i, int i2, int i3, BdpLocator.PoiResultCallback poiResultCallback) {
        this.LIZLLL = c1a0n;
        this.LIZ = i;
        this.LIZIZ = poiResultCallback;
        if (bdpLatLng != null) {
            double d = bdpLatLng.latitude;
            double d2 = bdpLatLng.longitude;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doSearch latitude:");
            sb.append(d);
            sb.append(" longitude:");
            sb.append(d2);
            sb.append(" searchRadiusInMeters");
            sb.append(i3);
            BdpLogger.i("BdpLocatorAwemeImpl", StringBuilderCache.release(sb));
            PoiSearch.Query query = new PoiSearch.Query("", "", null);
            query.setPageSize(i);
            query.setPageNum(i2);
            query.setDistanceSort(false);
            try {
                PoiSearch poiSearch = new PoiSearch(c1a0n.LIZ, query);
                poiSearch.setBound(new PoiSearch.SearchBound(new LatLonPoint(d, d2), i3));
                poiSearch.setOnPoiSearchListener(this);
                poiSearch.searchPOIAsyn();
            } catch (AMapException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.loc2.bdp91", "dosea", "com/amap/api/services/core/AMapException", ProfileManager.VERSION);
                BdpLogger.e("BdpLocatorAwemeImpl", e.getErrorMessage());
            }
        }
    }
}
