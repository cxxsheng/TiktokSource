package com.alipay.sdk.m.l0;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.util.Random;

/* loaded from: classes41.dex */
public class d {
    public static String b(Context context) {
        return "";
    }

    public static String b() {
        String strA = g.a("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(strA)) {
            strA = g.a("ro.sys.aliyun.clouduuid", "");
        }
        if (TextUtils.isEmpty(strA)) {
            return c();
        }
        return strA;
    }

    public static String c() {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]), null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String a() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        int iNextInt = new Random().nextInt();
        int iNextInt2 = new Random().nextInt();
        byte[] bArrA = c.a(iCurrentTimeMillis);
        byte[] bArrA2 = c.a(iNanoTime);
        byte[] bArrA3 = c.a(iNextInt);
        byte[] bArrA4 = c.a(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrA, 0, bArr, 0, 4);
        System.arraycopy(bArrA2, 0, bArr, 4, 4);
        System.arraycopy(bArrA3, 0, bArr, 8, 4);
        System.arraycopy(bArrA4, 0, bArr, 12, 4);
        return b.c(bArr, 2);
    }

    public static String a(Context context) {
        String strB = null;
        if (f.m176a((String) null)) {
            strB = b();
        }
        if (f.m176a(strB)) {
            return a();
        }
        return strB;
    }
}
