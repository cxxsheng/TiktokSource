package com.alipay.sdk.m.m;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.u.c;
import com.alipay.sdk.m.u.n;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Random;

/* loaded from: classes21.dex */
public class b {
    public static volatile b g;
    public String a;
    public String b = "sdk-and-lite";
    public String c;

    public static String d() {
        return "-1;-1";
    }

    public static String e() {
        return ProfileManager.VERSION;
    }

    public static String h() {
        return "00";
    }

    public static String i() {
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    public String a() {
        return this.c;
    }

    public static synchronized b b() {
        if (g == null) {
            g = new b();
        }
        return g;
    }

    public b() {
        String strA = com.alipay.sdk.m.j.a.a();
        if (!com.alipay.sdk.m.j.a.b()) {
            this.b += '_' + strA;
        }
    }

    public static String c() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(9000) + 1000);
    }

    public static String f() {
        Context contextB = com.alipay.sdk.m.s.b.d().b();
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(contextB, "virtualImeiAndImsi", 0);
        String string = sharedPreferences.getString("virtual_imei", null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(com.alipay.sdk.m.t.a.a(contextB).d())) {
                string = c();
            } else {
                string = c.b(contextB).b();
            }
            sharedPreferences.edit().putString("virtual_imei", string).apply();
        }
        return string;
    }

    public static String g() {
        Context contextB = com.alipay.sdk.m.s.b.d().b();
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(contextB, "virtualImeiAndImsi", 0);
        String string = sharedPreferences.getString("virtual_imsi", null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(com.alipay.sdk.m.t.a.a(contextB).d())) {
                String strC = com.alipay.sdk.m.s.b.d().c();
                if (!TextUtils.isEmpty(strC) && strC.length() >= 18) {
                    string = strC.substring(3, 18);
                } else {
                    string = c();
                }
            } else {
                string = c.b(contextB).c();
            }
            sharedPreferences.edit().putString("virtual_imsi", string).apply();
        }
        return string;
    }

    public static String a(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    public static synchronized void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PreferenceManager.getDefaultSharedPreferences(com.alipay.sdk.m.s.b.d().b()).edit().putString("trideskey", str).apply();
        com.alipay.sdk.m.l.a.f = str;
    }

    public static String b(Context context) {
        if (context != null) {
            try {
                String packageName = context.getPackageName();
                return O.C("(", packageName, ";", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), packageName, 0).versionCode), ")");
            } catch (Exception unused) {
                return "";
            }
        }
        return "";
    }

    public String a(com.alipay.sdk.m.s.a aVar, com.alipay.sdk.m.t.a aVar2, boolean z) {
        Context contextB = com.alipay.sdk.m.s.b.d().b();
        c cVarB = c.b(contextB);
        if (TextUtils.isEmpty(this.a)) {
            this.a = "Msp/15.8.15 (" + n.f() + ";" + n.e() + ";" + n.c(contextB) + ";" + n.e(contextB) + ";" + n.f(contextB) + ";" + a(contextB);
        }
        String strB = c.d(contextB).b();
        String strB2 = n.b(contextB);
        String strE = e();
        String strC = cVarB.c();
        String strB3 = cVarB.b();
        String strG = g();
        String strF = f();
        if (aVar2 != null) {
            this.c = aVar2.c();
        }
        String strReplace = Build.MANUFACTURER.replace(";", " ");
        String strReplace2 = Build.MODEL.replace(";", " ");
        boolean zE = com.alipay.sdk.m.s.b.e();
        String strD = cVarB.d();
        String strI = i();
        String strH = h();
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(";");
        sb.append(strB);
        sb.append(";");
        sb.append(strB2);
        sb.append(";");
        sb.append(strE);
        sb.append(";");
        sb.append(strC);
        sb.append(";");
        sb.append(strB3);
        sb.append(";");
        sb.append(this.c);
        sb.append(";");
        sb.append(strReplace);
        sb.append(";");
        sb.append(strReplace2);
        sb.append(";");
        sb.append(zE);
        sb.append(";");
        sb.append(strD);
        sb.append(";");
        sb.append(d());
        sb.append(";");
        sb.append(this.b);
        sb.append(";");
        sb.append(strG);
        sb.append(";");
        sb.append(strF);
        sb.append(";");
        sb.append(strI);
        sb.append(";");
        sb.append(strH);
        if (aVar2 != null) {
            String strA = com.alipay.sdk.m.w.b.a(aVar, contextB, com.alipay.sdk.m.t.a.a(contextB).d(), com.alipay.sdk.m.w.b.c(aVar, contextB));
            if (!TextUtils.isEmpty(strA)) {
                sb.append(";;;");
                sb.append(strA);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
