package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.s.bt;
import com.amap.api.col.s.t;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IRoutePOISearch;
import com.amap.api.services.routepoisearch.RoutePOISearch;
import com.amap.api.services.routepoisearch.RoutePOISearchQuery;
import com.amap.api.services.routepoisearch.RoutePOISearchResult;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes41.dex */
public final class be implements IRoutePOISearch {
    public RoutePOISearchQuery a;
    public Context b;
    public RoutePOISearch.OnRoutePOISearchListener c;
    public Handler d;

    @Override // com.amap.api.services.interfaces.IRoutePOISearch
    public final RoutePOISearchQuery getQuery() {
        return this.a;
    }

    @Override // com.amap.api.services.interfaces.IRoutePOISearch
    public final void searchRoutePOIAsyn() {
        ao.a().a(new Runnable() { // from class: com.amap.api.col.s.be.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                t.j jVar;
                Message messageObtainMessage = be.this.d.obtainMessage();
                messageObtainMessage.arg1 = 14;
                Bundle bundle = new Bundle();
                RoutePOISearchResult routePOISearchResultSearchRoutePOI = null;
                try {
                    try {
                        routePOISearchResultSearchRoutePOI = be.this.searchRoutePOI();
                        bundle.putInt("errorCode", 1000);
                        jVar = new t.j();
                    } catch (AMapException e) {
                        bundle.putInt("errorCode", e.getErrorCode());
                        jVar = new t.j();
                    }
                    jVar.b = be.this.c;
                    jVar.a = routePOISearchResultSearchRoutePOI;
                    messageObtainMessage.obj = jVar;
                    messageObtainMessage.setData(bundle);
                    be.this.d.sendMessage(messageObtainMessage);
                } catch (Throwable th) {
                    t.j jVar2 = new t.j();
                    jVar2.b = be.this.c;
                    jVar2.a = routePOISearchResultSearchRoutePOI;
                    messageObtainMessage.obj = jVar2;
                    messageObtainMessage.setData(bundle);
                    be.this.d.sendMessage(messageObtainMessage);
                    throw th;
                }
            }
        });
    }

    private boolean a() {
        RoutePOISearchQuery routePOISearchQuery = this.a;
        if (routePOISearchQuery == null || routePOISearchQuery.getSearchType() == null) {
            return false;
        }
        if (this.a.getFrom() == null && this.a.getTo() == null && this.a.getPolylines() == null) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.services.interfaces.IRoutePOISearch
    public final RoutePOISearchResult searchRoutePOI() throws AMapException, CloneNotSupportedException {
        try {
            r.a(this.b);
            if (a()) {
                return new ak(this.b, this.a.m211clone()).b();
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e) {
            i.a(e, "RoutePOISearchCore", "searchRoutePOI");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRoutePOISearch
    public final void setQuery(RoutePOISearchQuery routePOISearchQuery) {
        this.a = routePOISearchQuery;
    }

    @Override // com.amap.api.services.interfaces.IRoutePOISearch
    public final void setRoutePOISearchListener(RoutePOISearch.OnRoutePOISearchListener onRoutePOISearchListener) {
        this.c = onRoutePOISearchListener;
    }

    public be(Context context, RoutePOISearchQuery routePOISearchQuery) throws AMapException {
        bu buVarA = bt.a(context, h.a(false));
        if (buVarA.a == bt.c.SuccessCode) {
            this.b = context;
            this.a = routePOISearchQuery;
            this.d = t.a();
            return;
        }
        String str = buVarA.b;
        throw new AMapException(str, 1, str, buVarA.a.a());
    }
}
