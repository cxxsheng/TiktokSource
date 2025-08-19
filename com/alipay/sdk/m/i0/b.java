package com.alipay.sdk.m.i0;

import android.content.Context;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* loaded from: classes41.dex */
public class b {
    public static Method b;

    public static String a(Context context) {
        f fVarA = f.a();
        return fVarA.a(context.getApplicationContext(), fVarA.c);
    }

    public static void a(boolean z) {
        f.a();
        f.a(z);
    }

    public static final boolean a() throws NoSuchMethodException, SecurityException {
        Context context = null;
        try {
            if (b == null) {
                Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
                b = method;
                method.setAccessible(true);
            }
            context = (Context) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(b, null, new Object[0]);
        } catch (Exception unused) {
        }
        if (context == null) {
            return false;
        }
        return f.a().a(context, false);
    }

    public static String b(Context context) {
        f fVarA = f.a();
        return fVarA.a(context.getApplicationContext(), fVarA.b);
    }

    public static String c(Context context) {
        f fVarA = f.a();
        return fVarA.a(context.getApplicationContext(), fVarA.a);
    }

    public static String d(Context context) {
        f fVarA = f.a();
        return fVarA.a(context.getApplicationContext(), fVarA.d);
    }
}
