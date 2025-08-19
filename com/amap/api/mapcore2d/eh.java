package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.eb;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;

/* loaded from: classes41.dex */
public class eh {
    public static boolean a(Context context, ea eaVar, da daVar) {
        dt dtVar = new dt(context, ed.c());
        if (a(dtVar, eaVar)) {
            return true;
        }
        ee eeVarA = eb.a.a(dtVar, eaVar.b);
        if (eeVarA != null) {
            return a(context, dtVar, eeVarA, eaVar, daVar);
        }
        return false;
    }

    public static boolean a(final Context context, final dt dtVar, ee eeVar, ea eaVar, final da daVar) {
        String str = eaVar.c;
        String str2 = eaVar.d;
        final String str3 = eaVar.e;
        if ("errorstatus".equals(eeVar.f())) {
            a(context, dtVar, daVar);
            return true;
        }
        final String strA = eb.a(context, eaVar.b);
        if (!new File(strA).exists()) {
            return false;
        }
        List listB = dtVar.b(ee.a(eb.a(context, str, str2), str, str2, str3), ee.class);
        if (listB != null && listB.size() > 0) {
            return true;
        }
        eb.a(context, str, daVar.b());
        try {
            eg.b().a().submit(new Runnable() { // from class: com.amap.api.mapcore2d.eh.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        eb.a(context, dtVar, daVar, strA, str3);
                        eb.a(context, daVar);
                    } catch (Throwable th) {
                        eh.a(th, "dDownLoad", "processDownloadedFile()");
                    }
                }
            });
        } catch (Throwable unused) {
        }
        return true;
    }

    public static boolean a(da daVar, ea eaVar) {
        return daVar != null && daVar.a().equals(eaVar.c) && daVar.b().equals(eaVar.d);
    }

    public static boolean a(Context context, da daVar, ea eaVar) {
        if (eaVar.e()) {
            return true;
        }
        return !db.a(context, eaVar.f());
    }

    public static int a(String str, String str2) {
        try {
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
            for (int i = 0; i < iMin; i++) {
                int length = strArrSplit[i].length() - strArrSplit2[i].length();
                if (length != 0) {
                    return length;
                }
                int iCompareTo = strArrSplit[i].compareTo(strArrSplit2[i]);
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return strArrSplit.length - strArrSplit2.length;
        } catch (Exception e) {
            dl.a(e, "Utils", "compareVersion");
            return -1;
        }
    }

    public static boolean a(dt dtVar, String str, String str2, da daVar) {
        ee eeVarA = eb.a.a(dtVar, str);
        return eeVarA != null && daVar.b().equals(eeVarA.d()) && b(str2, eeVarA.b());
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static PublicKey a() {
        ByteArrayInputStream byteArrayInputStream;
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            byteArrayInputStream = new ByteArrayInputStream(cv.b("MIIDRzCCAi+gAwIBAgIEeuDbsDANBgkqhkiG9w0BAQsFADBTMQswCQYDVQQGEwJjbjELMAkGA1UECBMCYmoxCzAJBgNVBAcTAmJqMQ0wCwYDVQQKEwRvcGVuMQ4wDAYDVQQLEwVnYW9kZTELMAkGA1UEAxMCUWkwIBcNMTYwODAxMDE0ODMwWhgPMjA3MTA1MDUwMTQ4MzBaMFMxCzAJBgNVBAYTAmNuMQswCQYDVQQIEwJiajELMAkGA1UEBxMCYmoxDTALBgNVBAoTBG9wZW4xDjAMBgNVBAsTBWdhb2RlMQswCQYDVQQDEwJRaTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBAKpL13mZm4q6AFP5csQE7130Lwq8m+HICy3rBARd9vbw5Cb1wFF96KdhC5P/aASlrPb+6MSyP1nE97p3ygKJWsgxExyvVuOvh1KUqOFuK15oY7JKTk6L4eLCbkBJZV2DLffpW0HGiRpmFG8LJR0sjNOoubSd5R/6XoBwyRglsyVHprjrK2qDRvT3Edgtfvxp4HnUzMsDD3CJRtgsaDw6ECyF7fhYKEz9I6OEEVsPlpbgzRmhSeFDL77/k1mhPve1ZyKGlPcxvSSdLSAlV0hzr5NKlujHll7BbouwDnr6l/0O44AzZ0V/ieft1iBkSLirnlm56uI/8jdh8ANrD1fW4ZUCAwEAAaMhMB8wHQYDVR0OBBYEFBzudtI5UKRvHGDV+VQRzItIj3PqMA0GCSqGSIb3DQEBCwUAA4IBAQBS2EGndgvIBnf7Ce4IhDbm7F5h4L+6TYGmT9acnQbEFY8oUoFblMDgg+cETT44jU/elwbJJVmKhj/WRQl+AdSALBAgDvxq1AcjlGg+c8H3pa2BWlrxNJP9MFLIEI5bA8m5og/Epjut50uemZ9ggoNmJeW0N/a6D8euhYJKOYngUQqDu6cwLj1Ec0ptwrNRbvRXXgzjfJMPE/ii4K/b8JZ+QN2d/bl7QEvKWBSzVueZifV659qAbMh6C9TCVstWWfV53Z3Vyt+duDNU5ed7aWao42Ppw4VHslrJW0V6BXDUhhzgXx28UWY78W7LmYGCtC8PfDId2+k4tPoTNPM6HHP5"));
            try {
                PublicKey publicKey = ((X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream)).getPublicKey();
                try {
                    a(byteArrayInputStream);
                    return publicKey;
                } catch (Throwable th) {
                    return publicKey;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    a(th, "DyLoader", "init");
                    try {
                        a(byteArrayInputStream);
                        return null;
                    } catch (Throwable th3) {
                        return null;
                    }
                } catch (Throwable th4) {
                    try {
                        a(byteArrayInputStream);
                        throw th4;
                    } finally {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            byteArrayInputStream = null;
        }
    }

    public static boolean a(Context context) {
        if (cu.r(context) == 1) {
            return true;
        }
        return false;
    }

    public static boolean a(ea eaVar) {
        int i = Build.VERSION.SDK_INT;
        if (i >= eaVar.g && i <= eaVar.f) {
            return true;
        }
        return false;
    }

    public static void a(List<ee> list) {
        int i = 0;
        while (i < list.size() - 1) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < list.size(); i3++) {
                ee eeVar = list.get(i);
                ee eeVar2 = list.get(i3);
                if (a(eeVar2.e(), eeVar.e()) > 0) {
                    list.set(i, eeVar2);
                    list.set(i3, eeVar);
                }
            }
            i = i2;
        }
    }

    public static boolean b(String str, String str2) throws IOException {
        String strA = cx.a(str);
        if (strA != null && strA.equalsIgnoreCase(str2)) {
            return true;
        }
        return false;
    }

    public static boolean a(Context context, boolean z) {
        if (!z && !a(context)) {
            return false;
        }
        return true;
    }

    public static boolean a(dt dtVar, ea eaVar) {
        try {
            List<ee> listA = eb.a.a(dtVar, eaVar.c, "used");
            if (listA != null && listA.size() > 0) {
                if (a(listA.get(0).e(), eaVar.e) > 0) {
                    return true;
                }
            }
        } catch (Throwable th) {
            a(th, "dDownLoad", "isUsed");
        }
        return false;
    }

    public static void a(Throwable th, String str, String str2) {
        dl.a(th, str, str2);
    }

    public static void a(final Context context, dt dtVar, final da daVar) {
        try {
            if (new File(eb.b(context, daVar.a(), daVar.b())).exists() || TextUtils.isEmpty(eb.a(context, dtVar, daVar))) {
                return;
            }
            eg.b().a().submit(new Runnable() { // from class: com.amap.api.mapcore2d.eh.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        eb.a(context, daVar);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static boolean a(Context context, dt dtVar, String str, da daVar) {
        return a(dtVar, str, eb.a(context, str), daVar);
    }
}
