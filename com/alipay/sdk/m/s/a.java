package com.alipay.sdk.m.s;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.u.e;
import com.alipay.sdk.m.u.n;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class a {
    public String a;
    public String b;
    public Context c;
    public final String d;
    public final long e;
    public final int f;
    public final String g;
    public boolean h = false;
    public boolean i = false;
    public boolean j = false;
    public final ActivityInfo k;
    public final com.alipay.sdk.m.k.b l;

    public static String com_alipay_sdk_m_s_a_1854044240_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1854044240);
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

    public static a h() {
        return null;
    }

    public Context a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.i;
    }

    public boolean e() {
        return this.h;
    }

    public boolean f() {
        return this.j;
    }

    private JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ap_link_token", this.d);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public void a(boolean z) {
        this.i = z;
    }

    public void b(boolean z) {
        this.h = z;
    }

    public void c(boolean z) {
        this.j = z;
    }

    private String b(String str) {
        return a(new JSONObject(str));
    }

    private boolean f(String str) {
        return !str.contains("\"&");
    }

    /* renamed from: com.alipay.sdk.m.s.a$a, reason: collision with other inner class name */
    public static final class C0032a {
        public static final HashMap<UUID, a> a = new HashMap<>();
        public static final HashMap<String, a> b = new HashMap<>();

        public static a a(Intent intent) {
            if (intent == null) {
                return null;
            }
            Serializable serializableExtra = intent.getSerializableExtra("i_uuid_b_c");
            if (!(serializableExtra instanceof UUID)) {
                return null;
            }
            return a.remove(serializableExtra);
        }

        public static a a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return b.remove(str);
        }

        public static void a(a aVar, String str) {
            if (aVar != null && !TextUtils.isEmpty(str)) {
                b.put(str, aVar);
            }
        }

        public static void a(a aVar, Intent intent) {
            if (aVar != null && intent != null) {
                UUID uuidRandomUUID = UUID.randomUUID();
                a.put(uuidRandomUUID, aVar);
                intent.putExtra("i_uuid_b_c", uuidRandomUUID);
            }
        }
    }

    private String d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str.substring(19));
            jSONObject.put("bizcontext", b(jSONObject.optString("bizcontext")));
            return O.C("new_external_info==", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Throwable unused) {
            return str;
        }
    }

    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.startsWith("new_external_info==")) {
            return d(str);
        }
        if (f(str)) {
            return c(str);
        }
        return e(str);
    }

    private String c(String str) {
        try {
            String strA = a(str, "&", "bizcontext=");
            if (TextUtils.isEmpty(strA)) {
                new StringBuilder();
                return O.C(str, "&", a("bizcontext=", ""));
            }
            int iIndexOf = str.indexOf(strA);
            String strSubstring = str.substring(0, iIndexOf);
            String strSubstring2 = str.substring(iIndexOf + strA.length());
            new StringBuilder();
            return O.C(strSubstring, b(strA, "bizcontext=", ""), strSubstring2);
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(this, "biz", "fmt1", th, str);
            return str;
        }
    }

    private String e(String str) {
        try {
            String strA = a(str, "\"&", "bizcontext=\"");
            if (TextUtils.isEmpty(strA)) {
                new StringBuilder();
                return O.C(str, "&", a("bizcontext=\"", "\""));
            }
            if (!strA.endsWith("\"")) {
                strA = strA.concat("\"");
            }
            int iIndexOf = str.indexOf(strA);
            String strSubstring = str.substring(0, iIndexOf);
            String strSubstring2 = str.substring(iIndexOf + strA.length());
            new StringBuilder();
            return O.C(strSubstring, b(strA, "bizcontext=\"", "\""), strSubstring2);
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(this, "biz", "fmt2", th, str);
            return str;
        }
    }

    public static HashMap<String, String> a(a aVar) {
        HashMap<String, String> map = new HashMap<>();
        if (aVar != null) {
            map.put("sdk_ver", "15.8.15");
            map.put("app_name", aVar.b);
            map.put("token", aVar.d);
            map.put("call_type", aVar.g);
            map.put("ts_api_invoke", String.valueOf(aVar.e));
            com.alipay.sdk.m.u.a.a(aVar, map);
        }
        return map;
    }

    public String a(JSONObject jSONObject) {
        String str;
        try {
            if (!jSONObject.has("appkey")) {
                jSONObject.put("appkey", "2014052600006128");
            }
            if (!jSONObject.has("ty")) {
                jSONObject.put("ty", "and_lite");
            }
            if (!jSONObject.has("sv")) {
                jSONObject.put("sv", "h.a.3.8.15");
            }
            if (!jSONObject.has("an")) {
                jSONObject.put("an", this.b);
            }
            if (!jSONObject.has("av")) {
                jSONObject.put("av", this.a);
            }
            if (!jSONObject.has("sdk_start_time")) {
                jSONObject.put("sdk_start_time", System.currentTimeMillis());
            }
            if (!jSONObject.has("extInfo")) {
                jSONObject.put("extInfo", g());
            }
            if (!jSONObject.has("act_info")) {
                if (this.k != null) {
                    str = this.k.name + "|" + this.k.launchMode;
                } else {
                    str = "null";
                }
                jSONObject.put("act_info", str);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(this, "biz", "fmt3", th, String.valueOf(jSONObject));
            e.a(th);
            if (jSONObject != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            return "{}";
        }
    }

    private String a(String str, String str2) {
        new StringBuilder();
        return O.C(str, a(new JSONObject()), str2);
    }

    public static String b(String str, String str2) {
        try {
            Locale locale = Locale.getDefault();
            Object[] objArr = new Object[4];
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            if (str2 == null) {
                str2 = "";
            }
            objArr[1] = str2;
            objArr[2] = Long.valueOf(System.currentTimeMillis());
            objArr[3] = UUID.randomUUID().toString();
            return String.format("EP%s%s_%s", ProfileManager.VERSION, n.g(String.format(locale, "%s%s%d%s", objArr)), Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
            return Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
    }

    private String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(str2);
        for (int i = 0; i < strArrSplit.length; i++) {
            if (!TextUtils.isEmpty(strArrSplit[i]) && strArrSplit[i].startsWith(str3)) {
                return strArrSplit[i];
            }
        }
        return null;
    }

    public a(Context context, String str, String str2) {
        String str3;
        this.a = "";
        this.b = "";
        this.c = null;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        this.l = new com.alipay.sdk.m.k.b(context, zIsEmpty);
        String strB = b(str, this.b);
        this.d = strB;
        this.e = SystemClock.elapsedRealtime();
        this.f = n.g();
        ActivityInfo activityInfoA = n.a(context);
        this.k = activityInfoA;
        this.g = str2;
        if (!zIsEmpty) {
            com.alipay.sdk.m.k.a.a(this, "biz", "eptyp", str2 + "|" + strB);
            if (activityInfoA != null) {
                str3 = activityInfoA.name + "|" + activityInfoA.launchMode;
            } else {
                str3 = "null";
            }
            com.alipay.sdk.m.k.a.a(this, "biz", "actInfo", str3);
            com.alipay.sdk.m.k.a.a(this, "biz", "sys", n.a(this));
            com.alipay.sdk.m.k.a.a(this, "biz", "sdkv", "1281fd4-clean");
        }
        try {
            this.c = context.getApplicationContext();
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0);
            this.a = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
            this.b = com_alipay_sdk_m_s_a_1854044240_android_content_pm_PackageInfo_packageName(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo);
        } catch (Exception e) {
            e.a(e);
        }
        if (!zIsEmpty) {
            com.alipay.sdk.m.k.a.a(this, "biz", "u" + n.g());
            com.alipay.sdk.m.k.a.a(this, "biz", "PgApiInvoke", "" + SystemClock.elapsedRealtime());
            com.alipay.sdk.m.k.a.a(context, this, str, this.d);
            if (com.alipay.sdk.m.m.a.D().s()) {
                com.alipay.sdk.m.m.a.D().a(this, this.c, true, 2);
            }
        }
    }

    private String b(String str, String str2, String str3) {
        JSONObject jSONObject;
        String strSubstring = str.substring(str2.length());
        boolean z = false;
        String strSubstring2 = strSubstring.substring(0, strSubstring.length() - str3.length());
        if (strSubstring2.length() >= 2 && strSubstring2.startsWith("\"") && strSubstring2.endsWith("\"")) {
            jSONObject = new JSONObject(strSubstring2.substring(1, strSubstring2.length() - 1));
            z = true;
        } else {
            jSONObject = new JSONObject(strSubstring2);
        }
        String strA = a(jSONObject);
        if (z) {
            strA = O.C("\"", strA, "\"");
        }
        new StringBuilder();
        return O.C(str2, strA, str3);
    }
}
