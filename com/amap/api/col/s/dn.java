package com.amap.api.col.s;

import android.content.Context;
import com.GlobalProxyLancet;
import com.amap.api.col.s.cw;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* loaded from: classes41.dex */
public final class dn {
    public static String a() {
        return bw.a(System.currentTimeMillis());
    }

    public static dh a(WeakReference<dh> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new dh());
        }
        return weakReference.get();
    }

    public static String a(Context context, bv bvVar) {
        StringBuilder sb = new StringBuilder();
        try {
            String strF = bo.f(context);
            sb.append("\"sim\":\"");
            sb.append(strF);
            sb.append("\",\"sdkversion\":\"");
            sb.append(bvVar.d());
            sb.append("\",\"product\":\"");
            sb.append(bvVar.b());
            sb.append("\",\"ed\":\"");
            sb.append(bvVar.e());
            sb.append("\",\"nt\":\"");
            sb.append(bo.d(context));
            sb.append("\",\"np\":\"");
            sb.append(bo.b(context));
            sb.append("\",\"mnc\":\"");
            sb.append(bo.c(context));
            sb.append("\",\"ant\":\"");
            sb.append(bo.e(context));
            sb.append("\"");
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return sb.toString();
    }

    public static byte[] a(cw cwVar, String str) {
        cw.b bVarA;
        byte[] bArr = new byte[0];
        InputStream inputStreamA = null;
        try {
            bVarA = cwVar.a(str);
            if (bVarA != null) {
                try {
                    inputStreamA = bVarA.a();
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
                        cl.c(th, "sui", "rdS");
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
            }
            return bArr;
        } catch (Throwable th10) {
            th = th10;
            bVarA = null;
        }
    }

    public static String a(String str, String str2, int i, String str3, String str4) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(",\"timestamp\":\"");
        stringBuffer.append(str2);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(i);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str3);
        stringBuffer.append("\",\"detail\":\"");
        stringBuffer.append(str4);
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }

    public static void a(Context context, dh dhVar, String str, int i, int i2, String str2) {
        dhVar.a = cj.c(context, str);
        dhVar.d = i;
        dhVar.b = i2;
        dhVar.c = str2;
    }
}
