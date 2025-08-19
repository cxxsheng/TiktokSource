package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.col.s.bt;
import com.amap.api.col.s.t;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.INearbySearch;
import com.amap.api.services.nearby.NearbySearch;
import com.amap.api.services.nearby.NearbySearchResult;
import com.amap.api.services.nearby.UploadInfo;
import com.amap.api.services.nearby.UploadInfoCallback;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;

/* loaded from: classes41.dex */
public final class bc implements INearbySearch {
    public static long e;
    public String b;
    public Context c;
    public t d;
    public ExecutorService f;
    public UploadInfoCallback k;
    public TimerTask l;
    public List<NearbySearch.NearbyListener> a = new ArrayList();
    public LatLonPoint g = null;
    public String h = null;
    public boolean i = false;
    public Timer j = new PthreadTimer("/api/col/s/bc");

    public static boolean a(String str) {
        return com_amap_api_col_s_bc_com_ss_android_ugc_aweme_lancet_AmapTarget34Lancet_a3(str);
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final void clearUserInfoAsyn() {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.bc.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = bc.this.d.obtainMessage();
                    messageObtainMessage.arg1 = 8;
                    messageObtainMessage.obj = bc.this.a;
                    try {
                        try {
                            bc.this.a();
                            messageObtainMessage.what = 1000;
                        } catch (AMapException e2) {
                            messageObtainMessage.what = e2.getErrorCode();
                            i.a(e2, "NearbySearch", "clearUserInfoAsyn");
                            if (bc.this.d == null) {
                            }
                        }
                    } finally {
                        if (bc.this.d != null) {
                            bc.this.d.sendMessage(messageObtainMessage);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            i.a(th, "NearbySearch", "clearUserInfoAsynThrowable");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void destroy() {
        try {
            this.j.cancel();
        } catch (Throwable th) {
            i.a(th, "NearbySearch", "destryoy");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void stopUploadNearbyInfoAuto() {
        TimerTask timerTask;
        try {
            timerTask = this.l;
        } finally {
            this.i = false;
            this.l = null;
        }
        if (timerTask != null) {
            timerTask.cancel();
            this.i = false;
            this.l = null;
        } else {
            this.i = false;
            this.l = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a() throws AMapException {
        try {
            if (!this.i) {
                if (a(this.b)) {
                    r.a(this.c);
                    return new u(this.c, this.b).b().intValue();
                }
                throw new AMapException("USERID非法");
            }
            throw new AMapException("已开启自动上传");
        } catch (AMapException e2) {
            throw e2;
        }
    }

    public class a extends TransmitTimerTask {
        public CallbackRunnable _d_p;

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            try {
                StackCarrier.replay(this);
                com_amap_api_col_s_bc$a_fork_by_async_run();
            } finally {
                StackCarrier.restore(this);
            }
        }

        public final void com_amap_api_col_s_bc$a_fork_by_async_run() {
            try {
                if (bc.this.k != null) {
                    int iB = bc.this.b(bc.this.k.OnUploadInfoCallback());
                    Message messageObtainMessage = bc.this.d.obtainMessage();
                    messageObtainMessage.arg1 = 10;
                    messageObtainMessage.obj = bc.this.a;
                    messageObtainMessage.what = iB;
                    bc.this.d.sendMessage(messageObtainMessage);
                }
            } catch (Throwable th) {
                i.a(th, "NearbySearch", "UpdateDataTask");
            }
        }

        public a() {
        }

        public /* synthetic */ a(bc bcVar, byte b) {
            this();
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final void setUserID(String str) {
        this.b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(UploadInfo uploadInfo) {
        if (this.i) {
            return 2200;
        }
        return b(uploadInfo);
    }

    public static boolean com_amap_api_col_s_bc__a$___twin___(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[a-z0-9A-Z_-]{1,32}$").matcher(str).find();
    }

    public static boolean com_amap_api_col_s_bc_com_ss_android_ugc_aweme_lancet_AmapTarget34Lancet_a3(String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                return com_amap_api_col_s_bc__a$___twin___(str);
            } catch (Exception e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return false;
            }
        }
        return com_amap_api_col_s_bc__a$___twin___(str);
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void addNearbyListener(NearbySearch.NearbyListener nearbyListener) {
        try {
            this.a.add(nearbyListener);
        } catch (Throwable th) {
            i.a(th, "NearbySearch", "addNearbyListener");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void removeNearbyListener(NearbySearch.NearbyListener nearbyListener) {
        if (nearbyListener == null) {
            return;
        }
        try {
            this.a.remove(nearbyListener);
        } catch (Throwable th) {
            i.a(th, "NearbySearch", "removeNearbyListener");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final void searchNearbyInfoAsyn(final NearbySearch.NearbyQuery nearbyQuery) {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.bc.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = bc.this.d.obtainMessage();
                    messageObtainMessage.arg1 = 9;
                    t.f fVar = new t.f();
                    fVar.a = bc.this.a;
                    messageObtainMessage.obj = fVar;
                    try {
                        try {
                            fVar.b = bc.this.searchNearbyInfo(nearbyQuery);
                            messageObtainMessage.what = 1000;
                        } catch (AMapException e2) {
                            messageObtainMessage.what = e2.getErrorCode();
                            i.a(e2, "NearbySearch", "searchNearbyInfoAsyn");
                            if (bc.this.d == null) {
                            }
                        }
                    } finally {
                        if (bc.this.d != null) {
                            bc.this.d.sendMessage(messageObtainMessage);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            i.a(th, "NearbySearch", "searchNearbyInfoAsynThrowable");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final void uploadNearbyInfoAsyn(final UploadInfo uploadInfo) {
        if (this.f == null) {
            this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
        this.f.submit(new Runnable() { // from class: com.amap.api.col.s.bc.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Message messageObtainMessage = bc.this.d.obtainMessage();
                    messageObtainMessage.arg1 = 10;
                    messageObtainMessage.obj = bc.this.a;
                    messageObtainMessage.what = bc.this.a(uploadInfo);
                    bc.this.d.sendMessage(messageObtainMessage);
                } catch (Throwable th) {
                    i.a(th, "NearbySearch", "uploadNearbyInfoAsyn");
                }
            }
        });
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final NearbySearchResult searchNearbyInfo(NearbySearch.NearbyQuery nearbyQuery) throws AMapException {
        try {
            r.a(this.c);
            if (a(nearbyQuery)) {
                return new v(this.c, nearbyQuery).b();
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e2) {
            throw e2;
        } catch (Throwable th) {
            i.a(th, "NearbySearch", "searchNearbyInfo");
            throw new AMapException("未知错误");
        }
    }

    public bc(Context context) throws AMapException {
        bu buVarA = bt.a(context, h.a(false));
        if (buVarA.a == bt.c.SuccessCode) {
            this.c = context.getApplicationContext();
            this.d = t.a();
        } else {
            String str = buVarA.b;
            throw new AMapException(str, 1, str, buVarA.a.a());
        }
    }

    public static boolean a(NearbySearch.NearbyQuery nearbyQuery) {
        if (nearbyQuery == null || nearbyQuery.getCenterPoint() == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b(UploadInfo uploadInfo) {
        try {
            r.a(this.c);
            if (uploadInfo == null) {
                return 2202;
            }
            long time = new Date().getTime();
            if (time - e < 6500) {
                return 2203;
            }
            e = time;
            String userID = uploadInfo.getUserID();
            if (!a(userID)) {
                return 2201;
            }
            if (TextUtils.isEmpty(this.h)) {
                this.h = userID;
            }
            if (!userID.equals(this.h)) {
                return 2201;
            }
            LatLonPoint point = uploadInfo.getPoint();
            if (point != null && !point.equals(this.g)) {
                new w(this.c, uploadInfo).b();
                this.g = point.copy();
                return 1000;
            }
            return 2204;
        } catch (AMapException e2) {
            return e2.getErrorCode();
        } catch (Throwable unused) {
            return 1900;
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void startUploadNearbyInfoAuto(UploadInfoCallback uploadInfoCallback, int i) {
        TimerTask timerTask;
        if (i < 7000) {
            i = 7000;
        }
        try {
            this.k = uploadInfoCallback;
            if (this.i && (timerTask = this.l) != null) {
                timerTask.cancel();
            }
            this.i = true;
            a aVar = new a(this, (byte) 0);
            this.l = aVar;
            this.j.schedule(aVar, 0L, i);
        } catch (Throwable th) {
            i.a(th, "NearbySearch", "startUploadNearbyInfoAuto");
        }
    }
}
