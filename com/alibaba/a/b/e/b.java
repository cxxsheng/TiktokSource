package com.alibaba.a.b.e;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alibaba.a.b.d.c;
import com.alibaba.a.b.d.h;
import com.alibaba.a.b.d.i;
import com.alibaba.a.b.d.n;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* loaded from: classes41.dex */
public class b {
    public int a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public Map<String, String> k;

    public b() {
        this.c = "3";
        this.e = "";
    }

    public b(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        this.c = "3";
        this.e = "";
        this.b = str2;
        this.g = str;
        this.h = str3;
        this.i = str4;
        this.j = str5;
        this.k = map;
        this.d = String.valueOf(System.currentTimeMillis());
        c();
    }

    public String a() {
        try {
            byte[] bArrA = c.a(this.f.getBytes("UTF-8"), 2);
            if (bArrA != null) {
                return new String(n.a(bArrA, "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK"));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public void a(String str) {
        if (str != null) {
            try {
                this.f = new String(c.c(n.a(str.getBytes(), "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK"), 2), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public String b() {
        return this.f;
    }

    public void b(String str) {
        this.f = str;
    }

    public void c() {
        if (TextUtils.isEmpty(this.d)) {
            this.d = String.valueOf(System.currentTimeMillis());
        }
        String strA = h.a(this.g, this.b, this.h, this.i, this.j, this.k, this.e, this.d);
        i.a("UTLog", this, strA);
        a(strA);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Log [id=");
        sb.append(this.a);
        sb.append(", eventId=");
        sb.append(this.b);
        sb.append(", index=");
        sb.append(this.e);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }
}
