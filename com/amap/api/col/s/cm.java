package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class cm {
    public static WeakReference<dh> a = null;
    public static boolean b = true;
    public static WeakReference<ea> c;
    public static WeakReference<ea> d;
    public static String[] e = new String[10];
    public static int f;
    public static boolean g;
    public static int h;
    public static bv i;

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
            cl.c(th, "alg", "gLI");
        }
        return sb.toString();
    }

    public static void b(Context context) {
        dy dyVar = new dy(b);
        b = false;
        a(context, dyVar, cj.c);
    }

    public static boolean a(bv bvVar) {
        if (bvVar != null && bvVar.f()) {
            return true;
        }
        return false;
    }

    public static void c(Context context) {
        WeakReference<ea> weakReference = c;
        if (weakReference == null || weakReference.get() == null) {
            c = new WeakReference<>(new dz(context, 3600000, "hKey", new eb(context)));
        }
        a(context, c.get(), cj.d);
    }

    public static void d(Context context) {
        WeakReference<ea> weakReference = d;
        if (weakReference == null || weakReference.get() == null) {
            d = new WeakReference<>(new dz(context, 3600000, "gKey", new eb(context)));
        }
        a(context, d.get(), cj.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ff A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x00f3 -> B:94:0x00f6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.util.List<com.amap.api.col.s.bv> r11) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.s.cm.a(java.util.List):java.lang.String");
    }

    public static bv a(String str) {
        List<bv> listA = cj.a();
        if (listA == null) {
            listA = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (bv bvVar : listA) {
                if (cj.a(bvVar.g(), str)) {
                    return bvVar;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return bw.a();
                } catch (bj e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    bv bvVarB = bw.b();
                    bvVarB.a();
                    return bvVarB;
                } catch (bj e3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
        }
        return null;
    }

    public static void a(Context context) {
        String strA;
        List<bv> listA = cj.a();
        if (listA != null && listA.size() != 0 && (strA = a(listA)) != null && !"".equals(strA) && i != null) {
            a(context, i, 2, "ANR", strA);
        }
    }

    public static void a(final Context context, final ea eaVar, final String str) {
        ed.a().b(new ee() { // from class: com.amap.api.col.s.cm.1
            public CallbackRunnable _d_p;

            @Override // com.amap.api.col.s.ee
            public final void a() {
                try {
                    synchronized (cm.class) {
                        dh dhVarA = dn.a(cm.a);
                        dn.a(context, dhVarA, str, 1000, 4096000, ProfileManager.VERSION);
                        dhVarA.f = eaVar;
                        if (dhVarA.g == null) {
                            dhVarA.g = new dr(new dq(context, new dv(), new cr(new ct(new cu())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", bk.f(context), bo.r(context), bo.q(context), bk.c(context), Build.MODEL, bk.b(context), bk.d(context), Build.VERSION.RELEASE));
                        }
                        dhVarA.h = 3600000;
                        di.a(dhVarA);
                    }
                } catch (Throwable th) {
                    cl.c(th, "lg", "pul");
                }
            }
        });
    }

    public static void a(bv bvVar, Context context, String str, String str2) {
        if (a(bvVar) && str != null && !"".equals(str)) {
            a(context, bvVar, 1, str, str2);
        }
    }

    public static void a(Context context, bv bvVar, int i2, String str, String str2) {
        String str3;
        String strA = dn.a();
        String strA2 = dn.a(context, bvVar);
        bk.a(context);
        String strA3 = dn.a(strA2, strA, i2, str, str2);
        if (strA3 != null && !"".equals(strA3)) {
            String strB = bs.b(str2);
            if (i2 == 1) {
                str3 = cj.b;
            } else if (i2 == 2) {
                str3 = cj.d;
            } else if (i2 == 0) {
                str3 = cj.c;
            } else {
                return;
            }
            dh dhVarA = dn.a(a);
            dn.a(context, dhVarA, str3, 1000, 4096000, ProfileManager.VERSION);
            if (dhVarA.e == null) {
                dhVarA.e = new cq(new cr(new ct(new cu())));
            }
            try {
                di.a(strB, bw.a(strA3.replaceAll("\n", "<br/>")), dhVarA);
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Context context, Throwable th, int i2, String str, String str2) {
        String strA = bw.a(th);
        bv bvVarA = a(strA);
        if (!a(bvVarA)) {
            return;
        }
        String strReplaceAll = strA.replaceAll("\n", "<br/>");
        String string = th.toString();
        if (string != null && !"".equals(string)) {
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
            a(context, bvVarA, i2, string, sb.toString());
        }
    }
}
