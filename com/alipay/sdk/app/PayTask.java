package com.alipay.sdk.app;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alipay.sdk.app.PayResultActivity;
import com.alipay.sdk.m.m.a;
import com.alipay.sdk.m.q.f;
import com.alipay.sdk.m.s.a;
import com.alipay.sdk.m.u.e;
import com.alipay.sdk.m.u.h;
import com.alipay.sdk.m.u.i;
import com.alipay.sdk.m.u.l;
import com.alipay.sdk.m.u.n;
import com.alipay.sdk.util.H5PayResultModel;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class PayTask {
    public static final Object h = h.class;
    public static long i;
    public Activity a;
    public com.alipay.sdk.m.x.a b;
    public final String c = "wappaygw.alipay.com/service/rest.htm";
    public final String d = "mclient.alipay.com/service/rest.htm";
    public final String e = "mclient.alipay.com/home/exterfaceAssign.htm";
    public final String f = "mclient.alipay.com/cashier/mobilepay.htm";
    public Map<String, c> g = new HashMap();

    /* renamed from: com_alipay_sdk_app_PayTask_-1435052176_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m169xcb198e90(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1435052176);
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

    public static String com_alipay_sdk_app_PayTask_1160360929_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1160360929);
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

    public String getVersion() {
        return "15.8.15";
    }

    public class c {
        public String a;
        public String b;
        public String c;
        public String d;

        public String a() {
            return this.c;
        }

        public String b() {
            return this.a;
        }

        public String c() {
            return this.b;
        }

        public String d() {
            return this.d;
        }

        public void a(String str) {
            this.c = str;
        }

        public void b(String str) {
            this.a = str;
        }

        public void c(String str) {
            this.b = str;
        }

        public void d(String str) {
            this.d = str;
        }

        public c() {
            this.a = "";
            this.b = "";
            this.c = "";
            this.d = "";
        }

        public /* synthetic */ c(PayTask payTask, a aVar) {
            this();
        }
    }

    private boolean a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
        String str2;
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                str2 = "";
                break;
            }
            String str3 = strArr[i2];
            if (!TextUtils.isEmpty(map.get(str3))) {
                str2 = map.get(str3);
                break;
            }
            i2++;
        }
        if (TextUtils.isEmpty(str2)) {
            return !z2;
        }
        if (z) {
            sb.append("&");
            sb.append(str);
            sb.append("=\"");
            sb.append(str2);
            sb.append("\"");
            return true;
        }
        sb.append(str);
        sb.append("=\"");
        sb.append(str2);
        sb.append("\"");
        return true;
    }

    public static String a(com.alipay.sdk.m.s.a aVar, String str, List<a.b> list, String str2, Activity activity) {
        n.c cVarA = n.a(aVar, activity, list);
        if (cVarA == null || cVarA.a(aVar) || cVarA.a() || !TextUtils.equals(m169xcb198e90(cVarA.a), "hk.alipay.wallet")) {
            return str2;
        }
        e.b("mspl", "PayTask not_login");
        String strValueOf = String.valueOf(str.hashCode());
        Object obj = new Object();
        HashMap<String, Object> map = PayResultActivity.c;
        map.put(strValueOf, obj);
        Intent intent = new Intent(activity, (Class<?>) PayResultActivity.class);
        intent.putExtra("orderSuffix", str);
        intent.putExtra("externalPkgName", activity.getPackageName());
        intent.putExtra("phonecashier.pay.hash", strValueOf);
        a.C0032a.a(aVar, intent);
        AppJumpProxy.startActivity(activity, intent, (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_app_PayTask_a_android_app_Activity_startActivity"));
        synchronized (map.get(strValueOf)) {
            try {
                e.b("mspl", "PayTask wait");
                map.get(strValueOf).wait();
            } catch (InterruptedException unused) {
                e.b("mspl", "PayTask interrupted");
                return com.alipay.sdk.m.j.b.a();
            }
        }
        String str3 = PayResultActivity.b.b;
        e.b("mspl", O.C("PayTask ret: ", str3));
        return str3;
    }

    private String a(com.alipay.sdk.m.s.a aVar, String str) {
        showLoading();
        com.alipay.sdk.m.j.c cVarB = null;
        try {
            JSONObject jSONObjectC = new f().a(aVar, this.a.getApplicationContext(), str).c();
            String strOptString = jSONObjectC.optString("end_code", null);
            List<com.alipay.sdk.m.r.b> listA = com.alipay.sdk.m.r.b.a(jSONObjectC.optJSONObject("form").optJSONObject("onload"));
            for (int i2 = 0; i2 < listA.size(); i2++) {
                if (listA.get(i2).a() == com.alipay.sdk.m.r.a.Update) {
                    com.alipay.sdk.m.r.b.a(listA.get(i2));
                }
            }
            a(aVar, jSONObjectC);
            dismissLoading();
            com.alipay.sdk.m.k.a.a(this.a, aVar, str, aVar.d);
            for (int i3 = 0; i3 < listA.size(); i3++) {
                com.alipay.sdk.m.r.b bVar = listA.get(i3);
                if (bVar.a() == com.alipay.sdk.m.r.a.WapPay) {
                    return a(aVar, bVar);
                }
                if (bVar.a() == com.alipay.sdk.m.r.a.OpenWeb) {
                    return a(aVar, bVar, strOptString);
                }
            }
        } catch (IOException e) {
            cVarB = com.alipay.sdk.m.j.c.b(com.alipay.sdk.m.j.c.NETWORK_ERROR.b());
            com.alipay.sdk.m.k.a.a(aVar, "net", e);
        } catch (Throwable th) {
            e.a(th);
            com.alipay.sdk.m.k.a.a(aVar, "biz", "H5PayDataAnalysisError", th);
        } finally {
            dismissLoading();
            com.alipay.sdk.m.k.a.a(this.a, aVar, str, aVar.d);
        }
        if (cVarB == null) {
            cVarB = com.alipay.sdk.m.j.c.b(com.alipay.sdk.m.j.c.FAILED.b());
        }
        return com.alipay.sdk.m.j.b.a(cVarB.b(), cVarB.a(), "");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
    
        r3 = r2.c();
        r6 = com.alipay.sdk.m.j.b.a(java.lang.Integer.valueOf(r3[1]).intValue(), r3[0], com.alipay.sdk.m.u.n.e(r11, r3[2]));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(com.alipay.sdk.m.s.a r11, com.alipay.sdk.m.r.b r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.a(com.alipay.sdk.m.s.a, com.alipay.sdk.m.r.b, java.lang.String):java.lang.String");
    }

    private String a(com.alipay.sdk.m.s.a aVar, com.alipay.sdk.m.r.b bVar) {
        String[] strArrC = bVar.c();
        Intent intent = new Intent(this.a, (Class<?>) H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", strArrC[0]);
        if (strArrC.length == 2) {
            bundle.putString("cookie", strArrC[1]);
        }
        intent.putExtras(bundle);
        a.C0032a.a(aVar, intent);
        AppJumpProxy.startActivity(this.a, intent, (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_app_PayTask_a_android_app_Activity_startActivity"));
        Object obj = h;
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException e) {
                e.a(e);
                return com.alipay.sdk.m.j.b.a();
            }
        }
        String strD = com.alipay.sdk.m.j.b.d();
        return TextUtils.isEmpty(strD) ? com.alipay.sdk.m.j.b.a() : strD;
    }

    public class b implements h.g {
        @Override // com.alipay.sdk.m.u.h.g
        public void b() {
        }

        @Override // com.alipay.sdk.m.u.h.g
        public void a() {
            PayTask.this.dismissLoading();
        }

        public b() {
        }
    }

    private h.g a() {
        return new b();
    }

    public void showLoading() {
        com.alipay.sdk.m.x.a aVar = this.b;
        if (aVar != null) {
            aVar.d();
        }
    }

    public void dismissLoading() {
        com.alipay.sdk.m.x.a aVar = this.b;
        if (aVar != null) {
            aVar.a();
            this.b = null;
        }
    }

    public synchronized String fetchTradeToken() {
        return i.a(new com.alipay.sdk.m.s.a(this.a, "", "fetchTradeToken"), this.a.getApplicationContext());
    }

    public class a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ String a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ H5PayCallback c;

        @Override // java.lang.Runnable
        public void run() {
            H5PayResultModel h5PayResultModelH5Pay = PayTask.this.h5Pay(new com.alipay.sdk.m.s.a(PayTask.this.a, this.a, "payInterceptorWithUrl"), this.a, this.b);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inc finished: ");
            sb.append(h5PayResultModelH5Pay.getResultCode());
            e.d("mspl", StringBuilderCache.release(sb));
            this.c.onPayResult(h5PayResultModelH5Pay);
        }

        public a(String str, boolean z, H5PayCallback h5PayCallback) {
            this.a = str;
            this.b = z;
            this.c = h5PayCallback;
        }
    }

    public static final String a(String... strArr) {
        if (strArr == null) {
            return "";
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    public PayTask(Activity activity) {
        this.a = activity;
        com.alipay.sdk.m.s.b.d().a(this.a);
        this.b = new com.alipay.sdk.m.x.a(activity, "去支付宝付款");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053 A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:10:0x0020, B:12:0x0046, B:14:0x0053, B:15:0x0058), top: B:24:0x0020 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r7) {
        /*
            java.lang.String r4 = "sc"
            java.lang.String r6 = ""
            android.content.pm.PackageManager r2 = r7.getPackageManager()     // Catch: java.lang.Exception -> L1a
            java.lang.String r1 = r7.getPackageName()     // Catch: java.lang.Exception -> L1a
            r0 = 0
            android.content.pm.PackageInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r2, r1, r0)     // Catch: java.lang.Exception -> L1a
            java.lang.String r5 = r0.versionName     // Catch: java.lang.Exception -> L1a
            java.lang.String r2 = com_alipay_sdk_app_PayTask_1160360929_android_content_pm_PackageInfo_packageName(r0)     // Catch: java.lang.Exception -> L18
            goto L20
        L18:
            r0 = move-exception
            goto L1c
        L1a:
            r0 = move-exception
            r5 = r6
        L1c:
            com.alipay.sdk.m.u.e.a(r0)
            r2 = r6
        L20:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L5d
            r3.<init>()     // Catch: java.lang.Throwable -> L5d
            java.lang.String r1 = "appkey"
            java.lang.String r0 = "2014052600006128"
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r1 = "ty"
            java.lang.String r0 = "and_lite"
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r1 = "sv"
            java.lang.String r0 = "h.a.3.8.15"
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = "an"
            r3.put(r0, r2)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = "av"
            r3.put(r0, r5)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r2 = "sdk_start_time"
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L5d
            r3.put(r2, r0)     // Catch: java.lang.Throwable -> L5d
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L5d
            if (r0 != 0) goto L58
            java.lang.String r0 = "h5tonative"
            r3.put(r4, r0)     // Catch: java.lang.Throwable -> L5d
        L58:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)     // Catch: java.lang.Throwable -> L5d
            return r0
        L5d:
            r0 = move-exception
            com.alipay.sdk.m.u.e.a(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.a(android.content.Context):java.lang.String");
    }

    public static synchronized boolean fetchSdkConfig(Context context) {
        try {
            com.alipay.sdk.m.s.b.d().a(context);
            long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (jElapsedRealtime - i < com.alipay.sdk.m.m.a.D().d()) {
                return false;
            }
            i = jElapsedRealtime;
            com.alipay.sdk.m.m.a.D().a(com.alipay.sdk.m.s.a.h(), context.getApplicationContext(), false, 4);
            return true;
        } catch (Exception e) {
            e.a(e);
            return false;
        }
    }

    public synchronized String fetchOrderInfoFromH5PayUrl(String str) {
        String str2;
        String str3;
        String str4;
        try {
            if (!TextUtils.isEmpty(str)) {
                String strTrim = str.trim();
                if (strTrim.startsWith("https://wappaygw.alipay.com/service/rest.htm") || strTrim.startsWith("http://wappaygw.alipay.com/service/rest.htm")) {
                    String strTrim2 = strTrim.replaceFirst("(http|https)://wappaygw.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(strTrim2)) {
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + n.a("<request_token>", "</request_token>", n.b(strTrim2).get("req_data")) + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + a(this.a) + "\"";
                    }
                }
                if (strTrim.startsWith("https://mclient.alipay.com/service/rest.htm") || strTrim.startsWith("http://mclient.alipay.com/service/rest.htm")) {
                    String strTrim3 = strTrim.replaceFirst("(http|https)://mclient.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(strTrim3)) {
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + n.a("<request_token>", "</request_token>", n.b(strTrim3).get("req_data")) + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + a(this.a) + "\"";
                    }
                }
                if ((strTrim.startsWith("https://mclient.alipay.com/home/exterfaceAssign.htm") || strTrim.startsWith("http://mclient.alipay.com/home/exterfaceAssign.htm")) && ((strTrim.contains("alipay.wap.create.direct.pay.by.user") || strTrim.contains("create_forex_trade_wap")) && !TextUtils.isEmpty(strTrim.replaceFirst("(http|https)://mclient.alipay.com/home/exterfaceAssign.htm\\?", "").trim()))) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", str);
                    jSONObject.put("bizcontext", a(this.a));
                    return "new_external_info==" + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                a aVar = null;
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(http|https)://(maliprod\\.alipay\\.com/w/trade_pay\\.do.?|mali\\.alipay\\.com/w/trade_pay\\.do.?|mclient\\.alipay\\.com/w/trade_pay\\.do.?)").matcher(str).find()) {
                    String strA = n.a("?", "", str);
                    if (!TextUtils.isEmpty(strA)) {
                        Map<String, String> mapB = n.b(strA);
                        StringBuilder sb = new StringBuilder();
                        if (a(false, true, "trade_no", sb, mapB, "trade_no", "alipay_trade_no")) {
                            a(true, false, "pay_phase_id", sb, mapB, "payPhaseId", "pay_phase_id", "out_relation_id");
                            sb.append("&biz_sub_type=\"TRADE\"");
                            sb.append("&biz_type=\"trade\"");
                            String str5 = mapB.get("app_name");
                            if (TextUtils.isEmpty(str5) && !TextUtils.isEmpty(mapB.get("cid"))) {
                                str5 = "ali1688";
                            } else if (TextUtils.isEmpty(str5) && (!TextUtils.isEmpty(mapB.get("sid")) || !TextUtils.isEmpty(mapB.get("s_id")))) {
                                str5 = "tb";
                            }
                            sb.append("&app_name=\"" + str5 + "\"");
                            if (!a(true, true, "extern_token", sb, mapB, "extern_token", "cid", "sid", "s_id")) {
                                return "";
                            }
                            a(true, false, "appenv", sb, mapB, "appenv");
                            sb.append("&pay_channel_id=\"alipay_sdk\"");
                            c cVar = new c(this, aVar);
                            cVar.b(mapB.get("return_url"));
                            cVar.c(mapB.get("show_url"));
                            cVar.a(mapB.get("pay_order_id"));
                            String str6 = sb.toString() + "&bizcontext=\"" + a(this.a) + "\"";
                            this.g.put(str6, cVar);
                            return str6;
                        }
                    }
                }
                if (strTrim.startsWith("https://mclient.alipay.com/cashier/mobilepay.htm") || strTrim.startsWith("http://mclient.alipay.com/cashier/mobilepay.htm") || (EnvUtils.isSandBox() && strTrim.contains("mobileclientgw.alipaydev.com/cashier/mobilepay.htm"))) {
                    String strA2 = a(this.a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("url", strTrim);
                    jSONObject2.put("bizcontext", strA2);
                    return String.format("new_external_info==%s", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                }
                if (com.alipay.sdk.m.m.a.D().h() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^https?://(maliprod\\.alipay\\.com|mali\\.alipay\\.com)/batch_payment\\.do\\?").matcher(strTrim).find()) {
                    Uri uri = Uri.parse(strTrim);
                    String queryParameter = uri.getQueryParameter("return_url");
                    String queryParameter2 = uri.getQueryParameter("show_url");
                    String queryParameter3 = uri.getQueryParameter("pay_order_id");
                    String strA3 = a(uri.getQueryParameter("trade_nos"), uri.getQueryParameter("alipay_trade_no"));
                    String strA4 = a(uri.getQueryParameter("payPhaseId"), uri.getQueryParameter("pay_phase_id"), uri.getQueryParameter("out_relation_id"));
                    String[] strArr = new String[4];
                    strArr[0] = uri.getQueryParameter("app_name");
                    if (!TextUtils.isEmpty(uri.getQueryParameter("cid"))) {
                        str2 = "ali1688";
                    } else {
                        str2 = "";
                    }
                    strArr[1] = str2;
                    if (!TextUtils.isEmpty(uri.getQueryParameter("sid"))) {
                        str3 = "tb";
                    } else {
                        str3 = "";
                    }
                    strArr[2] = str3;
                    if (!TextUtils.isEmpty(uri.getQueryParameter("s_id"))) {
                        str4 = "tb";
                    } else {
                        str4 = "";
                    }
                    strArr[3] = str4;
                    String strA5 = a(strArr);
                    String strA6 = a(uri.getQueryParameter("extern_token"), uri.getQueryParameter("cid"), uri.getQueryParameter("sid"), uri.getQueryParameter("s_id"));
                    String strA7 = a(uri.getQueryParameter("appenv"));
                    if (!TextUtils.isEmpty(strA3) && !TextUtils.isEmpty(strA5) && !TextUtils.isEmpty(strA6)) {
                        String str7 = String.format("trade_no=\"%s\"&pay_phase_id=\"%s\"&biz_type=\"trade\"&biz_sub_type=\"TRADE\"&app_name=\"%s\"&extern_token=\"%s\"&appenv=\"%s\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"%s\"", strA3, strA4, strA5, strA6, strA7, a(this.a));
                        c cVar2 = new c(this, null);
                        cVar2.b(queryParameter);
                        cVar2.c(queryParameter2);
                        cVar2.a(queryParameter3);
                        cVar2.d(strA3);
                        this.g.put(str7, cVar2);
                        return str7;
                    }
                }
            }
        } catch (Throwable th) {
            e.a(th);
        }
        return "";
    }

    public synchronized String pay(String str, boolean z) {
        if (com.alipay.sdk.m.u.b.a()) {
            return com.alipay.sdk.m.j.b.b();
        }
        return a(new com.alipay.sdk.m.s.a(this.a, str, "pay"), str, z);
    }

    private void a(com.alipay.sdk.m.s.a aVar, JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("tid");
            String strOptString2 = jSONObject.optString("client_key");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                com.alipay.sdk.m.t.a.a(com.alipay.sdk.m.s.b.d().b()).a(strOptString, strOptString2);
            }
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "ParserTidClientKeyEx", th);
        }
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        com.alipay.sdk.m.s.a aVar;
        String strA;
        if (com.alipay.sdk.m.u.b.a()) {
            strA = com.alipay.sdk.m.j.b.b();
            aVar = null;
        } else {
            aVar = new com.alipay.sdk.m.s.a(this.a, str, "payV2");
            strA = a(aVar, str, z);
        }
        return l.a(aVar, strA);
    }

    private String a(String str, String str2) {
        new StringBuilder();
        String strC = O.C(str2, "={");
        return str.substring(str.indexOf(strC) + strC.length(), str.lastIndexOf("}"));
    }

    private String a(String str, com.alipay.sdk.m.s.a aVar) {
        String strA = aVar.a(str);
        if (strA.contains("paymethod=\"expressGateway\"")) {
            return a(aVar, strA);
        }
        List<a.b> listL = com.alipay.sdk.m.m.a.D().l();
        if (!com.alipay.sdk.m.m.a.D().h || listL == null) {
            listL = com.alipay.sdk.m.j.a.d;
        }
        if (n.a(aVar, (Context) this.a, listL, true)) {
            h hVar = new h(this.a, aVar, a());
            e.d("mspl", "pay inner started: ".concat(strA));
            String strA2 = hVar.a(strA, false);
            if (!TextUtils.isEmpty(strA2)) {
                StringBuilder sb = new StringBuilder("resultStatus={");
                com.alipay.sdk.m.j.c cVar = com.alipay.sdk.m.j.c.ACTIVITY_NOT_START_EXIT;
                sb.append(cVar.b());
                sb.append("}");
                if (strA2.contains(sb.toString())) {
                    n.a("alipaySdk", "startActivityEx", this.a, aVar);
                    if (com.alipay.sdk.m.m.a.D().A()) {
                        strA2 = hVar.a(strA, true);
                    } else {
                        strA2 = strA2.replace("resultStatus={" + cVar.b() + "}", "resultStatus={" + com.alipay.sdk.m.j.c.CANCELED.b() + "}");
                    }
                }
            }
            e.d("mspl", "pay inner raw result: " + strA2);
            hVar.a();
            boolean zW = com.alipay.sdk.m.m.a.D().w();
            if (TextUtils.equals(strA2, "failed") || TextUtils.equals(strA2, "scheme_failed") || (zW && aVar.e())) {
                com.alipay.sdk.m.k.a.a(aVar, "biz", "LogBindCalledH5");
                return a(aVar, strA);
            }
            if (TextUtils.isEmpty(strA2)) {
                return com.alipay.sdk.m.j.b.a();
            }
            if (strA2.contains("{\"isLogin\":\"false\"}")) {
                com.alipay.sdk.m.k.a.a(aVar, "biz", "LogHkLoginByIntent");
                return a(aVar, strA, listL, strA2, this.a);
            }
            return strA2;
        }
        com.alipay.sdk.m.k.a.a(aVar, "biz", "LogCalledH5");
        return a(aVar, strA);
    }

    private String a(String str, Map<String, String> map) {
        String strC;
        boolean zEquals = "9000".equals(map.get("resultStatus"));
        String str2 = map.get("result");
        c cVarRemove = this.g.remove(str);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str2.length() > 15) {
            String strA = a(n.a("&callBackUrl=\"", "\"", str2), n.a("&call_back_url=\"", "\"", str2), n.a("&return_url=\"", "\"", str2), URLDecoder.decode(n.a("&return_url=", "&", str2), "utf-8"), URLDecoder.decode(n.a("&callBackUrl=", "&", str2), "utf-8"), n.a("call_back_url=\"", "\"", str2));
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
        }
        if (cVarRemove != null) {
            if (zEquals) {
                strC = cVarRemove.b();
            } else {
                strC = cVarRemove.c();
            }
            if (!TextUtils.isEmpty(strC)) {
                return strC;
            }
            return com.alipay.sdk.m.m.a.D().r();
        }
        return "";
    }

    public synchronized boolean payInterceptorWithUrl(String str, boolean z, H5PayCallback h5PayCallback) {
        String strFetchOrderInfoFromH5PayUrl;
        strFetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(strFetchOrderInfoFromH5PayUrl)) {
            e.d("mspl", O.C("intercepted: ", strFetchOrderInfoFromH5PayUrl));
            ThreadMethodProxy.start(new TransmitThread(new a(strFetchOrderInfoFromH5PayUrl, z, h5PayCallback)));
        }
        return !TextUtils.isEmpty(strFetchOrderInfoFromH5PayUrl);
    }

    public synchronized H5PayResultModel h5Pay(com.alipay.sdk.m.s.a aVar, String str, boolean z) {
        H5PayResultModel h5PayResultModel;
        h5PayResultModel = new H5PayResultModel();
        try {
            String[] strArrSplit = a(aVar, str, z).split(";");
            HashMap map = new HashMap();
            for (String str2 : strArrSplit) {
                int iIndexOf = str2.indexOf("={");
                if (iIndexOf >= 0) {
                    String strSubstring = str2.substring(0, iIndexOf);
                    map.put(strSubstring, a(str2, strSubstring));
                }
            }
            if (map.containsKey("resultStatus")) {
                h5PayResultModel.setResultCode((String) map.get("resultStatus"));
            }
            h5PayResultModel.setReturnUrl(a(str, map));
            if (TextUtils.isEmpty(h5PayResultModel.getReturnUrl())) {
                com.alipay.sdk.m.k.a.b(aVar, "biz", "H5CbUrlEmpty", "");
            }
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "H5CbEx", th);
            e.a(th);
        }
        return h5PayResultModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056 A[Catch: all -> 0x01ec, TryCatch #2 {, blocks: (B:5:0x000f, B:6:0x0012, B:8:0x001b, B:10:0x002f, B:11:0x0033, B:12:0x004e, B:14:0x0056, B:15:0x0059, B:17:0x005d, B:19:0x0065, B:21:0x0076, B:23:0x007e, B:34:0x0111, B:36:0x0159, B:37:0x0166, B:31:0x00c8, B:41:0x0188, B:43:0x01d0, B:44:0x01dd, B:45:0x01eb, B:24:0x008b, B:26:0x0092, B:28:0x00a7, B:30:0x00c1), top: B:53:0x000f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d A[Catch: all -> 0x01ec, TryCatch #2 {, blocks: (B:5:0x000f, B:6:0x0012, B:8:0x001b, B:10:0x002f, B:11:0x0033, B:12:0x004e, B:14:0x0056, B:15:0x0059, B:17:0x005d, B:19:0x0065, B:21:0x0076, B:23:0x007e, B:34:0x0111, B:36:0x0159, B:37:0x0166, B:31:0x00c8, B:41:0x0188, B:43:0x01d0, B:44:0x01dd, B:45:0x01eb, B:24:0x008b, B:26:0x0092, B:28:0x00a7, B:30:0x00c1), top: B:53:0x000f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008b A[Catch: all -> 0x01ec, TryCatch #2 {, blocks: (B:5:0x000f, B:6:0x0012, B:8:0x001b, B:10:0x002f, B:11:0x0033, B:12:0x004e, B:14:0x0056, B:15:0x0059, B:17:0x005d, B:19:0x0065, B:21:0x0076, B:23:0x007e, B:34:0x0111, B:36:0x0159, B:37:0x0166, B:31:0x00c8, B:41:0x0188, B:43:0x01d0, B:44:0x01dd, B:45:0x01eb, B:24:0x008b, B:26:0x0092, B:28:0x00a7, B:30:0x00c1), top: B:53:0x000f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0159 A[Catch: all -> 0x01ec, PHI: r4
      0x0159: PHI (r4v6 java.lang.String) = (r4v4 java.lang.String), (r4v7 java.lang.String) binds: [B:33:0x0110, B:35:0x0157] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {, blocks: (B:5:0x000f, B:6:0x0012, B:8:0x001b, B:10:0x002f, B:11:0x0033, B:12:0x004e, B:14:0x0056, B:15:0x0059, B:17:0x005d, B:19:0x0065, B:21:0x0076, B:23:0x007e, B:34:0x0111, B:36:0x0159, B:37:0x0166, B:31:0x00c8, B:41:0x0188, B:43:0x01d0, B:44:0x01dd, B:45:0x01eb, B:24:0x008b, B:26:0x0092, B:28:0x00a7, B:30:0x00c1), top: B:53:0x000f, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b A[Catch: all -> 0x01ec, TryCatch #2 {, blocks: (B:5:0x000f, B:6:0x0012, B:8:0x001b, B:10:0x002f, B:11:0x0033, B:12:0x004e, B:14:0x0056, B:15:0x0059, B:17:0x005d, B:19:0x0065, B:21:0x0076, B:23:0x007e, B:34:0x0111, B:36:0x0159, B:37:0x0166, B:31:0x00c8, B:41:0x0188, B:43:0x01d0, B:44:0x01dd, B:45:0x01eb, B:24:0x008b, B:26:0x0092, B:28:0x00a7, B:30:0x00c1), top: B:53:0x000f, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized java.lang.String a(com.alipay.sdk.m.s.a r12, java.lang.String r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.a(com.alipay.sdk.m.s.a, java.lang.String, boolean):java.lang.String");
    }
}
