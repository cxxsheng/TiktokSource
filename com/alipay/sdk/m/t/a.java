package com.alipay.sdk.m.t;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.u.e;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class a {
    public static Context n;
    public static a o;
    public String a;
    public String b;
    public long c;
    public String d;
    public String e;
    public boolean f = false;

    private void o() {
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public String f() {
        return this.d;
    }

    public String g() {
        return this.e;
    }

    public Long e() {
        return Long.valueOf(this.c);
    }

    public boolean h() {
        return i();
    }

    public void a() {
        e.b("mspl", "tid_str: del");
        m();
    }

    private String k() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(9000) + 1000);
    }

    private void m() {
        this.a = "";
        this.b = b();
        this.c = System.currentTimeMillis();
        this.d = k();
        this.e = k();
        C0033a.b("alipay_tid_storage", "tidinfo");
    }

    private void n() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.a);
            jSONObject.put("client_key", this.b);
            jSONObject.put("timestamp", this.c);
            jSONObject.put("vimei", this.d);
            jSONObject.put("vimsi", this.e);
            C0033a.a("alipay_tid_storage", "tidinfo", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), true);
        } catch (Exception e) {
            e.a(e);
        }
    }

    public String b() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        if (hexString.length() > 10) {
            return hexString.substring(hexString.length() - 10);
        }
        return hexString;
    }

    public boolean i() {
        if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(this.b) && !TextUtils.isEmpty(this.d) && !TextUtils.isEmpty(this.e)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void l() {
        /*
            r10 = this;
            java.lang.String r8 = ""
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r9 = java.lang.Long.valueOf(r0)
            r5 = 0
            java.lang.String r2 = "alipay_tid_storage"
            java.lang.String r1 = "tidinfo"
            r0 = 1
            java.lang.String r1 = com.alipay.sdk.m.t.a.C0033a.a(r2, r1, r0)     // Catch: java.lang.Exception -> L4d
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L4d
            if (r0 != 0) goto L49
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Exception -> L4d
            r7.<init>(r1)     // Catch: java.lang.Exception -> L4d
            java.lang.String r0 = "tid"
            java.lang.String r6 = r7.optString(r0, r8)     // Catch: java.lang.Exception -> L4d
            java.lang.String r0 = "client_key"
            java.lang.String r4 = r7.optString(r0, r8)     // Catch: java.lang.Exception -> L51
            java.lang.String r2 = "timestamp"
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L46
            long r0 = r7.optLong(r2, r0)     // Catch: java.lang.Exception -> L46
            java.lang.Long r9 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L46
            java.lang.String r0 = "vimei"
            java.lang.String r3 = r7.optString(r0, r8)     // Catch: java.lang.Exception -> L46
            java.lang.String r0 = "vimsi"
            java.lang.String r5 = r7.optString(r0, r8)     // Catch: java.lang.Exception -> L55
            goto L59
        L46:
            r0 = move-exception
            r3 = r5
            goto L56
        L49:
            r2 = r5
            r4 = r5
            r3 = r5
            goto L5b
        L4d:
            r0 = move-exception
            r6 = r5
            r4 = r5
            goto L53
        L51:
            r0 = move-exception
            r4 = r5
        L53:
            r3 = r5
            goto L56
        L55:
            r0 = move-exception
        L56:
            com.alipay.sdk.m.u.e.a(r0)
        L59:
            r2 = r5
            r5 = r6
        L5b:
            java.lang.String r1 = "mspl"
            java.lang.String r0 = "tid_str: load"
            com.alipay.sdk.m.u.e.b(r1, r0)
            boolean r0 = r10.a(r5, r4, r3, r2)
            if (r0 == 0) goto L6c
            r10.m()
            return
        L6c:
            r10.a = r5
            r10.b = r4
            long r0 = r9.longValue()
            r10.c = r0
            r10.d = r3
            r10.e = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.m.t.a.l():void");
    }

    /* renamed from: com.alipay.sdk.m.t.a$a, reason: collision with other inner class name */
    public static class C0033a {
        public static String a() {
            String packageName;
            try {
                packageName = a.n.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                e.a(th);
                packageName = "";
            }
            new StringBuilder();
            return O.C(packageName, "0000000000000000000000000000").substring(0, 24);
        }

        public static String d(String str, String str2) {
            return a(str, str2, true);
        }

        public static boolean a(String str, String str2) {
            if (a.n == null) {
                return false;
            }
            return KevaSpAopHook.getSharedPreferences(a.n, str, 0).contains(str2);
        }

        public static void b(String str, String str2) {
            if (a.n == null) {
                return;
            }
            KevaSpAopHook.getSharedPreferences(a.n, str, 0).edit().remove(str2).apply();
        }

        public static boolean c(String str, String str2) {
            if (a.n == null) {
                return false;
            }
            return KevaSpAopHook.getSharedPreferences(a.n, str, 0).contains(str2);
        }

        public static void a(String str, String str2, String str3) {
            a(str, str2, str3, true);
        }

        public static String a(String str, String str2, boolean z) {
            if (a.n == null) {
                return null;
            }
            String string = KevaSpAopHook.getSharedPreferences(a.n, str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z) {
                string = com.alipay.sdk.m.n.e.a(a(), string, string);
                if (TextUtils.isEmpty(string)) {
                    e.b("mspl", "tid_str: pref failed");
                }
            }
            e.b("mspl", "tid_str: from local");
            return string;
        }

        public static void a(String str, String str2, String str3, boolean z) {
            if (a.n == null) {
                return;
            }
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(a.n, str, 0);
            if (z) {
                String strA = a();
                String strB = com.alipay.sdk.m.n.e.b(strA, str3, str3);
                if (TextUtils.isEmpty(strB)) {
                    String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, strA);
                }
                str3 = strB;
            }
            sharedPreferences.edit().putString(str2, str3).apply();
        }
    }

    private void b(Context context) {
        if (context != null) {
            n = context.getApplicationContext();
        }
        if (this.f) {
            return;
        }
        this.f = true;
        l();
    }

    public static synchronized a a(Context context) {
        if (o == null) {
            o = new a();
        }
        if (n == null) {
            o.b(context);
        }
        return o;
    }

    public void a(String str, String str2) throws JSONException {
        e.b("mspl", "tid_str: save");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.a = str;
            this.b = str2;
            this.c = System.currentTimeMillis();
            n();
            o();
        }
    }

    private boolean a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            return false;
        }
        return true;
    }

    private void a(String str, String str2, String str3, String str4, Long l) throws JSONException {
        if (a(str, str2, str3, str4)) {
            return;
        }
        this.a = str;
        this.b = str2;
        this.d = str3;
        this.e = str4;
        if (l == null) {
            this.c = System.currentTimeMillis();
        } else {
            this.c = l.longValue();
        }
        n();
    }
}
