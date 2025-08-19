package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.amap.api.col.s.bt;
import com.amap.api.col.s.t;
import com.amap.api.services.busline.BusStationQuery;
import com.amap.api.services.busline.BusStationResult;
import com.amap.api.services.busline.BusStationSearch;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IBusStationSearch;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* loaded from: classes41.dex */
public final class aw implements IBusStationSearch {
    public Context a;
    public BusStationSearch.OnBusStationSearchListener b;
    public BusStationQuery c;
    public BusStationQuery d;
    public ArrayList<BusStationResult> e = new ArrayList<>();
    public int f;
    public Handler g;

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final BusStationQuery getQuery() {
        return this.c;
    }

    private boolean a() {
        BusStationQuery busStationQuery = this.c;
        if (busStationQuery == null || i.a(busStationQuery.getQueryString())) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final void searchBusStationAsyn() {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.aw.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = t.a().obtainMessage();
                    try {
                        try {
                            messageObtainMessage.arg1 = 7;
                            t.b bVar = new t.b();
                            bVar.b = aw.this.b;
                            messageObtainMessage.obj = bVar;
                            BusStationResult busStationResultSearchBusStation = aw.this.searchBusStation();
                            messageObtainMessage.what = 1000;
                            bVar.a = busStationResultSearchBusStation;
                        } catch (AMapException e) {
                            messageObtainMessage.what = e.getErrorCode();
                        }
                    } finally {
                        aw.this.g.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final BusStationResult searchBusStation() throws AMapException {
        try {
            r.a(this.a);
            if (a()) {
                if (!this.c.weakEquals(this.d)) {
                    this.d = this.c.m195clone();
                    this.f = 0;
                    ArrayList<BusStationResult> arrayList = this.e;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                }
                if (this.f == 0) {
                    BusStationResult busStationResult = (BusStationResult) new d(this.a, this.c).b();
                    this.f = busStationResult.getPageCount();
                    a(busStationResult);
                    return busStationResult;
                }
                BusStationResult busStationResultB = b(this.c.getPageNumber());
                if (busStationResultB == null) {
                    BusStationResult busStationResult2 = (BusStationResult) new d(this.a, this.c).b();
                    this.e.set(this.c.getPageNumber(), busStationResult2);
                    return busStationResult2;
                }
                return busStationResultB;
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e) {
            i.a(e, "BusStationSearch", "searchBusStation");
            throw new AMapException(e.getErrorMessage());
        } catch (Throwable th) {
            i.a(th, "BusStationSearch", "searchBusStation");
            return null;
        }
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final void setOnBusStationSearchListener(BusStationSearch.OnBusStationSearchListener onBusStationSearchListener) {
        this.b = onBusStationSearchListener;
    }

    private boolean a(int i) {
        if (i <= this.f && i >= 0) {
            return true;
        }
        return false;
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final void setQuery(BusStationQuery busStationQuery) {
        if (!busStationQuery.weakEquals(this.c)) {
            this.c = busStationQuery;
        }
    }

    private BusStationResult b(int i) {
        if (a(i)) {
            return this.e.get(i);
        }
        throw new IllegalArgumentException("page out of range");
    }

    private void a(BusStationResult busStationResult) {
        int i;
        this.e = new ArrayList<>();
        int i2 = 0;
        while (true) {
            i = this.f;
            if (i2 > i) {
                break;
            }
            this.e.add(null);
            i2++;
        }
        if (i > 0) {
            this.e.set(this.c.getPageNumber(), busStationResult);
        }
    }

    public aw(Context context, BusStationQuery busStationQuery) throws AMapException {
        bu buVarA = bt.a(context, h.a(false));
        if (buVarA.a == bt.c.SuccessCode) {
            this.a = context.getApplicationContext();
            this.c = busStationQuery;
            this.g = t.a();
            return;
        }
        String str = buVarA.b;
        throw new AMapException(str, 1, str, buVarA.a.a());
    }
}
