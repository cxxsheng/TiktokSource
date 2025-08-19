package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.amap.api.col.s.bt;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.DistrictSearch;
import com.amap.api.services.district.DistrictSearchQuery;
import com.amap.api.services.interfaces.IDistrictSearch;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;

/* loaded from: classes41.dex */
public final class az implements IDistrictSearch {
    public static HashMap<Integer, DistrictResult> f;
    public Context a;
    public DistrictSearchQuery b;
    public DistrictSearch.OnDistrictSearchListener c;
    public DistrictSearchQuery d;
    public int e;
    public Handler g;

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final DistrictSearchQuery getQuery() {
        return this.b;
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final void searchDistrictAnsy() {
        searchDistrictAsyn();
    }

    private boolean a() {
        if (this.b == null) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final void searchDistrictAsyn() {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.az.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = t.a().obtainMessage();
                    DistrictResult districtResult = new DistrictResult();
                    districtResult.setQuery(az.this.b);
                    try {
                        try {
                            districtResult = az.this.searchDistrict();
                            if (districtResult != null) {
                                districtResult.setAMapException(new AMapException());
                            }
                        } finally {
                            messageObtainMessage.arg1 = 4;
                            messageObtainMessage.obj = az.this.c;
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("result", districtResult);
                            messageObtainMessage.setData(bundle);
                            if (az.this.g != null) {
                                az.this.g.sendMessage(messageObtainMessage);
                            }
                        }
                    } catch (AMapException e) {
                        districtResult.setAMapException(e);
                        messageObtainMessage.arg1 = 4;
                        messageObtainMessage.obj = az.this.c;
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelable("result", districtResult);
                        messageObtainMessage.setData(bundle2);
                        if (az.this.g != null) {
                            az.this.g.sendMessage(messageObtainMessage);
                        }
                    } catch (Throwable th) {
                        i.a(th, "DistrictSearch", "searchDistrictAnsyThrowable");
                        messageObtainMessage.arg1 = 4;
                        messageObtainMessage.obj = az.this.c;
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("result", districtResult);
                        messageObtainMessage.setData(bundle3);
                        if (az.this.g != null) {
                            az.this.g.sendMessage(messageObtainMessage);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final DistrictResult searchDistrict() throws AMapException {
        int i;
        try {
            DistrictResult districtResult = new DistrictResult();
            r.a(this.a);
            if (!a()) {
                this.b = new DistrictSearchQuery();
            }
            districtResult.setQuery(this.b.m198clone());
            if (!this.b.weakEquals(this.d)) {
                this.e = 0;
                this.d = this.b.m198clone();
                HashMap<Integer, DistrictResult> map = f;
                if (map != null) {
                    map.clear();
                }
            }
            if (this.e == 0) {
                DistrictResult districtResultB = new k(this.a, this.b.m198clone()).b();
                if (districtResultB == null) {
                    return districtResultB;
                }
                this.e = districtResultB.getPageCount();
                a(districtResultB);
                return districtResultB;
            }
            DistrictResult districtResultA = a(this.b.getPageNum());
            if (districtResultA == null) {
                districtResultA = new k(this.a, this.b.m198clone()).b();
                DistrictSearchQuery districtSearchQuery = this.b;
                if (districtSearchQuery != null && districtResultA != null && (i = this.e) > 0 && i > districtSearchQuery.getPageNum()) {
                    f.put(Integer.valueOf(this.b.getPageNum()), districtResultA);
                }
            }
            return districtResultA;
        } catch (AMapException e) {
            i.a(e, "DistrictSearch", "searchDistrict");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final void setOnDistrictSearchListener(DistrictSearch.OnDistrictSearchListener onDistrictSearchListener) {
        this.c = onDistrictSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final void setQuery(DistrictSearchQuery districtSearchQuery) {
        this.b = districtSearchQuery;
    }

    private boolean b(int i) {
        if (i < this.e && i >= 0) {
            return true;
        }
        return false;
    }

    private DistrictResult a(int i) throws AMapException {
        if (b(i)) {
            return f.get(Integer.valueOf(i));
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    public az(Context context) throws AMapException {
        bu buVarA = bt.a(context, h.a(false));
        if (buVarA.a == bt.c.SuccessCode) {
            this.a = context.getApplicationContext();
            this.g = t.a();
        } else {
            String str = buVarA.b;
            throw new AMapException(str, 1, str, buVarA.a.a());
        }
    }

    private void a(DistrictResult districtResult) {
        int i;
        f = new HashMap<>();
        DistrictSearchQuery districtSearchQuery = this.b;
        if (districtSearchQuery != null && districtResult != null && (i = this.e) > 0 && i > districtSearchQuery.getPageNum()) {
            f.put(Integer.valueOf(this.b.getPageNum()), districtResult);
        }
    }
}
