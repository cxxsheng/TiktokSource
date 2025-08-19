package com.alibaba.a.b;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.a.b.d.i;
import com.alibaba.a.b.d.l;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes41.dex */
public class a {
    public static boolean a = false;
    public static int b = 10000;
    public static int c = 0;
    public static long d = -1;
    public static boolean e;
    public static String f;
    public static final AtomicInteger g;
    public static boolean h;
    public static com.alibaba.a.b.f.b i;
    public static boolean j;
    public static Context k;
    public static boolean l;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f5127m;

    static {
        f5127m = c <= 10000;
        f = String.valueOf(System.currentTimeMillis());
        g = new AtomicInteger(0);
        h = true;
        i = null;
        j = true;
    }

    public static void a() {
        i.a("UTDC", "[onBackground]");
        a = true;
        com.alibaba.a.b.b.a.k();
    }

    public static synchronized void a(Context context) {
        if (context == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UTDC init failed ,context:");
            sb.append(context);
            i.a("UTDC", StringBuilderCache.release(sb));
            return;
        }
        if (!l) {
            l = true;
            k = context.getApplicationContext();
            com.alibaba.a.b.g.a.a().b();
        }
    }

    public static void a(com.alibaba.a.b.f.b bVar) {
        i = bVar;
        if (bVar != null) {
            com.alibaba.a.b.d.b.b(bVar.a());
        }
    }

    public static void a(String str) {
        com.alibaba.a.b.d.b.a(str);
    }

    public static void a(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        if (k == null) {
            i.a("UTDC", "please call UTDC.init(context) before commit log,and this log will be discarded");
        } else {
            if (i == null) {
                i.a("UTDC", "please call UTDC.setRequestAuthentication(auth) before commit log,and this log will be discarded");
                return;
            }
            i.a("UTDC", "[commit] page:", str, "eventId:", str2, "arg1:", str3, "arg2:", str4, "arg3:", str5, "args:", map);
            com.alibaba.a.b.b.a.a(str2);
            com.alibaba.a.b.c.c.a().a(new com.alibaba.a.b.e.b(str, str2, str3, str4, str5, map));
        }
    }

    public static void b() {
        i.a("UTDC", "[onForeground]");
        a = false;
        com.alibaba.a.b.g.a.a().b();
    }

    public static Context c() {
        return k;
    }

    public static com.alibaba.a.b.f.b d() {
        com.alibaba.a.b.f.b bVar = i;
        if ((bVar == null || TextUtils.isEmpty(bVar.a())) && i.b()) {
            throw new RuntimeException("please Set <meta-data android:value=\"YOU KEY\" android:name=\"com.alibaba.apmplus.app_key\"></meta-data> in app AndroidManifest.xml ");
        }
        return i;
    }

    public static String e() {
        try {
            return l.a(c())[0];
        } catch (Exception unused) {
            return "Unknown";
        }
    }

    public static String f() {
        try {
            String[] strArrA = l.a(c());
            return strArrA[0].equals("2G/3G") ? strArrA[1] : "Unknown";
        } catch (Exception unused) {
            return "Unknown";
        }
    }

    public static String g() {
        return "";
    }

    public static String h() {
        return "";
    }

    public static void i() {
        com.alibaba.a.b.g.a.a().b();
    }
}
