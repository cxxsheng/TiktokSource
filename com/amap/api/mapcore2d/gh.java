package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationOption;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class gh {

    /* renamed from: m, reason: collision with root package name */
    public static int f5193m = 200;
    public static boolean n = true;
    public Context a;
    public ga b;
    public gi c;
    public b d;
    public Handler e;
    public Handler f;
    public boolean g;
    public boolean h;
    public Inner_3dMap_locationOption i;
    public final int j = LivePhotoEditExperiments.DEFAULT;
    public final int k = 30;
    public Object l = new Object();
    public JSONArray o;

    /* loaded from: classes8.dex */
    public class a extends TransmitHandler {
        public a(Looper looper) {
            super(looper);
        }

        public final void com_amap_api_mapcore2d_gh$a_fork_by_async_handleMessage(Message message) {
            if (message.what == 1) {
                gh.this.b();
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_amap_api_mapcore2d_gh$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }
    }

    /* loaded from: classes8.dex */
    public static class b extends TransmitHandlerThread {
        public CallbackRunnable _d_p;

        public b(String str) {
            super(str);
        }

        public final void com_amap_api_mapcore2d_gh$b_fork_by_async_onLooperPrepared() {
            super.onLooperPrepared();
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_amap_api_mapcore2d_gh$b_fork_by_async_onLooperPrepared();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    public gh(Context context, Handler handler) {
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            this.a = context.getApplicationContext();
            this.f = handler;
            this.i = new Inner_3dMap_locationOption();
            f();
            e();
        } catch (Throwable th) {
            gu.a(th, "LocationService", "<init>");
        }
    }

    private void a(Inner_3dMap_location inner_3dMap_location) {
        try {
            if (n && inner_3dMap_location != null && inner_3dMap_location.getErrorCode() == 0 && inner_3dMap_location.getLocationType() == 1) {
                if (this.o == null) {
                    this.o = new JSONArray();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("lon", inner_3dMap_location.getLongitude());
                jSONObject.put("lat", inner_3dMap_location.getLatitude());
                jSONObject.put("type", 0);
                jSONObject.put("timestamp", gy.a());
                JSONArray jSONArrayPut = this.o.put(jSONObject);
                this.o = jSONArrayPut;
                if (jSONArrayPut.length() >= f5193m) {
                    h();
                }
            }
        } catch (Throwable th) {
            gu.a(th, "LocationService", "recordOfflineLocLog");
        }
    }

    private void e() {
        b bVar = new b("locServiceAction");
        this.d = bVar;
        ThreadMethodProxy.setPriority(bVar, 5);
        ThreadMethodProxy.start(this.d);
        a aVar = new a(this.d.getLooper());
        QmiHandler.setName2(aVar, "gh_e_e");
        this.e = aVar;
    }

    private void f() {
        try {
            if (this.i == null) {
                this.i = new Inner_3dMap_locationOption();
            }
            if (this.h) {
                return;
            }
            this.b = new ga(this.a);
            gi giVar = new gi(this.a);
            this.c = giVar;
            giVar.a(this.i);
            g();
            this.h = true;
        } catch (Throwable th) {
            gu.a(th, "LocationService", "init");
        }
    }

    private void g() {
        try {
            n = gx.b(this.a, "maploc", "ue");
            int iA = gx.a(this.a, "maploc", "opn");
            f5193m = iA;
            if (iA > 500) {
                f5193m = LivePhotoEditExperiments.DEFAULT;
            }
            if (f5193m < 30) {
                f5193m = 30;
            }
        } catch (Throwable th) {
            gu.a(th, "LocationService", "getSPConfig");
        }
    }

    private synchronized void h() {
        try {
            JSONArray jSONArray = this.o;
            if (jSONArray != null && jSONArray.length() > 0) {
                fe.a(new fd(this.a, gu.b(), this.o.toString()), this.a);
                this.o = null;
            }
        } catch (Throwable th) {
            gu.a(th, "LocationService", "writeOfflineLog");
        }
    }

    private void i() {
        synchronized (this.l) {
            Handler handler = this.e;
            if (handler != null) {
                QmiHandler.removeCallbacksAndMessages2(handler, null);
            }
            this.e = null;
        }
    }

    private void j() {
        synchronized (this.l) {
            Handler handler = this.e;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, 1);
            }
        }
    }

    public final void a() {
        try {
            f();
            if (!this.i.getLocationMode().equals(Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationMode.Battery_Saving) && !this.g) {
                this.g = true;
                this.b.a();
            }
            Handler handler = this.e;
            if (handler != null) {
                handler.sendEmptyMessage(1);
            }
        } catch (Throwable th) {
            gu.a(th, "LocationService", "getLocation");
        }
    }

    public final void a(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        this.i = inner_3dMap_locationOption;
        if (inner_3dMap_locationOption == null) {
            this.i = new Inner_3dMap_locationOption();
        }
        gi giVar = this.c;
        if (giVar != null) {
            giVar.a(inner_3dMap_locationOption);
        }
    }

    public final void b() {
        try {
            if (this.i.getLocationMode().equals(Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationMode.Battery_Saving) && this.g) {
                this.b.b();
                this.g = false;
            }
            Inner_3dMap_location inner_3dMap_locationD = this.b.c() ? this.b.d() : !this.i.getLocationMode().equals(Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationMode.Device_Sensors) ? this.c.a() : null;
            if (this.f != null && inner_3dMap_locationD != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = inner_3dMap_locationD;
                messageObtain.what = 1;
                this.f.sendMessage(messageObtain);
            }
            a(inner_3dMap_locationD);
        } catch (Throwable th) {
            gu.a(th, "LocationService", "doGetLocation");
        }
    }

    public final void c() {
        this.g = false;
        try {
            j();
            ga gaVar = this.b;
            if (gaVar != null) {
                gaVar.b();
            }
        } catch (Throwable th) {
            gu.a(th, "LocationService", "stopLocation");
        }
    }

    public final void d() {
        try {
            c();
            i();
            b bVar = this.d;
            if (bVar != null) {
                try {
                    gw.a(bVar, (Class<?>) HandlerThread.class, "quitSafely", new Object[0]);
                } catch (Throwable unused) {
                    this.d.quit();
                }
            }
            this.d = null;
            this.c.b();
            this.g = false;
            this.h = false;
            h();
        } catch (Throwable th) {
            gu.a(th, "LocationService", "destroy");
        }
    }
}
