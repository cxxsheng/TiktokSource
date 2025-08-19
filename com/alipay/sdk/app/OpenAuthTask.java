package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.m.a;
import com.alipay.sdk.m.s.a;
import com.alipay.sdk.m.u.e;
import com.alipay.sdk.m.u.n;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class OpenAuthTask {
    public static final Map<String, Callback> e = new ConcurrentHashMap();
    public static long f = -1;
    public volatile boolean a = false;
    public final Activity b;
    public Callback c;
    public final Handler d;

    public interface Callback {
        void onResult(int i, String str, Bundle bundle);
    }

    public static String com_alipay_sdk_app_OpenAuthTask_848441237_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(848441237);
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

    public final class b implements Runnable {
        public CallbackRunnable _d_p;
        public final int a;
        public final String b;
        public final Bundle c;

        @Override // java.lang.Runnable
        public void run() {
            if (OpenAuthTask.this.c != null) {
                OpenAuthTask.this.c.onResult(this.a, this.b, this.c);
            }
        }

        public b(int i, String str, Bundle bundle) {
            this.a = i;
            this.b = str;
            this.c = bundle;
        }

        public /* synthetic */ b(OpenAuthTask openAuthTask, int i, String str, Bundle bundle, a aVar) {
            this(i, str, bundle);
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BizType.values().length];
            a = iArr;
            try {
                iArr[BizType.Deduct.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BizType.AccountAuth.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BizType.Invoice.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public OpenAuthTask(Activity activity) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OpenAuthTask_<init>_d");
        this.d = transmitHandler;
        this.b = activity;
        com.alipay.sdk.m.s.b.d().a(activity);
    }

    private String a(BizType bizType, Map<String, String> map) {
        if (bizType != null) {
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter("appId", bizType.appId);
            if (a.a[bizType.ordinal()] == 1) {
                builderAppendQueryParameter.appendQueryParameter("appClearTop", "false").appendQueryParameter("startMultApp", "YES");
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            return builderAppendQueryParameter.build().toString();
        }
        throw new RuntimeException("missing bizType");
    }

    public enum BizType {
        Invoice("20000920"),
        AccountAuth("20000067"),
        Deduct("60000157");

        public String appId;

        BizType(String str) {
            this.appId = str;
        }
    }

    public static void a(String str, int i, String str2, Bundle bundle) {
        Callback callbackRemove = e.remove(str);
        if (callbackRemove != null) {
            try {
                callbackRemove.onResult(i, str2, bundle);
            } catch (Throwable th) {
                e.a(th);
            }
        }
    }

    private String a(long j, String str, BizType bizType, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("startTime", String.valueOf(j));
        jSONObject.put("session", str);
        jSONObject.put("package", this.b.getPackageName());
        if (bizType != null) {
            jSONObject.put("appId", bizType.appId);
        }
        jSONObject.put("sdkVersion", "h.a.3.8.15");
        jSONObject.put("mqpURL", str2);
        return Base64.encodeToString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(Charset.forName("UTF-8")), 2);
    }

    public void execute(String str, BizType bizType, Map<String, String> map, Callback callback, boolean z) {
        Activity activity = this.b;
        String strValueOf = String.valueOf(map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("oa-");
        sb.append(bizType);
        com.alipay.sdk.m.s.a aVar = new com.alipay.sdk.m.s.a(activity, strValueOf, StringBuilderCache.release(sb));
        this.c = callback;
        if (a(aVar, str, bizType, map, z)) {
            com.alipay.sdk.m.k.a.b(this.b, aVar, "", aVar.d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean a(com.alipay.sdk.m.s.a aVar, String str, BizType bizType, Map<String, String> map, boolean z) {
        PackageInfo packageInfo;
        String strA;
        if (this.a) {
            this.d.post(new b(this, ReportExperiment.REPORT_RANDOM_MAX, "该 OpenAuthTask 已在执行", null, 0 == true ? 1 : 0));
            return true;
        }
        this.a = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f <= PageSessionHandleDelay.DEFAULT) {
            this.d.post(new b(this, 5000, "3s 内重复支付", null, 0 == true ? 1 : 0));
            return true;
        }
        f = jElapsedRealtime;
        com.alipay.sdk.m.j.a.a("");
        String strA2 = n.a(32);
        HashMap map2 = new HashMap(map);
        map2.put("mqpPkgName", this.b.getPackageName());
        map2.put("mqpScene", "sdk");
        List<a.b> listL = com.alipay.sdk.m.m.a.D().l();
        if (!com.alipay.sdk.m.m.a.D().h || listL == null) {
            listL = com.alipay.sdk.m.j.a.d;
        }
        n.c cVarA = n.a(aVar, this.b, listL);
        if (cVarA != null && !cVarA.a(aVar) && !cVarA.a() && (packageInfo = cVarA.a) != null) {
            try {
                if (packageInfo.versionCode >= 122) {
                    try {
                        HashMap<String, String> mapA = com.alipay.sdk.m.s.a.a(aVar);
                        mapA.put("ts_scheme", String.valueOf(SystemClock.elapsedRealtime()));
                        map2.put("mqpLoc", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapA)));
                    } catch (Throwable th) {
                        com.alipay.sdk.m.k.a.a(aVar, "biz", "OpenAuthLocEx", th);
                    }
                    String strA3 = a(bizType, map2);
                    e.put(strA2, this.c);
                    try {
                        strA = a(jElapsedRealtime, strA2, bizType, strA3);
                    } catch (JSONException e2) {
                        com.alipay.sdk.m.k.a.a(aVar, "biz", "JSONEx", e2);
                        strA = null;
                    }
                    if (TextUtils.isEmpty(strA)) {
                        this.d.post(new b(this, ReportExperiment.REPORT_RANDOM_MAX, "参数错误", null, 0 == true ? 1 : 0));
                        return true;
                    }
                    Intent intent = new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter("appId", "20001129").appendQueryParameter("payload", strA).build());
                    intent.addFlags(268435456);
                    intent.setPackage(com_alipay_sdk_app_OpenAuthTask_848441237_android_content_pm_PackageInfo_packageName(cVarA.a));
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("");
                        sb.append(jElapsedRealtime);
                        com.alipay.sdk.m.k.a.a(aVar, "biz", "PgOpenStarting", StringBuilderCache.release(sb));
                        a.C0032a.a(aVar, strA2);
                        AppJumpProxy.startActivity(this.b, intent, (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_app_OpenAuthTask_a_android_app_Activity_startActivity"));
                        return false;
                    } catch (Throwable th2) {
                        com.alipay.sdk.m.k.a.a(aVar, "biz", "StartWalletEx", th2);
                        return false;
                    }
                }
            } catch (Throwable unused) {
                this.d.post(new b(this, ReportExperiment.REPORT_RANDOM_MAX, "业务参数错误", null, 0 == true ? 1 : 0));
                return true;
            }
        }
        if (z) {
            map2.put("mqpScheme", String.valueOf(str));
            map2.put("mqpNotifyName", strA2);
            map2.put("mqpScene", "landing");
            String strA4 = a(bizType, map2);
            Intent intent2 = new Intent(this.b, (Class<?>) H5OpenAuthActivity.class);
            intent2.putExtra("url", String.format("https://render.alipay.com/p/s/i?scheme=%s", Uri.encode(strA4)));
            a.C0032a.a(aVar, intent2);
            AppJumpProxy.startActivity(this.b, intent2, (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_app_OpenAuthTask_a_android_app_Activity_startActivity"));
            return false;
        }
        this.d.post(new b(this, 4001, "支付宝未安装或签名错误", null, 0 == true ? 1 : 0));
        return true;
    }
}
