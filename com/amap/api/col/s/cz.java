package com.amap.api.col.s;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.col.s.df;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;

/* loaded from: classes41.dex */
public class cz {
    public static int a = 0;
    public static String b = "";
    public static HashMap<String, String> c;
    public static HashMap<String, String> d;
    public static HashMap<String, String> e;
    public static cz f;

    public interface a {
        URLConnection a();
    }

    public cz() {
        bl.d();
    }

    public static cz a() {
        if (f == null) {
            f = new cz();
        }
        return f;
    }

    public static dg a(df dfVar) {
        return d(dfVar, dfVar.r());
    }

    public static boolean b(df dfVar) throws bj {
        d(dfVar);
        try {
            String strA = dfVar.a();
            if (TextUtils.isEmpty(strA)) {
                return false;
            }
            String host = new URL(strA).getHost();
            if (!TextUtils.isEmpty(dfVar.i())) {
                host = dfVar.i();
            }
            return bl.d(host);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean c(df dfVar) throws bj {
        d(dfVar);
        if (!b(dfVar)) {
            return true;
        }
        if (dfVar.h().equals(dfVar.a()) || dfVar.o() == df.a.SINGLE) {
            return false;
        }
        if (bl.h) {
            return true;
        }
        return false;
    }

    public static void d(df dfVar) throws bj {
        if (dfVar != null) {
            if (dfVar.h() != null && !"".equals(dfVar.h())) {
                return;
            } else {
                throw new bj("request url is empty");
            }
        }
        throw new bj("requeust is null");
    }

    public static df.b b(df dfVar, boolean z) {
        if (dfVar.o() == df.a.FIX) {
            if (z) {
                return df.b.FIX_DEGRADE_BYERROR;
            }
            return df.b.FIX_DEGRADE_ONLY;
        }
        if (z) {
            return df.b.DEGRADE_BYERROR;
        }
        return df.b.DEGRADE_ONLY;
    }

    public static int a(df dfVar, long j) {
        try {
            d(dfVar);
            long jElapsedRealtime = 0;
            if (j != 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            }
            int iM = dfVar.m();
            if (dfVar.o() != df.a.FIX && dfVar.o() != df.a.SINGLE) {
                long j2 = iM;
                if (jElapsedRealtime < j2) {
                    long j3 = j2 - jElapsedRealtime;
                    if (j3 >= 1000) {
                        return (int) j3;
                    }
                }
                return Math.min(1000, dfVar.m());
            }
            return iM;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static df.b a(df dfVar, boolean z) {
        if (dfVar.o() == df.a.FIX) {
            return df.b.FIX_NONDEGRADE;
        }
        if (dfVar.o() == df.a.SINGLE) {
            return df.b.NEVER_GRADE;
        }
        if (z) {
            return df.b.FIRST_NONDEGRADE;
        }
        return df.b.NEVER_GRADE;
    }

    public static int c(df dfVar, boolean z) {
        try {
            d(dfVar);
            int iM = dfVar.m();
            int i = bl.e;
            if (dfVar.o() != df.a.FIX) {
                if (dfVar.o() != df.a.SINGLE && iM >= i && z) {
                    return i;
                }
            }
            return iM;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static dg d(df dfVar, boolean z) throws bj {
        df.c cVar;
        byte[] bArr;
        d(dfVar);
        if (z) {
            cVar = df.c.HTTPS;
        } else {
            cVar = df.c.HTTP;
        }
        dfVar.a(cVar);
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (b(dfVar)) {
            boolean zC = c(dfVar);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                dg dgVarA = a(dfVar, a(dfVar, zC), c(dfVar, zC));
                if (dgVarA != null && (bArr = dgVarA.a) != null && bArr.length > 0) {
                    return dgVarA;
                }
            } catch (bj e2) {
                if ((e2.f() != 21 || dfVar.o() != df.a.INTERRUPT_IO) && zC) {
                    z2 = true;
                } else {
                    throw e2;
                }
            }
        }
        try {
            return a(dfVar, b(dfVar, z2), a(dfVar, jElapsedRealtime));
        } catch (bj e3) {
            throw e3;
        }
    }

    public static dg a(df dfVar, df.b bVar, int i) throws bj {
        try {
            d(dfVar);
            dfVar.a(bVar);
            dfVar.c(i);
            return new dc().b(dfVar);
        } catch (bj e2) {
            throw e2;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            throw new bj("未知的错误");
        }
    }
}
