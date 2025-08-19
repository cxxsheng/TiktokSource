package com.alibaba.gaiax.utils;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GXSystemProp {
    public static final GXSystemProp INSTANCE = new GXSystemProp();
    public static Class<?> classType;
    public static Method getMethod;
    public static Method setMethod;

    private final void init() throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        try {
            if (classType == null) {
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
                classType = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                Method declaredMethod2 = null;
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                    declaredMethod = null;
                } else {
                    declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("set", String.class, String.class);
                }
                setMethod = declaredMethod;
                Class<?> cls = classType;
                if (cls != null) {
                    declaredMethod2 = cls.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class, String.class);
                }
                getMethod = declaredMethod2;
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final String get(String key, String value) throws NoSuchMethodException, SecurityException {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        init();
        try {
            Method method = getMethod;
            Object obj = null;
            if (method != null) {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, classType, new Object[]{key, value});
            } else {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            }
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String) {
                obj = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
            return (String) obj;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return value;
        }
    }

    public final void set(String key, String value) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        init();
        try {
            Method method = setMethod;
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, classType, new Object[]{key, value});
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
