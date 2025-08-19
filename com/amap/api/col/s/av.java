package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.amap.api.col.s.bt;
import com.amap.api.col.s.t;
import com.amap.api.services.busline.BusLineQuery;
import com.amap.api.services.busline.BusLineResult;
import com.amap.api.services.busline.BusLineSearch;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IBusLineSearch;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* loaded from: classes41.dex */
public final class av implements IBusLineSearch {
    public Context a;
    public BusLineSearch.OnBusLineSearchListener b;
    public BusLineQuery c;
    public BusLineQuery d;
    public int e;
    public ArrayList<BusLineResult> f = new ArrayList<>();
    public Handler g;

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final BusLineQuery getQuery() {
        return this.c;
    }

    private boolean a() {
        BusLineQuery busLineQuery = this.c;
        if (busLineQuery == null || i.a(busLineQuery.getQueryString())) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final void searchBusLineAsyn() {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.av.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = t.a().obtainMessage();
                    try {
                        try {
                            messageObtainMessage.arg1 = 3;
                            messageObtainMessage.what = 1000;
                            t.a aVar = new t.a();
                            messageObtainMessage.obj = aVar;
                            aVar.b = av.this.b;
                            aVar.a = av.this.searchBusLine();
                        } catch (AMapException e) {
                            messageObtainMessage.what = e.getErrorCode();
                        }
                    } finally {
                        av.this.g.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final BusLineResult searchBusLine() throws AMapException {
        try {
            r.a(this.a);
            if (this.d != null && a()) {
                if (!this.c.weakEquals(this.d)) {
                    this.d = this.c.m194clone();
                    this.e = 0;
                    ArrayList<BusLineResult> arrayList = this.f;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                }
                if (this.e == 0) {
                    BusLineResult busLineResult = (BusLineResult) new d(this.a, this.c.m194clone()).b();
                    a(busLineResult);
                    return busLineResult;
                }
                BusLineResult busLineResultB = b(this.c.getPageNumber());
                if (busLineResultB == null) {
                    BusLineResult busLineResult2 = (BusLineResult) new d(this.a, this.c).b();
                    this.f.set(this.c.getPageNumber(), busLineResult2);
                    return busLineResult2;
                }
                return busLineResultB;
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e) {
            i.a(e, "BusLineSearch", "searchBusLine");
            throw new AMapException(e.getErrorMessage());
        }
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final void setOnBusLineSearchListener(BusLineSearch.OnBusLineSearchListener onBusLineSearchListener) {
        this.b = onBusLineSearchListener;
    }

    private boolean a(int i) {
        if (i < this.e && i >= 0) {
            return true;
        }
        return false;
    }

    private BusLineResult b(int i) {
        if (a(i)) {
            return this.f.get(i);
        }
        throw new IllegalArgumentException("page out of range");
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final void setQuery(BusLineQuery busLineQuery) {
        if (!this.c.weakEquals(busLineQuery)) {
            this.c = busLineQuery;
            this.d = busLineQuery.m194clone();
        }
    }

    private void a(BusLineResult busLineResult) {
        int i;
        this.f = new ArrayList<>();
        int i2 = 0;
        while (true) {
            i = this.e;
            if (i2 >= i) {
                break;
            }
            this.f.add(null);
            i2++;
        }
        if (i >= 0 && a(this.c.getPageNumber())) {
            this.f.set(this.c.getPageNumber(), busLineResult);
        }
    }

    public av(Context context, BusLineQuery busLineQuery) throws AMapException {
        this.g = null;
        bu buVarA = bt.a(context, h.a(false));
        if (buVarA.a == bt.c.SuccessCode) {
            this.a = context.getApplicationContext();
            this.c = busLineQuery;
            if (busLineQuery != null) {
                this.d = busLineQuery.m194clone();
            }
            this.g = t.a();
            return;
        }
        String str = buVarA.b;
        throw new AMapException(str, 1, str, buVarA.a.a());
    }
}
