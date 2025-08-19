package com.alibaba.a.b.d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.UnsupportedEncodingException;
import java.util.Random;

/* loaded from: classes41.dex */
public class m {
    public static final Random a = new Random();

    public static final String a() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        Random random = a;
        int iNextInt = random.nextInt();
        int iNextInt2 = random.nextInt();
        byte[] bArrA = f.a(iCurrentTimeMillis);
        byte[] bArrA2 = f.a(iNanoTime);
        byte[] bArrA3 = f.a(iNextInt);
        byte[] bArrA4 = f.a(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrA, 0, bArr, 0, 4);
        System.arraycopy(bArrA2, 0, bArr, 4, 4);
        System.arraycopy(bArrA3, 0, bArr, 8, 4);
        System.arraycopy(bArrA4, 0, bArr, 12, 4);
        return c.b(bArr, 2);
    }

    public static String a(Context context) {
        if (context != null) {
            try {
                String string = KevaSpAopHook.getSharedPreferences(context, "UTCommon", 0).getString("_ie", "");
                if (!TextUtils.isEmpty(string)) {
                    String str = new String(c.a(string.getBytes(), 2), "UTF-8");
                    if (!TextUtils.isEmpty(str)) {
                        return str;
                    }
                }
            } catch (Exception unused) {
            }
        }
        String strA = TextUtils.isEmpty(null) ? a() : null;
        if (context != null) {
            try {
                SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "UTCommon", 0).edit();
                editorEdit.putString("_ie", new String(c.c(strA.getBytes("UTF-8"), 2)));
                editorEdit.commit();
                return strA;
            } catch (UnsupportedEncodingException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return strA;
    }

    public static String b(Context context) {
        if (context != null) {
            try {
                String string = KevaSpAopHook.getSharedPreferences(context, "UTCommon", 0).getString("_is", "");
                if (!TextUtils.isEmpty(string)) {
                    String str = new String(c.a(string.getBytes(), 2), "UTF-8");
                    if (!TextUtils.isEmpty(str)) {
                        return str;
                    }
                }
            } catch (Exception unused) {
            }
        }
        String strA = TextUtils.isEmpty(null) ? a() : null;
        if (context != null) {
            try {
                SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "UTCommon", 0).edit();
                editorEdit.putString("_is", new String(c.c(strA.getBytes("UTF-8"), 2)));
                editorEdit.commit();
                return strA;
            } catch (UnsupportedEncodingException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return strA;
    }
}
