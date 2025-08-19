package com.alibaba.a.b.b;

import android.text.TextUtils;
import com.alibaba.a.b.d.i;
import com.alibaba.a.b.e.b;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* loaded from: classes41.dex */
public class a {
    public static volatile long a;
    public static long b;
    public static long c;
    public static int d;
    public static long e;
    public static long f;
    public static long g;
    public static long h;
    public static long i;
    public static long j;
    public static int k;
    public static int l;

    /* renamed from: m, reason: collision with root package name */
    public static long f5129m;
    public static long n;
    public static long o;
    public static long p;
    public static long q;
    public static long r;
    public static long s;

    /* renamed from: t, reason: collision with root package name */
    public static long f5130t;
    public static long u;
    public static long v;
    public static long w;
    public static long x;
    public static StringBuilder y = new StringBuilder();

    public static synchronized void a() {
        e++;
    }

    public static synchronized void a(int i2) {
        d += i2;
    }

    public static synchronized void a(String str) {
        if (c(str)) {
            return;
        }
        if ("65501".equalsIgnoreCase(str)) {
            x++;
        } else if ("65133".equalsIgnoreCase(str)) {
            v++;
        } else if ("65502".equalsIgnoreCase(str)) {
            w++;
        } else if ("65503".equalsIgnoreCase(str)) {
            u++;
        }
        a++;
    }

    public static synchronized void a(List<b> list, int i2) {
        if (list == null) {
            return;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            b bVar = list.get(i4);
            if (bVar != null) {
                if (!"6005".equalsIgnoreCase(bVar.b)) {
                    i3++;
                }
                y.append(bVar.e);
                if (i4 != list.size() - 1) {
                    y.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        i.a("CoreStatics", "[uploadInc]:", Long.valueOf(c), "count:", Integer.valueOf(i2));
        long j2 = c + i2;
        c = j2;
        i.a("CoreStatics", "[uploadInc]:", Long.valueOf(j2));
        if (i3 != i2) {
            i.a("CoreStatics", "Mutil Process Upload Error");
        }
    }

    public static synchronized void a(boolean z) {
    }

    public static synchronized void b() {
        f++;
    }

    public static synchronized void b(String str) {
        if (c(str)) {
            return;
        }
        b++;
    }

    public static synchronized void c() {
        f5129m++;
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return "6005".equalsIgnoreCase(str.trim());
    }

    public static synchronized void d() {
        n++;
    }

    public static synchronized void e() {
        o++;
    }

    public static synchronized void f() {
        p++;
    }

    public static synchronized void g() {
        q++;
    }

    public static synchronized void h() {
        r++;
    }

    public static synchronized void i() {
        s++;
    }

    public static synchronized void j() {
        f5130t++;
    }

    public static synchronized void k() {
        l++;
        if (a == 0 && c == 0) {
            return;
        }
        if (com.alibaba.a.b.a.a || l >= 6) {
            a(true);
        }
    }
}
