package com.amap.api.col.s;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.col.s.ae;
import com.amap.api.col.s.bl;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class r {
    public static bv a;
    public static r b;
    public static Context c;
    public a d;
    public HandlerThread e = new TransmitHandlerThread("manifestThread") { // from class: com.amap.api.col.s.r.1
        public CallbackRunnable _d_p;

        @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() throws InterruptedException {
            ThreadMethodProxy.setName(ThreadMethodProxy.currentThread(), "ManifestConfigThread");
            bv bvVarA = h.a(false);
            r.c(r.c);
            bl.a(r.c, bvVarA, "11K;001;184;185", new bl.a() { // from class: com.amap.api.col.s.r.1.1
                @Override // com.amap.api.col.s.bl.a
                public final void a(bl.b bVar) {
                    a aVar;
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    Message message = new Message();
                    if (bVar != null) {
                        try {
                            bl.b.a aVar2 = bVar.g;
                            if (aVar2 != null) {
                                message.obj = new s(aVar2.b, aVar2.a);
                            }
                        } catch (Throwable th) {
                            try {
                                i.a(th, "ManifestConfig", "run");
                                if (aVar == null) {
                                    return;
                                }
                            } finally {
                                message.what = 3;
                                if (r.this.d != null) {
                                    r.this.d.sendMessage(message);
                                }
                            }
                        }
                    }
                    if (bVar != null) {
                        JSONObject jSONObject = bVar.f;
                        if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("184")) != null) {
                            r.d(jSONObjectOptJSONObject2);
                            am.a(r.c, "amap_search", "cache_control", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2));
                        }
                        JSONObject jSONObject2 = bVar.f;
                        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("185")) != null) {
                            r.c(jSONObjectOptJSONObject);
                            am.a(r.c, "amap_search", "parm_control", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                        }
                    }
                    message.what = 3;
                    if (r.this.d == null) {
                    }
                }
            });
            try {
                Thread.sleep(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            } catch (InterruptedException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    };

    public static void b() {
        ad.a();
    }

    public static r a(Context context) {
        if (b == null) {
            b = new r(context);
        }
        return b;
    }

    public class a extends TransmitHandler {
        public String a;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_amap_api_col_s_r$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public final void com_amap_api_col_s_r$a_fork_by_async_handleMessage(Message message) {
            if (message != null && message.what == 3) {
                try {
                    s sVar = (s) message.obj;
                    if (sVar == null) {
                        sVar = new s(false, false);
                    }
                    cl.a(r.c, h.a(sVar.a()));
                    r.a = h.a(sVar.a());
                } catch (Throwable th) {
                    i.a(th, "ManifestConfig", this.a);
                }
            }
        }

        public a(Looper looper) {
            super(looper);
            this.a = "handleMessage";
        }
    }

    public r(Context context) {
        c = context;
        a = h.a(false);
        try {
            b();
            a aVar = new a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(aVar, "r_<init>_d");
            this.d = aVar;
            ThreadMethodProxy.start(this.e);
        } catch (Throwable th) {
            i.a(th, "ManifestConfig", "ManifestConfig");
        }
    }

    public static void c(Context context) {
        try {
            String str = (String) am.b(context, "amap_search", "cache_control", "");
            if (!TextUtils.isEmpty(str)) {
                d(new JSONObject(str));
            }
            String str2 = (String) am.b(context, "amap_search", "parm_control", "");
            if (!TextUtils.isEmpty(str2)) {
                c(new JSONObject(str2));
            }
        } catch (Throwable th) {
            i.a(th, "ManifestConfig", "ManifestConfig-readAuthFromCache");
        }
    }

    public static void d(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has("able")) {
                    ae.a aVarA = a(jSONObject, true, (ae.a) null);
                    ae.a().a(aVarA);
                    if (!aVarA.a()) {
                        return;
                    }
                    a("regeo", jSONObject, aVarA);
                    a("geo", jSONObject, aVarA);
                    a("placeText", jSONObject, aVarA);
                    a("placeAround", jSONObject, aVarA);
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static void c(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                boolean zA = bl.a(jSONObject.optString("passAreaAble"), true);
                boolean zA2 = bl.a(jSONObject.optString("truckAble"), true);
                boolean zA3 = bl.a(jSONObject.optString("poiPageAble"), true);
                boolean zA4 = bl.a(jSONObject.optString("rideAble"), true);
                boolean zA5 = bl.a(jSONObject.optString("walkAble"), true);
                boolean zA6 = bl.a(jSONObject.optString("passPointAble"), true);
                boolean zA7 = bl.a(jSONObject.optString("keyWordLenAble"), true);
                int iOptInt = jSONObject.optInt("poiPageMaxSize", 25);
                int iOptInt2 = jSONObject.optInt("passAreaMaxCount", 100);
                int iOptInt3 = jSONObject.optInt("walkMaxLength", 100);
                int iOptInt4 = jSONObject.optInt("passPointMaxCount", 6);
                int iOptInt5 = jSONObject.optInt("poiPageMaxNum", 100);
                int iOptInt6 = jSONObject.optInt("truckMaxLength", 5000);
                int iOptInt7 = jSONObject.optInt("rideMaxLength", 1200);
                int iOptInt8 = jSONObject.optInt("passAreaMaxArea", EnvDetectWindow.WINDOW_MASK);
                int iOptInt9 = jSONObject.optInt("passAreaPointCount", 16);
                int iOptInt10 = jSONObject.optInt("keyWordLenMaxNum", 100);
                ah.a().a(zA);
                ah.a().c(iOptInt2);
                ah.a().i(iOptInt8);
                ah.a().j(iOptInt9);
                ah.a().b(zA2);
                ah.a().g(iOptInt6);
                ah.a().c(zA3);
                ah.a().f(iOptInt5);
                ah.a().a(iOptInt);
                ah.a().b(iOptInt10);
                ah.a().g(zA7);
                ah.a().d(zA4);
                ah.a().h(iOptInt7);
                ah.a().e(zA5);
                ah.a().d(iOptInt3);
                ah.a().f(zA6);
                ah.a().e(iOptInt4);
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static void a(String str, JSONObject jSONObject, ae.a aVar) {
        if (jSONObject != null && jSONObject.has(str)) {
            ae.a().a(str, a(jSONObject.optJSONObject(str), false, aVar));
        }
    }

    public static ae.a a(JSONObject jSONObject, boolean z, ae.a aVar) {
        boolean zOptBoolean;
        int iB;
        int iC;
        double d;
        ae.a aVar2 = null;
        if (jSONObject != null) {
            try {
                ae.a aVar3 = new ae.a();
                boolean z2 = false;
                try {
                    if (z) {
                        String strOptString = jSONObject.optString("able");
                        if (aVar == null || aVar.a()) {
                            z2 = true;
                        }
                        zOptBoolean = bl.a(strOptString, z2);
                    } else {
                        if (aVar == null || aVar.a()) {
                            z2 = true;
                        }
                        zOptBoolean = jSONObject.optBoolean("able", z2);
                    }
                    if (aVar != null) {
                        iB = (int) aVar.b();
                    } else {
                        iB = 86400;
                    }
                    int iOptInt = jSONObject.optInt("timeoffset", iB);
                    if (aVar != null) {
                        iC = aVar.c();
                    } else {
                        iC = 10;
                    }
                    int iOptInt2 = jSONObject.optInt("num", iC);
                    if (aVar != null) {
                        d = aVar.d();
                    } else {
                        d = 0.0d;
                    }
                    double dOptDouble = jSONObject.optDouble("limitDistance", d);
                    aVar3.a(zOptBoolean);
                    aVar3.a(iOptInt);
                    aVar3.a(iOptInt2);
                    aVar3.a(dOptDouble);
                    return aVar3;
                } catch (Throwable th) {
                    th = th;
                    aVar2 = aVar3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return aVar2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return aVar2;
    }
}
