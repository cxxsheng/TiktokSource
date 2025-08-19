package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.amap.api.col.s.bt;
import com.amap.api.col.s.t;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IPoiSearch;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes41.dex */
public final class bd implements IPoiSearch {
    public static HashMap<Integer, PoiResult> i;
    public PoiSearch.SearchBound a;
    public PoiSearch.Query b;
    public Context c;
    public PoiSearch.OnPoiSearchListener d;
    public String e = "zh-CN";
    public PoiSearch.Query f;
    public PoiSearch.SearchBound g;
    public int h;
    public Handler j;

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiSearch.SearchBound getBound() {
        return this.a;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final String getLanguage() {
        return this.e;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiSearch.Query getQuery() {
        return this.b;
    }

    private boolean b() {
        PoiSearch.SearchBound bound = getBound();
        if (bound == null || !bound.getShape().equals("Bound")) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void searchPOIAsyn() {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.bd.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    t.h hVar;
                    Message messageObtainMessage = bd.this.j.obtainMessage();
                    messageObtainMessage.arg1 = 6;
                    messageObtainMessage.what = 600;
                    Bundle bundle = new Bundle();
                    PoiResult poiResultSearchPOI = null;
                    try {
                        try {
                            poiResultSearchPOI = bd.this.searchPOI();
                            bundle.putInt("errorCode", 1000);
                            hVar = new t.h();
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                            hVar = new t.h();
                        }
                        hVar.b = bd.this.d;
                        hVar.a = poiResultSearchPOI;
                        messageObtainMessage.obj = hVar;
                        messageObtainMessage.setData(bundle);
                        bd.this.j.sendMessage(messageObtainMessage);
                    } catch (Throwable th) {
                        t.h hVar2 = new t.h();
                        hVar2.b = bd.this.d;
                        hVar2.a = poiResultSearchPOI;
                        messageObtainMessage.obj = hVar2;
                        messageObtainMessage.setData(bundle);
                        bd.this.j.sendMessage(messageObtainMessage);
                        throw th;
                    }
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private boolean a() {
        PoiSearch.Query query = this.b;
        if (query == null) {
            return false;
        }
        if (i.a(query.getQueryString()) && i.a(this.b.getCategory())) {
            return false;
        }
        return true;
    }

    private boolean c() {
        PoiSearch.SearchBound bound = getBound();
        if (bound != null) {
            if (bound.getShape().equals("Bound")) {
                if (bound.getCenter() == null) {
                    return false;
                }
                return true;
            }
            if (bound.getShape().equals("Polygon")) {
                List<LatLonPoint> polyGonList = bound.getPolyGonList();
                if (polyGonList == null || polyGonList.size() == 0) {
                    return false;
                }
                for (int i2 = 0; i2 < polyGonList.size(); i2++) {
                    if (polyGonList.get(i2) == null) {
                        return false;
                    }
                }
                return true;
            }
            if (bound.getShape().equals("Rectangle")) {
                LatLonPoint lowerLeft = bound.getLowerLeft();
                LatLonPoint upperRight = bound.getUpperRight();
                if (lowerLeft == null || upperRight == null || lowerLeft.getLatitude() >= upperRight.getLatitude() || lowerLeft.getLongitude() >= upperRight.getLongitude()) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiResult searchPOI() throws AMapException {
        PoiSearch.SearchBound searchBoundClone;
        try {
            r.a(this.c);
            if (!b() && !a()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (c()) {
                PoiSearch.Query query = this.b;
                if (query != null) {
                    if ((!query.queryEquals(this.f) && this.a == null) || (!this.b.queryEquals(this.f) && !this.a.equals(this.g))) {
                        this.h = 0;
                        this.f = this.b.m199clone();
                        PoiSearch.SearchBound searchBound = this.a;
                        if (searchBound != null) {
                            this.g = searchBound.m200clone();
                        }
                        HashMap<Integer, PoiResult> map = i;
                        if (map != null) {
                            map.clear();
                        }
                    }
                    PoiSearch.SearchBound searchBound2 = this.a;
                    if (searchBound2 != null) {
                        searchBoundClone = searchBound2.m200clone();
                    } else {
                        searchBoundClone = null;
                    }
                    ah.a().a(this.b.getQueryString());
                    this.b.setPageNum(ah.a().k(this.b.getPageNum()));
                    this.b.setPageSize(ah.a().l(this.b.getPageSize()));
                    if (this.h == 0) {
                        PoiResult poiResultB = new z(this.c, new ac(this.b.m199clone(), searchBoundClone)).b();
                        a(poiResultB);
                        return poiResultB;
                    }
                    PoiResult poiResultA = a(this.b.getPageNum());
                    if (poiResultA == null) {
                        PoiResult poiResultB2 = new z(this.c, new ac(this.b.m199clone(), searchBoundClone)).b();
                        i.put(Integer.valueOf(this.b.getPageNum()), poiResultB2);
                        return poiResultB2;
                    }
                    return poiResultA;
                }
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e) {
            i.a(e, "PoiSearch", "searchPOI");
            throw new AMapException(e.getErrorMessage());
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setBound(PoiSearch.SearchBound searchBound) {
        this.a = searchBound;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setOnPoiSearchListener(PoiSearch.OnPoiSearchListener onPoiSearchListener) {
        this.d = onPoiSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setQuery(PoiSearch.Query query) {
        this.b = query;
    }

    private boolean b(int i2) {
        if (i2 <= this.h && i2 >= 0) {
            return true;
        }
        return false;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void searchPOIIdAsyn(final String str) {
        ao.a().a(new Runnable() { // from class: com.amap.api.col.s.bd.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                t.g gVar;
                Message messageObtainMessage = t.a().obtainMessage();
                messageObtainMessage.arg1 = 6;
                messageObtainMessage.what = 602;
                Bundle bundle = new Bundle();
                PoiItem poiItemSearchPOIId = null;
                try {
                    try {
                        poiItemSearchPOIId = bd.this.searchPOIId(str);
                        bundle.putInt("errorCode", 1000);
                        gVar = new t.g();
                    } catch (AMapException e) {
                        i.a(e, "PoiSearch", "searchPOIIdAsyn");
                        bundle.putInt("errorCode", e.getErrorCode());
                        gVar = new t.g();
                    }
                    gVar.b = bd.this.d;
                    gVar.a = poiItemSearchPOIId;
                    messageObtainMessage.obj = gVar;
                    messageObtainMessage.setData(bundle);
                    bd.this.j.sendMessage(messageObtainMessage);
                } catch (Throwable th) {
                    t.g gVar2 = new t.g();
                    gVar2.b = bd.this.d;
                    gVar2.a = poiItemSearchPOIId;
                    messageObtainMessage.obj = gVar2;
                    messageObtainMessage.setData(bundle);
                    bd.this.j.sendMessage(messageObtainMessage);
                    throw th;
                }
            }
        });
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setLanguage(String str) {
        if ("en".equals(str)) {
            this.e = "en";
        } else {
            this.e = "zh-CN";
        }
    }

    private PoiResult a(int i2) {
        if (b(i2)) {
            return i.get(Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("page out of range");
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiItem searchPOIId(String str) {
        PoiSearch.Query queryClone;
        r.a(this.c);
        PoiSearch.Query query = this.b;
        if (query != null) {
            queryClone = query.m199clone();
        } else {
            queryClone = null;
        }
        return new y(this.c, str, queryClone).b();
    }

    private void a(PoiResult poiResult) {
        int i2;
        i = new HashMap<>();
        PoiSearch.Query query = this.b;
        if (query != null && poiResult != null && (i2 = this.h) > 0 && i2 > query.getPageNum()) {
            i.put(Integer.valueOf(this.b.getPageNum()), poiResult);
        }
    }

    public bd(Context context, PoiSearch.Query query) throws AMapException {
        bu buVarA = bt.a(context, h.a(false));
        if (buVarA.a == bt.c.SuccessCode) {
            this.c = context.getApplicationContext();
            setQuery(query);
            this.j = t.a();
            return;
        }
        String str = buVarA.b;
        throw new AMapException(str, 1, str, buVarA.a.a());
    }
}
