package com.alipay.sdk.m.u;

import O.O;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.APayEntranceActivity;
import com.alipay.sdk.app.AlipayResultActivity;
import com.alipay.sdk.m.m.a;
import com.alipay.sdk.m.s.a;
import com.alipay.sdk.m.u.n;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class h {
    public Activity a;
    public volatile IAlixPay b;
    public boolean d;
    public g e;
    public final com.alipay.sdk.m.s.a f;
    public final Object c = IAlixPay.class;
    public boolean g = false;
    public String h = null;
    public String i = null;

    public interface g {
        void a();

        void b();
    }

    /* renamed from: com_alipay_sdk_m_u_h_-1939573428_android_content_ComponentName_getPackageName, reason: not valid java name */
    public static String m178x31bb0d12(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1939573428);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    public static String com_alipay_sdk_m_u_h_1285835980_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1285835980);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static String com_alipay_sdk_m_u_h_1923972384_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1923972384);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    private String a(String str, String str2) {
        String str3;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String strA = n.a(32);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.alipay.sdk.m.k.a.a(this.f, "biz", "BSPStart", strA + "|" + jElapsedRealtime);
        a.C0032a.a(this.f, strA);
        AlipayResultActivity.a.put(strA, new a(countDownLatch));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sourcePid", Binder.getCallingPid());
            jSONObject.put("external_info", str);
            jSONObject.put("pkgName", this.a.getPackageName());
            jSONObject.put("session", strA);
            String strEncodeToString = Base64.encodeToString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8"), 2);
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter("appId", "20000125");
            builderAppendQueryParameter.appendQueryParameter("mqpSchemePay", strEncodeToString);
            try {
                HashMap<String, String> mapA = com.alipay.sdk.m.s.a.a(this.f);
                mapA.put("ts_scheme", String.valueOf(jElapsedRealtime));
                builderAppendQueryParameter.appendQueryParameter("mqpLoc", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapA)));
            } catch (Throwable th) {
                com.alipay.sdk.m.k.a.a(this.f, "biz", "BSPLocEx", th);
            }
            String string = builderAppendQueryParameter.build().toString();
            Intent intent = new Intent();
            intent.setPackage(str2);
            intent.addFlags(268435456);
            intent.setData(Uri.parse(string));
            Activity activity = this.a;
            com.alipay.sdk.m.s.a aVar = this.f;
            com.alipay.sdk.m.k.a.a(activity, aVar, str, aVar.d);
            AppJumpProxy.startActivity(this.a, intent, (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_m_u_h_a_android_app_Activity_startActivity"));
            com.alipay.sdk.m.u.e.d("mspl", "pay scheme waiting " + string);
            countDownLatch.await();
            String str4 = this.h;
            try {
                str3 = l.a(this.f, str4).get("resultStatus");
                if (str3 == null) {
                    str3 = "null";
                }
            } catch (Throwable th2) {
                com.alipay.sdk.m.k.a.a(this.f, "biz", "BSPStatEx", th2);
                str3 = "unknown";
            }
            com.alipay.sdk.m.k.a.a(this.f, "biz", "BSPDone-".concat(str3));
            if (!TextUtils.isEmpty(str4)) {
                return str4;
            }
            com.alipay.sdk.m.k.a.a(this.f, "biz", "BSPEmpty");
            return "scheme_failed";
        } catch (InterruptedException e2) {
            com.alipay.sdk.m.k.a.a(this.f, "biz", "BSPWaiting", e2);
            com.alipay.sdk.m.j.c cVar = com.alipay.sdk.m.j.c.PAY_WAITTING;
            return com.alipay.sdk.m.j.b.a(cVar.b(), cVar.a(), "");
        } catch (Throwable th3) {
            com.alipay.sdk.m.k.a.a(this.f, "biz", "BSPEx", th3);
            return "scheme_failed";
        }
    }

    public void a() {
        this.a = null;
        this.e = null;
    }

    public class c implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ APayEntranceActivity.a a;

        @Override // java.lang.Runnable
        public void run() {
            if (h.this.f != null && !h.this.f.d()) {
                com.alipay.sdk.m.k.a.b(h.this.f, "biz", "ErrActNotCreated", "");
                if (com.alipay.sdk.m.m.a.D().w()) {
                    h.this.f.b(true);
                    this.a.a(com.alipay.sdk.m.j.b.a());
                }
            }
        }

        public c(APayEntranceActivity.a aVar) {
            this.a = aVar;
        }
    }

    public class d implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Intent a;
        public final /* synthetic */ Object b;

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (h.this.a != null) {
                    AppJumpProxy.startActivity(h.this.a, this.a, (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_m_u_h$d_run_android_app_Activity_startActivity"));
                    return;
                }
                com.alipay.sdk.m.k.a.b(h.this.f, "biz", "ErrActNull2", "");
                Context contextA = h.this.f.a();
                if (contextA != null) {
                    AppJumpProxy.startActivity(contextA, this.a, TokenCert.with("bpea-auto_create_com_alipay_sdk_m_u_h$d_run_android_content_Context_startActivity"));
                }
            } finally {
            }
        }

        public d(Intent intent, Object obj) {
            this.a = intent;
            this.b = obj;
        }
    }

    public class e extends IRemoteServiceCallback.Stub {
        /* renamed from: com_alipay_sdk_m_u_h$e_-1934815572_android_app_ActivityManager$RunningAppProcessInfo_importance, reason: not valid java name */
        public static int m179x82d6004f(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
            if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo)) {
                return runningAppProcessInfo.importance;
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo, objArr)) {
                return runningAppProcessInfo.importance;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "I");
            extraInfo.setHashTokenValue(-1934815572);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, "int", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                return ((Integer) resultPreInvoke.getReturnValue()).intValue();
            }
            int i = runningAppProcessInfo.importance;
            heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, Integer.valueOf(i), extraInfo, true);
            return i;
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public int getVersion() {
            return 4;
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public boolean isHideLoadingScreen() {
            return false;
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void payEnd(boolean z, String str) {
        }

        public e() {
        }

        public /* synthetic */ e(h hVar, a aVar) {
            this();
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void r03(String str, String str2, Map map) {
            com.alipay.sdk.m.k.a.a(h.this.f, "wlt", str, str2);
            if (TextUtils.equals(str2, "ActivityStartSuccess")) {
                if (h.this.e != null) {
                    h.this.e.a();
                }
                if (h.this.f != null) {
                    h.this.f.c(true);
                }
            }
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void startActivity(String str, String str2, int i, Bundle bundle) {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            if (bundle == null) {
                bundle = new Bundle();
            }
            try {
                bundle.putInt("CallingPid", i);
                intent.putExtras(bundle);
            } catch (Exception e) {
                com.alipay.sdk.m.k.a.a(h.this.f, "biz", "ErrIntentEx", e);
            }
            intent.setClassName(str, str2);
            try {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                com.alipay.sdk.m.k.a.a(h.this.f, "biz", "isFg", runningAppProcessInfo.processName + "|" + m179x82d6004f(runningAppProcessInfo) + "|");
            } catch (Throwable unused) {
            }
            try {
                if (h.this.a != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    AppJumpProxy.startActivity(h.this.a, intent, (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_m_u_h$e_startActivity_android_app_Activity_startActivity"));
                    com.alipay.sdk.m.k.a.a(h.this.f, "biz", "stAct2", "" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                    return;
                }
                com.alipay.sdk.m.k.a.b(h.this.f, "biz", "ErrActNull", "");
                Context contextA = h.this.f.a();
                if (contextA != null) {
                    AppJumpProxy.startActivity(contextA, intent, TokenCert.with("bpea-auto_create_com_alipay_sdk_m_u_h$e_startActivity_android_content_Context_startActivity"));
                }
            } catch (Throwable th) {
                com.alipay.sdk.m.k.a.a(h.this.f, "biz", "ErrActEx", th);
                throw th;
            }
        }
    }

    public class f implements ServiceConnection {
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_alipay_sdk_m_u_h$f_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public f() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            com.alipay.sdk.m.k.a.a(h.this.f, "biz", "srvDis");
            h.this.b = null;
        }

        public /* synthetic */ f(h hVar, a aVar) {
            this();
        }

        public void com_alipay_sdk_m_u_h$f_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            com.alipay.sdk.m.k.a.a(h.this.f, "biz", "srvCon");
            synchronized (h.this.c) {
                h.this.b = IAlixPay.Stub.asInterface(iBinder);
                h.this.c.notify();
            }
        }
    }

    public class b implements APayEntranceActivity.a {
        public final /* synthetic */ Object a;

        @Override // com.alipay.sdk.app.APayEntranceActivity.a
        public void a(String str) {
            h.this.i = str;
            synchronized (this.a) {
                try {
                    this.a.notify();
                } finally {
                }
            }
        }

        public b(Object obj) {
            this.a = obj;
        }
    }

    private void a(n.c cVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (cVar == null || (packageInfo = cVar.a) == null) {
            return;
        }
        String strCom_alipay_sdk_m_u_h_1923972384_android_content_pm_PackageInfo_packageName = com_alipay_sdk_m_u_h_1923972384_android_content_pm_PackageInfo_packageName(packageInfo);
        Intent intent = new Intent();
        intent.setClassName(strCom_alipay_sdk_m_u_h_1923972384_android_content_pm_PackageInfo_packageName, "com.alipay.android.app.TransProcessPayActivity");
        try {
            AppJumpProxy.startActivity(this.a, intent, (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_m_u_h_a_android_app_Activity_startActivity"));
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(this.f, "biz", "StartLaunchAppTransEx", th);
        }
        Thread.sleep(200L);
    }

    public class a implements AlipayResultActivity.a {
        public final /* synthetic */ CountDownLatch a;

        public a(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }

        @Override // com.alipay.sdk.app.AlipayResultActivity.a
        public void a(int i, String str, String str2) {
            h.this.h = com.alipay.sdk.m.j.b.a(i, str, str2);
            this.a.countDown();
        }
    }

    private String b(String str, String str2) {
        JSONObject jSONObject;
        Object obj = new Object();
        String strA = n.a(32);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.alipay.sdk.m.k.a.a(this.f, "biz", "BSAStart", strA + "|" + jElapsedRealtime);
        a.C0032a.a(this.f, strA);
        b bVar = new b(obj);
        APayEntranceActivity.h.put(strA, bVar);
        try {
            HashMap<String, String> mapA = com.alipay.sdk.m.s.a.a(this.f);
            mapA.put("ts_intent", String.valueOf(jElapsedRealtime));
            jSONObject = new JSONObject(mapA);
        } catch (Throwable th) {
            try {
                com.alipay.sdk.m.k.a.a(this.f, "biz", "BSALocEx", th);
                jSONObject = null;
            } catch (InterruptedException e2) {
                com.alipay.sdk.m.k.a.a(this.f, "biz", "BSAWaiting", e2);
                com.alipay.sdk.m.j.c cVar = com.alipay.sdk.m.j.c.PAY_WAITTING;
                return com.alipay.sdk.m.j.b.a(cVar.b(), cVar.a(), "");
            } catch (Throwable th2) {
                com.alipay.sdk.m.k.a.a(this.f, "biz", "BSAEx", th2);
                n.a("alipaySdk", "startActivityEx", this.a, this.f);
                return "scheme_failed";
            }
        }
        Intent intent = new Intent(this.a, (Class<?>) APayEntranceActivity.class);
        intent.putExtra("ap_order_info", str);
        intent.putExtra("ap_target_packagename", str2);
        intent.putExtra("ap_session", strA);
        if (jSONObject != null) {
            intent.putExtra("ap_local_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "h_b");
        transmitHandler.postDelayed(new c(bVar), com.alipay.sdk.m.m.a.D().k());
        Activity activity = this.a;
        com.alipay.sdk.m.s.a aVar = this.f;
        com.alipay.sdk.m.k.a.a(activity, aVar, str, aVar.d);
        if (com.alipay.sdk.m.m.a.D().z()) {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "h_b");
            transmitHandler2.post(new d(intent, obj));
        } else {
            try {
                Activity activity2 = this.a;
                if (activity2 != null) {
                    AppJumpProxy.startActivity(activity2, intent, (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_m_u_h_b_android_app_Activity_startActivity"));
                } else {
                    com.alipay.sdk.m.k.a.b(this.f, "biz", "ErrActNull", "");
                    Context contextA = this.f.a();
                    if (contextA != null) {
                        AppJumpProxy.startActivity(contextA, intent, TokenCert.with("bpea-auto_create_com_alipay_sdk_m_u_h_b_android_content_Context_startActivity"));
                    }
                }
            } catch (Throwable th3) {
                com.alipay.sdk.m.k.a.a(this.f, "biz", "ErrActEx", th3);
                throw th3;
            }
        }
        synchronized (obj) {
            obj.wait();
        }
        String str3 = this.i;
        String str4 = "unknown";
        try {
            String str5 = l.a(this.f, str3).get("resultStatus");
            if (str5 == null) {
                str4 = "null";
            } else {
                str4 = str5;
            }
        } catch (Throwable th4) {
            com.alipay.sdk.m.k.a.a(this.f, "biz", "BSAStatEx", th4);
        }
        com.alipay.sdk.m.k.a.a(this.f, "biz", "BSADone-".concat(str4));
        if (TextUtils.isEmpty(str3)) {
            com.alipay.sdk.m.k.a.a(this.f, "biz", "BSAEmpty");
            return "scheme_failed";
        }
        return str3;
    }

    public String a(String str, boolean z) {
        n.c cVarA;
        String strB = "";
        PackageInfo packageInfo = null;
        try {
            List<a.b> listL = com.alipay.sdk.m.m.a.D().l();
            if (!com.alipay.sdk.m.m.a.D().h || listL == null) {
                listL = com.alipay.sdk.m.j.a.d;
            }
            cVarA = n.a(this.f, this.a, listL);
        } catch (Throwable th) {
            th = th;
            cVarA = null;
        }
        if (cVarA != null) {
            try {
            } catch (Throwable th2) {
                th = th2;
                com.alipay.sdk.m.k.a.a(this.f, "biz", "CheckClientSignEx", th);
                boolean zB = n.b(this.f);
                return z ? a(str, strB, packageInfo) : a(str, strB, packageInfo);
                return a(str, strB, packageInfo, cVarA);
            }
            if (cVarA.a(this.f) || cVarA.a() || n.a(cVarA.a)) {
                return "failed";
            }
            PackageInfo packageInfo2 = cVarA.a;
            if (packageInfo2 != null && !"com.eg.android.AlipayGphone".equals(com_alipay_sdk_m_u_h_1285835980_android_content_pm_PackageInfo_packageName(packageInfo2))) {
                strB = com_alipay_sdk_m_u_h_1285835980_android_content_pm_PackageInfo_packageName(cVarA.a);
            } else {
                strB = n.b();
            }
            PackageInfo packageInfo3 = cVarA.a;
            if (packageInfo3 != null) {
                packageInfo = packageInfo3;
            }
            String strC = com.alipay.sdk.m.m.a.D().c();
            if (strC != null) {
                if (strC.length() > 0) {
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(strC).optJSONObject(strB);
                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                int i = Integer.parseInt(next);
                                if (packageInfo != null && packageInfo.versionCode >= i) {
                                    try {
                                        boolean zA = com.alipay.sdk.m.m.a.D().a(this.a, Integer.parseInt(jSONObjectOptJSONObject.getString(next)));
                                        this.g = zA;
                                        if (zA) {
                                            break;
                                        }
                                    } catch (Exception unused) {
                                        continue;
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            boolean zB2 = n.b(this.f);
            if ((z && !this.g) || zB2 || !b(strB, this.a, this.f)) {
                return a(str, strB, packageInfo, cVarA);
            }
        }
        return "failed";
    }

    public h(Activity activity, com.alipay.sdk.m.s.a aVar, g gVar) {
        this.a = activity;
        this.f = aVar;
        this.e = gVar;
        com.alipay.sdk.m.u.e.d("mspl", "alipaySdk");
    }

    public static boolean a(String str, Context context, com.alipay.sdk.m.s.a aVar) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) == null) {
                com.alipay.sdk.m.k.a.a(aVar, "biz", "BSPDetectFail");
                return false;
            }
            return true;
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "BSPDetectFail", th);
            return false;
        }
    }

    public static boolean b(String str, Context context, com.alipay.sdk.m.s.a aVar) {
        try {
            Intent intent = new Intent();
            intent.setClassName(str, "com.alipay.android.app.flybird.ui.window.FlyBirdWindowActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) == null) {
                com.alipay.sdk.m.k.a.a(aVar, "biz", "BSADetectFail");
                return false;
            }
            return true;
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "BSADetectFail", th);
            return false;
        }
    }

    private String a(String str, String str2, PackageInfo packageInfo) {
        String str3;
        if (packageInfo != null) {
            str3 = packageInfo.versionName;
        } else {
            str3 = "";
        }
        com.alipay.sdk.m.u.e.d("mspl", "pay payInvokeAct");
        com.alipay.sdk.m.s.a aVar = this.f;
        new StringBuilder();
        com.alipay.sdk.m.k.a.a(aVar, "biz", "PgWltVer", O.C(str2, "|", str3));
        Activity activity = this.a;
        com.alipay.sdk.m.s.a aVar2 = this.f;
        com.alipay.sdk.m.k.a.a(activity, aVar2, str, aVar2.d);
        return b(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x023e -> B:163:0x0242). Please report as a decompilation issue!!! */
    private Pair<String, Boolean> a(String str, String str2, com.alipay.sdk.m.s.a aVar) {
        int length;
        int i;
        IRemoteServiceCallback eVar;
        Activity activity;
        int version;
        String strA;
        Activity activity2;
        Activity activity3;
        Activity activity4;
        String strM178x31bb0d12;
        Intent intent = new Intent();
        intent.setPackage(str2);
        intent.setAction(n.c(str2));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb = new StringBuilder("");
        sb.append(jElapsedRealtime);
        sb.append("|");
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        sb.append(length);
        com.alipay.sdk.m.k.a.a(aVar, "biz", "PgBindStarting", sb.toString());
        com.alipay.sdk.m.k.a.a(this.a, aVar, str, aVar.d);
        try {
            try {
                if (!com.alipay.sdk.m.m.a.D().f()) {
                    ComponentName componentNameStartService = this.a.getApplication().startService(intent);
                    if (componentNameStartService == null) {
                        strM178x31bb0d12 = "null";
                    } else {
                        strM178x31bb0d12 = m178x31bb0d12(componentNameStartService);
                    }
                    com.alipay.sdk.m.k.a.a(aVar, "biz", "stSrv", strM178x31bb0d12);
                } else {
                    com.alipay.sdk.m.k.a.a(aVar, "biz", "stSrv", "skipped");
                }
            } catch (Throwable th) {
                com.alipay.sdk.m.k.a.a(aVar, "biz", "ClientBindServiceFailed", th);
                n.a("alipaySdk", "bindServiceFail", this.a, this.f);
                return new Pair<>("failed", Boolean.TRUE);
            }
        } catch (Throwable th2) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "TryStartServiceEx", th2);
        }
        if (com.alipay.sdk.m.m.a.D().b()) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "bindFlg", "imp");
            i = 65;
        } else {
            i = 1;
        }
        a aVar2 = null;
        f fVar = new f(this, aVar2);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.a.getApplicationContext(), intent, fVar, i)) {
            synchronized (this.c) {
                if (this.b == null) {
                    try {
                        this.c.wait(com.alipay.sdk.m.m.a.D().k());
                    } catch (InterruptedException e2) {
                        com.alipay.sdk.m.k.a.a(aVar, "biz", "BindWaitTimeoutEx", e2);
                    }
                }
            }
            IAlixPay iAlixPay = this.b;
            try {
                if (iAlixPay == null) {
                    com.alipay.sdk.m.k.a.b(aVar, "biz", "ClientBindFailed", "");
                    n.a("alipaySdk", "bindServiceTimeout", this.a, this.f);
                    Pair<String, Boolean> pair = new Pair<>("failed", Boolean.TRUE);
                    try {
                        this.a.getApplicationContext().unbindService(fVar);
                    } catch (Throwable th3) {
                        com.alipay.sdk.m.u.e.a(th3);
                    }
                    com.alipay.sdk.m.k.a.a(aVar, "biz", "PgBindEnd", "" + SystemClock.elapsedRealtime());
                    com.alipay.sdk.m.k.a.a(this.a, aVar, str, aVar.d);
                    this.b = null;
                    if (this.d && (activity4 = this.a) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity4, 0);
                        this.d = false;
                    }
                    return pair;
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                com.alipay.sdk.m.k.a.a(aVar, "biz", "PgBinded", "" + jElapsedRealtime2);
                g gVar = this.e;
                if (gVar != null) {
                    gVar.b();
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this.a) == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this.a, 1);
                    this.d = true;
                }
                try {
                    version = iAlixPay.getVersion();
                } catch (Throwable th4) {
                    com.alipay.sdk.m.u.e.a(th4);
                    version = 0;
                }
                eVar = new e(this, aVar2);
                try {
                    if (version >= 3) {
                        iAlixPay.registerCallback03(eVar, str, null);
                    } else {
                        iAlixPay.registerCallback(eVar);
                    }
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                    com.alipay.sdk.m.k.a.a(aVar, "biz", "PgBindPay", "" + jElapsedRealtime3);
                    if (version >= 3) {
                        iAlixPay.r03("biz", "bind_pay", null);
                    }
                    try {
                        if (version >= 2) {
                            HashMap<String, String> mapA = com.alipay.sdk.m.s.a.a(aVar);
                            mapA.put("ts_bind", String.valueOf(jElapsedRealtime));
                            mapA.put("ts_bend", String.valueOf(jElapsedRealtime2));
                            mapA.put("ts_pay", String.valueOf(jElapsedRealtime3));
                            strA = iAlixPay.pay02(str, mapA);
                        } else {
                            strA = iAlixPay.Pay(str);
                        }
                    } catch (Throwable th5) {
                        com.alipay.sdk.m.s.a aVar3 = this.f;
                        if (aVar3 != null && !aVar3.f()) {
                            com.alipay.sdk.m.k.a.a(aVar, "biz", "ClientBindException", th5);
                            n.a("alipaySdk", "bindServiceEx", this.a, this.f);
                            if (com.alipay.sdk.m.m.a.D().u()) {
                                Pair<String, Boolean> pair2 = new Pair<>("failed", Boolean.FALSE);
                                try {
                                    iAlixPay.unregisterCallback(eVar);
                                } catch (Throwable th6) {
                                    com.alipay.sdk.m.u.e.a(th6);
                                }
                                try {
                                    this.a.getApplicationContext().unbindService(fVar);
                                } catch (Throwable th7) {
                                    com.alipay.sdk.m.u.e.a(th7);
                                }
                                com.alipay.sdk.m.k.a.a(aVar, "biz", "PgBindEnd", "" + SystemClock.elapsedRealtime());
                                com.alipay.sdk.m.k.a.a(this.a, aVar, str, aVar.d);
                                this.b = null;
                                if (this.d && (activity2 = this.a) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity2, 0);
                                    this.d = false;
                                }
                                return pair2;
                            }
                        }
                        strA = com.alipay.sdk.m.j.b.a();
                    }
                    try {
                        iAlixPay.unregisterCallback(eVar);
                    } catch (Throwable th8) {
                        com.alipay.sdk.m.u.e.a(th8);
                    }
                    try {
                        this.a.getApplicationContext().unbindService(fVar);
                    } catch (Throwable th9) {
                        com.alipay.sdk.m.u.e.a(th9);
                    }
                    com.alipay.sdk.m.k.a.a(aVar, "biz", "PgBindEnd", "" + SystemClock.elapsedRealtime());
                    com.alipay.sdk.m.k.a.a(this.a, aVar, str, aVar.d);
                    this.b = null;
                    if (this.d && (activity3 = this.a) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity3, 0);
                        this.d = false;
                    }
                    return new Pair<>(strA, Boolean.FALSE);
                } catch (Throwable th10) {
                    th = th10;
                    try {
                        com.alipay.sdk.m.k.a.a(aVar, "biz", "ClientBindFailed", th, "in_bind");
                        Pair<String, Boolean> pair3 = new Pair<>("failed", Boolean.TRUE);
                        if (eVar != null) {
                            try {
                                iAlixPay.unregisterCallback(eVar);
                            } catch (Throwable th11) {
                                com.alipay.sdk.m.u.e.a(th11);
                            }
                        }
                        try {
                            this.a.getApplicationContext().unbindService(fVar);
                        } catch (Throwable th12) {
                            com.alipay.sdk.m.u.e.a(th12);
                        }
                        com.alipay.sdk.m.k.a.a(aVar, "biz", "PgBindEnd", "" + SystemClock.elapsedRealtime());
                        com.alipay.sdk.m.k.a.a(this.a, aVar, str, aVar.d);
                        this.b = null;
                        if (this.d && (activity = this.a) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, 0);
                            this.d = false;
                        }
                        return pair3;
                    } finally {
                    }
                }
            } catch (Throwable th13) {
                th = th13;
                eVar = null;
            }
        } else {
            throw new Throwable("bindService fail");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0186 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(java.lang.String r10, java.lang.String r11, android.content.pm.PackageInfo r12, com.alipay.sdk.m.u.n.c r13) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.m.u.h.a(java.lang.String, java.lang.String, android.content.pm.PackageInfo, com.alipay.sdk.m.u.n$c):java.lang.String");
    }
}
