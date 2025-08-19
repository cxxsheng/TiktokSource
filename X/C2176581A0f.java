package X;

import android.text.TextUtils;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch;
import com.byted.mgl.merge.service.model.BdpLatLng;
import com.byted.mgl.merge.service.model.BdpLocator;
import com.byted.mgl.merge.service.model.BdpPoiInfo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2176581A0f implements BdpLocator.ISearchTask, PoiSearch.OnPoiSearchListener {
    public final int LIZ;
    public final BdpLocator.PoiResultCallback LIZIZ;
    public volatile boolean LIZJ;

    @Override // com.byted.mgl.merge.service.model.BdpLocator.ISearchTask
    public final void cancel() {
        this.LIZJ = true;
    }

    @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
    public final void onPoiItemSearched(PoiItem poiItem, int i) {
        Intrinsics.checkNotNullParameter(poiItem, "poiItem");
    }

    @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
    public final void onPoiSearched(PoiResult poiResult, int i) {
        BdpLocator.PoiResultCallback poiResultCallback;
        String provinceName;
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
                        if (!TextUtils.isEmpty(next.getSnippet())) {
                            provinceName = next.getSnippet();
                        } else {
                            provinceName = next.getProvinceName();
                        }
                        bdpPoiInfo.poiAddress = provinceName;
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

    public C2176581A0f(C1A0M c1a0m, BdpLatLng bdpLatLng, int i, int i2, int i3, BdpLocator.PoiResultCallback poiResultCallback) {
        this.LIZ = i;
        this.LIZIZ = poiResultCallback;
        if (bdpLatLng != null) {
            double d = bdpLatLng.latitude;
            double d2 = bdpLatLng.longitude;
            PoiSearch.Query query = new PoiSearch.Query("", "", null);
            query.setPageSize(i);
            query.setPageNum(i2);
            PoiSearch poiSearch = new PoiSearch(c1a0m.LIZ, query);
            poiSearch.setBound(new PoiSearch.SearchBound(new LatLonPoint(d, d2), i3));
            poiSearch.setOnPoiSearchListener(this);
            poiSearch.searchPOIAsyn();
        }
    }
}
