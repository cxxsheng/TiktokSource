package com.amap.api.mapcore2d;

import android.content.Context;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.em;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* loaded from: classes41.dex */
public class fh {
    public static String a() {
        return db.a(System.currentTimeMillis());
    }

    public static fa a(WeakReference<fa> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new fa());
        }
        return weakReference.get();
    }

    public static String a(Context context, da daVar) {
        StringBuilder sb = new StringBuilder();
        try {
            String strG = cu.g(context);
            sb.append("\"sim\":\"");
            sb.append(strG);
            sb.append("\",\"sdkversion\":\"");
            sb.append(daVar.c());
            sb.append("\",\"product\":\"");
            sb.append(daVar.a());
            sb.append("\",\"ed\":\"");
            sb.append(daVar.e());
            sb.append("\",\"nt\":\"");
            sb.append(cu.e(context));
            sb.append("\",\"np\":\"");
            sb.append(cu.c(context));
            sb.append("\",\"mnc\":\"");
            sb.append(cu.d(context));
            sb.append("\",\"ant\":\"");
            sb.append(cu.f(context));
            sb.append("\"");
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return sb.toString();
    }

    public static byte[] a(em emVar, String str, boolean z) {
        em.b bVarA;
        byte[] bArr = new byte[0];
        InputStream inputStreamA = null;
        try {
            bVarA = emVar.a(str);
            if (bVarA == null) {
                return bArr;
            }
            try {
                inputStreamA = bVarA.a(0);
                if (inputStreamA == null) {
                    try {
                        bVarA.close();
                        return bArr;
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return bArr;
                    }
                }
                bArr = new byte[inputStreamA.available()];
                inputStreamA.read(bArr);
                if (z) {
                    emVar.c(str);
                }
                try {
                    inputStreamA.close();
                } catch (Throwable th2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
                try {
                    bVarA.close();
                    return bArr;
                } catch (Throwable th3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                    return bArr;
                }
            } catch (Throwable th4) {
                th = th4;
                try {
                    Cdo.c(th, "sui", "rdS");
                    if (inputStreamA != null) {
                        try {
                            inputStreamA.close();
                        } catch (Throwable th5) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                        }
                    }
                    if (bVarA != null) {
                        try {
                            bVarA.close();
                            return bArr;
                        } catch (Throwable th6) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
                            return bArr;
                        }
                    }
                    return bArr;
                } catch (Throwable th7) {
                    if (inputStreamA != null) {
                        try {
                            inputStreamA.close();
                        } catch (Throwable th8) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th8);
                        }
                    }
                    if (bVarA != null) {
                        try {
                            bVarA.close();
                            throw th7;
                        } catch (Throwable th9) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th9);
                            throw th7;
                        }
                    }
                    throw th7;
                }
            }
        } catch (Throwable th10) {
            th = th10;
            bVarA = null;
        }
    }

    public static void a(Context context, fa faVar, String str, int i, int i2, String str2) {
        faVar.a = dm.c(context, str);
        faVar.d = i;
        faVar.b = i2;
        faVar.c = str2;
    }

    public static String a(String str, String str2, String str3, int i, String str4, String str5) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str2);
        stringBuffer.append(",\"timestamp\":\"");
        stringBuffer.append(str3);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(i);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str4);
        stringBuffer.append("\",\"detail\":\"");
        stringBuffer.append(str5);
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }
}
