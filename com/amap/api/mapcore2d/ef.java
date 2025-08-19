package com.amap.api.mapcore2d;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.reflect.Constructor;

/* loaded from: classes41.dex */
public class ef {
    public static boolean a(ei eiVar) {
        if (eiVar != null && eiVar.a() && eiVar.d) {
            return true;
        }
        return false;
    }

    public static void a(final Context context, final String str) {
        try {
            eg.b().a().submit(new Runnable() { // from class: com.amap.api.mapcore2d.ef.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        eb.a(new dt(context, ed.c()), context, str);
                    } catch (Throwable th) {
                        eh.a(th, "InstanceFactory", "rollBack");
                    }
                }
            });
        } catch (Throwable th) {
            eh.a(th, "InstanceFactory", "rollBack");
        }
    }

    public static ei b(Context context, da daVar) {
        ei eiVarA = null;
        if (context == null) {
            return null;
        }
        try {
            if (a(context, daVar)) {
                eiVarA = eg.b().a(context, daVar);
                return eiVarA;
            }
        } catch (Throwable th) {
            eh.a(th, "IFactory", "gIns1");
        }
        return eiVarA;
    }

    public static boolean a(Context context, da daVar) {
        try {
            if (!new File(eb.a(context)).exists()) {
                return false;
            }
            File file = new File(eb.b(context, daVar.a(), daVar.b()));
            if (file.exists()) {
                return true;
            }
            eb.a(context, file, daVar);
            return false;
        } catch (Throwable th) {
            eh.a(th, "IFactory", "isdowned");
            return false;
        }
    }

    public static <T> T a(Class cls, Class[] clsArr, Object[] objArr) {
        if (cls == null) {
            return null;
        }
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(objArr);
        } catch (Throwable th) {
            eh.a(th, "IFactory", "gIns2()");
            return null;
        }
    }

    public static Class a(Context context, da daVar, String str) {
        ei eiVarB = b(context, daVar);
        try {
            if (!a(eiVarB)) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(eiVarB, str);
        } catch (Throwable th) {
            eh.a(th, "InstanceFactory", "loadpn");
            return null;
        }
    }

    public static <T> T a(ei eiVar, String str, Class[] clsArr, Object[] objArr) {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass;
        try {
            if (a(eiVar) && (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(eiVar, str)) != null) {
                Constructor<T> declaredConstructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getDeclaredConstructor(clsArr);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(objArr);
            }
            return null;
        } catch (Throwable th) {
            eh.a(th, "IFactory", "getWrap");
            return null;
        }
    }

    public static <T> T a(Context context, da daVar, String str, Class cls, Class[] clsArr, Object[] objArr) throws cp {
        T t2 = (T) a(b(context, daVar), str, clsArr, objArr);
        if (t2 != null) {
            return t2;
        }
        T t3 = (T) a(cls, clsArr, objArr);
        if (t3 != null) {
            return t3;
        }
        throw new cp("获取对象错误");
    }
}
