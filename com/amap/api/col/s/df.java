package com.amap.api.col.s;

import android.text.TextUtils;
import com.amap.api.col.s.cz;
import java.net.Proxy;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public abstract class df {
    public boolean a;
    public String d;
    public boolean e;
    public boolean f;
    public Proxy i;
    public cz.a j;
    public int g = 20000;
    public int h = 20000;
    public int b = 20000;
    public boolean c = true;
    public a k = a.NORMAL;
    public b l = b.FIRST_NONDEGRADE;

    public String c() {
        return "";
    }

    public abstract Map<String, String> e();

    public abstract Map<String, String> f();

    public byte[] g() {
        return null;
    }

    public abstract String h();

    public String i() {
        return "";
    }

    public final void q() {
        this.a = true;
    }

    public final void v() {
        this.c = false;
    }

    public enum b {
        FIRST_NONDEGRADE(0),
        NEVER_GRADE(1),
        DEGRADE_BYERROR(2),
        DEGRADE_ONLY(3),
        FIX_NONDEGRADE(4),
        FIX_DEGRADE_BYERROR(5),
        FIX_DEGRADE_ONLY(6);

        public int h;

        public final int a() {
            return this.h;
        }

        public final boolean e() {
            if (this.h == NEVER_GRADE.h) {
                return true;
            }
            return false;
        }

        public final boolean b() {
            int i2 = this.h;
            if (i2 != FIRST_NONDEGRADE.h && i2 != NEVER_GRADE.h && i2 != FIX_NONDEGRADE.h) {
                return false;
            }
            return true;
        }

        public final boolean c() {
            int i2 = this.h;
            if (i2 != DEGRADE_BYERROR.h && i2 != DEGRADE_ONLY.h && i2 != FIX_DEGRADE_BYERROR.h && i2 != FIX_DEGRADE_ONLY.h) {
                return false;
            }
            return true;
        }

        public final boolean d() {
            int i2 = this.h;
            if (i2 != DEGRADE_BYERROR.h && i2 != FIX_DEGRADE_BYERROR.h) {
                return false;
            }
            return true;
        }

        b(int i2) {
            this.h = i2;
        }
    }

    public boolean b_() {
        return this.c;
    }

    public final int m() {
        return this.g;
    }

    public final Proxy n() {
        return this.i;
    }

    public final a o() {
        return this.k;
    }

    public final boolean p() {
        return this.a;
    }

    public final boolean r() {
        return this.f;
    }

    public final cz.a s() {
        return this.j;
    }

    public final b t() {
        return this.l;
    }

    public final int u() {
        return this.b;
    }

    public final String w() {
        return this.d;
    }

    public final boolean x() {
        return this.e;
    }

    public final String k() {
        return a(h());
    }

    public final String l() {
        return a(a());
    }

    public String a() {
        return h();
    }

    public final String y() {
        String strC;
        try {
            strC = c();
            try {
                if (TextUtils.isEmpty(strC)) {
                    if (this.a) {
                        return b(((da) this).j());
                    }
                    return a(f());
                }
            } catch (Throwable th) {
                th = th;
                ci.a(th, "ht", "pnfr");
                return strC;
            }
        } catch (Throwable th2) {
            th = th2;
            strC = "";
        }
        return strC;
    }

    public final void a(int i) {
        this.g = i;
    }

    public final void b(int i) {
        this.h = i;
    }

    public final void c(int i) {
        this.b = i;
    }

    public final void d(String str) {
        this.d = str;
    }

    public final void a(b bVar) {
        this.l = bVar;
    }

    public final void a(a aVar) {
        this.k = aVar;
    }

    public final void a(c cVar) {
        boolean z;
        if (cVar == c.HTTPS) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
    }

    private String a(String str) {
        byte[] bArrG = g();
        if (bArrG != null && bArrG.length != 0) {
            Map<String, String> mapE = e();
            HashMap<String, String> map = cz.e;
            if (map != null) {
                if (mapE != null) {
                    mapE.putAll(map);
                } else {
                    mapE = map;
                }
            } else if (mapE == null) {
                return str;
            }
            String strA = dc.a(mapE);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append("?");
            stringBuffer.append(strA);
            return stringBuffer.toString();
        }
        return str;
    }

    public static String b(String str) {
        String str2;
        String strTrim = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("&");
                if (strArrSplit.length > 1) {
                    int length = strArrSplit.length;
                    int i = 0;
                    String str3 = "";
                    while (true) {
                        if (i >= length) {
                            str2 = "";
                            break;
                        }
                        str2 = strArrSplit[i];
                        if (str2.contains("sdkversion")) {
                            str3 = str2;
                        }
                        if (str2.contains("product")) {
                            break;
                        }
                        i++;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        String[] strArrSplit2 = str2.split("=");
                        if (strArrSplit2.length > 1) {
                            strTrim = strArrSplit2[1].trim();
                            if (!TextUtils.isEmpty(str3) && TextUtils.isEmpty(cf.a(strTrim))) {
                                String[] strArrSplit3 = str3.split("=");
                                if (strArrSplit3.length > 1) {
                                    cf.a(strTrim, strArrSplit3[1].trim());
                                    return strTrim;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ci.a(th, "ht", "pnfp");
        }
        return strTrim;
    }

    public static String a(Map<String, String> map) {
        String strB = null;
        if (map == null) {
            return null;
        }
        try {
            if (!map.containsKey("platinfo")) {
                return null;
            }
            strB = b(map.get("platinfo"));
            return strB;
        } catch (Throwable th) {
            ci.a(th, "ht", "pnfh");
            return strB;
        }
    }

    public enum a {
        NORMAL(0),
        INTERRUPT_IO(1),
        NEVER(2),
        FIX(3),
        SINGLE(4);

        public int f;

        a(int i) {
            this.f = i;
        }
    }

    public enum c {
        HTTP(0),
        HTTPS(1);

        public int c;

        c(int i) {
            this.c = i;
        }
    }
}
