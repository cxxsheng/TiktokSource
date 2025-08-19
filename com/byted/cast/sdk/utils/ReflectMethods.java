package com.byted.cast.sdk.utils;

import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class ReflectMethods {
    public static final String TAG = ReflectMethods.class.getName();

    public static Object invokeStaticMethod(String str, String str2, Class[] clsArr, Object[] objArr, ContextManager.CastContext castContext) throws NoSuchMethodException, SecurityException {
        CastLogger logger = ContextManager.getLogger(castContext);
        try {
            Method method = null;
            for (Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str); clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != Object.class; clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getSuperclass()) {
                try {
                    method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(str2, clsArr);
                } catch (Exception unused) {
                }
                if (method != null) {
                    break;
                }
            }
            if (method != null) {
                if (!method.isAccessible()) {
                    method.setAccessible(true);
                }
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, objArr);
                String str3 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invoke ");
                sb.append(str2);
                sb.append(" method succeed");
                logger.d(str3, StringBuilderCache.release(sb));
                return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
            String str4 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not found ");
            sb2.append(str2);
            sb2.append(" method");
            logger.i(str4, StringBuilderCache.release(sb2));
            return null;
        } catch (Exception e) {
            String str5 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("invoke ");
            sb3.append(str2);
            sb3.append(" method failed: ");
            sb3.append(e);
            logger.i(str5, StringBuilderCache.release(sb3));
            return null;
        }
    }
}
