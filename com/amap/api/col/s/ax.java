package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.amap.api.col.s.bt;
import com.amap.api.col.s.t;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.CloudResult;
import com.amap.api.services.cloud.CloudSearch;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.ICloudSearch;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes41.dex */
public final class ax implements ICloudSearch {
    public Context a;
    public CloudSearch.OnCloudSearchListener b;
    public CloudSearch.Query c;
    public int d;
    public HashMap<Integer, CloudResult> e;
    public Handler f;

    @Override // com.amap.api.services.interfaces.ICloudSearch
    public final void setOnCloudSearchListener(CloudSearch.OnCloudSearchListener onCloudSearchListener) {
        this.b = onCloudSearchListener;
    }

    private boolean b(int i) {
        if (i <= this.d && i > 0) {
            return true;
        }
        return false;
    }

    private CloudResult a(int i) {
        if (b(i)) {
            return this.e.get(Integer.valueOf(i));
        }
        throw new IllegalArgumentException("page out of range");
    }

    @Override // com.amap.api.services.interfaces.ICloudSearch
    public final void searchCloudAsyn(final CloudSearch.Query query) {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.ax.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = t.a().obtainMessage();
                    try {
                        try {
                            messageObtainMessage.arg1 = 12;
                            messageObtainMessage.what = 700;
                            t.d dVar = new t.d();
                            dVar.b = ax.this.b;
                            messageObtainMessage.obj = dVar;
                            dVar.a = ax.this.a(query);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e) {
                            messageObtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        ax.this.f.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public ax(Context context) throws AMapException {
        bu buVarA = bt.a(context, h.a(false));
        if (buVarA.a == bt.c.SuccessCode) {
            this.a = context.getApplicationContext();
            this.f = t.a();
        } else {
            String str = buVarA.b;
            throw new AMapException(str, 1, str, buVarA.a.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x005a: MOVE (r4 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:17104986), block:B:21:0x005a */
    public CloudResult a(CloudSearch.Query query) throws Throwable {
        CloudResult cloudResult;
        CloudResult cloudResultA = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (b(query)) {
            if (!query.queryEquals(this.c)) {
                this.d = 0;
                this.c = query.m196clone();
                HashMap<Integer, CloudResult> map = this.e;
                if (map != null) {
                    map.clear();
                }
            }
            try {
            } catch (Throwable th2) {
                th = th2;
                cloudResultA = cloudResult;
                i.a(th, "CloudSearch", "searchCloud");
                if (!(th instanceof AMapException)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return cloudResultA;
                }
                throw th;
            }
            if (this.d == 0) {
                CloudResult cloudResultB = new g(this.a, query).b();
                a(cloudResultB, query);
                return cloudResultB;
            }
            cloudResultA = a(query.getPageNum());
            if (cloudResultA == null) {
                CloudResult cloudResultB2 = new g(this.a, query).b();
                this.e.put(Integer.valueOf(query.getPageNum()), cloudResultB2);
                return cloudResultB2;
            }
            return cloudResultA;
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    public static boolean b(CloudSearch.Query query) {
        if (query == null || i.a(query.getTableID()) || query.getBound() == null) {
            return false;
        }
        if (query.getBound() != null && query.getBound().getShape().equals("Bound") && query.getBound().getCenter() == null) {
            return false;
        }
        if (query.getBound() != null && query.getBound().getShape().equals("Rectangle")) {
            LatLonPoint lowerLeft = query.getBound().getLowerLeft();
            LatLonPoint upperRight = query.getBound().getUpperRight();
            if (lowerLeft == null || upperRight == null || lowerLeft.getLatitude() >= upperRight.getLatitude() || lowerLeft.getLongitude() >= upperRight.getLongitude()) {
                return false;
            }
        }
        if (query.getBound() != null && query.getBound().getShape().equals("Polygon")) {
            List<LatLonPoint> polyGonList = query.getBound().getPolyGonList();
            for (int i = 0; i < polyGonList.size(); i++) {
                if (polyGonList.get(i) == null) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    @Override // com.amap.api.services.interfaces.ICloudSearch
    public final void searchCloudDetailAsyn(final String str, final String str2) {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.ax.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = t.a().obtainMessage();
                    try {
                        try {
                            messageObtainMessage.arg1 = 12;
                            messageObtainMessage.what = 701;
                            t.c cVar = new t.c();
                            cVar.b = ax.this.b;
                            messageObtainMessage.obj = cVar;
                            cVar.a = ax.this.a(str, str2);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e) {
                            messageObtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        ax.this.f.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void a(CloudResult cloudResult, CloudSearch.Query query) {
        HashMap<Integer, CloudResult> map = new HashMap<>();
        this.e = map;
        if (this.d > 0) {
            map.put(Integer.valueOf(query.getPageNum()), cloudResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CloudItemDetail a(String str, String str2) throws AMapException {
        if (str != null && !str.trim().equals("")) {
            if (str2 != null && !str2.trim().equals("")) {
                try {
                    return new f(this.a, new ab(str, str2)).b();
                } catch (Throwable th) {
                    i.a(th, "CloudSearch", "searchCloudDetail");
                    if (!(th instanceof AMapException)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return null;
                    }
                    throw th;
                }
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }
}
