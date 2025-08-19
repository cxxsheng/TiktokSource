package com.alipay.sdk.m.j0;

import android.content.Context;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class b {
    public static Object b;
    public static Class<?> c;
    public static Method d;
    public static Method e;
    public static Method f;
    public static Method g;

    public static boolean a() {
        if (c != null && b != null) {
            return true;
        }
        return false;
    }

    static {
        try {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.id.impl.IdProviderImpl");
            c = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            b = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            d = c.getMethod("getUDID", Context.class);
            e = c.getMethod("getOAID", Context.class);
            f = c.getMethod("getVAID", Context.class);
            g = c.getMethod("getAAID", Context.class);
        } catch (Exception unused) {
        }
    }

    public static String a(Context context) {
        return a(context, g);
    }

    public static String b(Context context) {
        return a(context, e);
    }

    public static String c(Context context) {
        return a(context, d);
    }

    public static String d(Context context) {
        return a(context, f);
    }

    public static String a(Context context, Method method) {
        Object obj = b;
        if (obj != null && method != null) {
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{context});
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
