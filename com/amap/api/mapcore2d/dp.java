package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class dp {
    public static WeakReference<fa> a = null;
    public static boolean b = true;
    public static WeakReference<fu> c;
    public static WeakReference<fu> d;
    public static String[] e = new String[10];
    public static int f;
    public static boolean g;
    public static int h;
    public static da i;

    public static void a(Context context) {
        String strA;
        List<da> listC = dm.c(context);
        if (listC == null || listC.size() == 0 || (strA = a(listC)) == null || "".equals(strA) || i == null) {
            return;
        }
        a(context, i, 2, "ANR", strA);
    }

    public static void a(da daVar, Context context, String str, String str2) {
        if (!a(daVar) || str == null || "".equals(str)) {
            return;
        }
        a(context, daVar, 0, str, str2);
    }

    public static String b() {
        StringBuilder sb = new StringBuilder();
        try {
            for (int i2 = f; i2 < 10; i2++) {
                sb.append(e[i2]);
            }
            for (int i3 = 0; i3 < f; i3++) {
                sb.append(e[i3]);
            }
        } catch (Throwable th) {
            Cdo.c(th, "alg", "gLI");
        }
        return sb.toString();
    }

    public static String a(Throwable th) {
        return th.toString();
    }

    public static void b(Context context) {
        fs fsVar = new fs(b);
        b = false;
        a(context, fsVar, dm.c);
    }

    public static boolean a(da daVar) {
        if (daVar != null && daVar.f()) {
            return true;
        }
        return false;
    }

    public static void c(Context context) {
        WeakReference<fu> weakReference = c;
        if (weakReference == null || weakReference.get() == null) {
            c = new WeakReference<>(new ft(context, 3600000, "hKey", new fv(context, false)));
        }
        a(context, c.get(), dm.d);
    }

    public static void d(Context context) {
        WeakReference<fu> weakReference = d;
        if (weakReference == null || weakReference.get() == null) {
            d = new WeakReference<>(new ft(context, 3600000, "gKey", new fv(context, false)));
        }
        a(context, d.get(), dm.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e8 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x00dc -> B:88:0x00df). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.util.List<com.amap.api.mapcore2d.da> r10) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.dp.a(java.util.List):java.lang.String");
    }

    public static void a(String str) {
        try {
            if (f > 9) {
                f = 0;
            }
            String[] strArr = e;
            int i2 = f;
            strArr[i2] = str;
            f = i2 + 1;
        } catch (Throwable th) {
            Cdo.c(th, "alg", "aDa");
        }
    }

    public static da a(Context context, String str) {
        List<da> listC = dm.c(context);
        if (listC == null) {
            listC = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (da daVar : listC) {
                if (dm.a(daVar.g(), str)) {
                    return daVar;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return db.a();
                } catch (cp e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    da daVarB = db.b();
                    daVarB.a(true);
                    return daVarB;
                } catch (cp e3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
        }
        return null;
    }

    public static void a(final Context context, final fu fuVar, final String str) {
        Cdo.d().submit(new Runnable() { // from class: com.amap.api.mapcore2d.dp.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (dp.class) {
                        fa faVarA = fh.a(dp.a);
                        fh.a(context, faVarA, str, 1000, 40960, ProfileManager.VERSION);
                        faVarA.f = fuVar;
                        if (faVarA.g == null) {
                            faVarA.g = new fl(new fk(context, new fp(), new de(new dg(new di())), "EImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMiLA=", cq.f(context), cu.v(context), cq.c(context), Build.MODEL, cq.b(context), cq.d(context), Build.VERSION.RELEASE));
                        }
                        faVarA.h = 3600000;
                        fb.a(faVarA);
                    }
                } catch (Throwable th) {
                    Cdo.c(th, "lg", "pul");
                }
            }
        });
    }

    public static void b(da daVar, Context context, String str, String str2) {
        if (a(daVar) && str != null && !"".equals(str)) {
            a(context, daVar, 1, str, str2);
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        fa faVarA = fh.a(a);
        fh.a(context, faVarA, str2, 1000, 40960, ProfileManager.VERSION);
        if (faVarA.e == null) {
            faVarA.e = new dd(new de(new dg(new di())));
        }
        try {
            fb.a(str, db.a(str3.replaceAll("\n", "<br/>")), faVarA);
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, Throwable th, int i2, String str, String str2) {
        String strA = db.a(th);
        da daVarA = a(context, strA);
        if (!a(daVarA)) {
            return;
        }
        String strReplaceAll = strA.replaceAll("\n", "<br/>");
        String strA2 = a(th);
        if (strA2 != null && !"".equals(strA2)) {
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                sb.append("class:");
                sb.append(str);
            }
            if (str2 != null) {
                sb.append(" method:");
                sb.append(str2);
                sb.append("$<br/>");
            }
            sb.append(strReplaceAll);
            a(context, daVarA, i2, strA2, sb.toString());
        }
    }

    public static void a(Context context, da daVar, int i2, String str, String str2) {
        String str3;
        String strA = fh.a();
        String strA2 = fh.a(cq.a(context), fh.a(context, daVar), strA, i2, str, str2);
        if (strA2 != null && !"".equals(strA2)) {
            String strC = cx.c(str2);
            if (i2 == 1) {
                str3 = dm.b;
            } else if (i2 == 2) {
                str3 = dm.d;
            } else if (i2 != 0) {
                return;
            } else {
                str3 = dm.c;
            }
            a(context, strC, str3, strA2);
        }
    }
}
