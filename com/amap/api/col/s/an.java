package com.amap.api.col.s;

import O.O;
import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public final class an {
    public static dl a;

    public static String a(AMapException aMapException) {
        if (aMapException != null) {
            if (aMapException.getErrorLevel() == 0) {
                int errorCode = aMapException.getErrorCode();
                if (errorCode == 0) {
                    return "4";
                }
                int iPow = (int) Math.pow(10.0d, Math.floor(Math.log10(errorCode)));
                return String.valueOf((errorCode % iPow) + (iPow * 4));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aMapException.getErrorCode());
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static String a(String str, boolean z) {
        String str2 = str;
        try {
            String strSubstring = "";
            int iIndexOf = str2.indexOf("?");
            int length = str2.length();
            if (iIndexOf > 0) {
                String strSubstring2 = str2.substring(0, iIndexOf);
                int i = iIndexOf + 1;
                if (i < length) {
                    strSubstring = str2.substring(i);
                }
                str2 = strSubstring2;
            }
            return O.C("{\"RequestPath\":\"", str2, "\",\"RequestParm\":\"", strSubstring, "\",\"IsCacheRequest\":", Boolean.valueOf(z), "}");
        } catch (Throwable th) {
            i.a(th, "StatisticsUtil", "generateNetWorkResponseStatisticsEntity");
            return null;
        }
    }

    public static void a(String str, String str2, AMapException aMapException) {
        if (str != null) {
            String errorType = aMapException.getErrorType();
            String strA = a(aMapException);
            if (strA != null && strA.length() > 0) {
                cl.a(h.a(true), str, errorType, str2, strA);
            }
        }
    }

    public static void a(Context context, String str, boolean z) {
        try {
            String strA = a(str, z);
            if (strA != null && strA.length() > 0) {
                dl dlVar = new dl(context, "sea", "9.3.1", "O006");
                dlVar.a(strA);
                dm.a(dlVar, context);
            }
        } catch (Throwable th) {
            i.a(th, "StatisticsUtil", "recordResponseAction");
        }
    }

    public static String a(String str, long j, boolean z) {
        try {
            return "{\"RequestPath\":\"" + str + "\",\"ResponseTime\":" + j + ",\"Success\":" + z + "}";
        } catch (Throwable th) {
            i.a(th, "StatisticsUtil", "generateNetWorkResponseStatisticsEntity");
            return null;
        }
    }

    public static void a(Context context, String str, long j, boolean z) {
        try {
            String strA = a(str, j, z);
            if (strA != null && strA.length() > 0) {
                if (a == null) {
                    a = new dl(context, "sea", "9.3.1", "O002");
                }
                a.a(strA);
                dm.a(a, context);
            }
        } catch (Throwable th) {
            i.a(th, "StatisticsUtil", "recordResponseAction");
        }
    }
}
