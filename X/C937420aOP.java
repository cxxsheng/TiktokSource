package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.utility.reflect.ReflectException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.Lazy;

/* renamed from: X.0aOP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937420aOP {
    public static <T extends IService> T LIZIZ(Class<T> cls) {
        Lazy lazy = ServiceCache.LIZ;
        T t2 = (T) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(cls);
        if (t2 == null) {
            T t3 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: X.02PI
                public final Object a = null;

                public static Object LIZ(Class cls2) {
                    if (cls2 == Boolean.class) {
                        return Boolean.FALSE;
                    }
                    if (cls2 != Integer.class && cls2 != Short.class && cls2 != Byte.class) {
                        if (cls2 == Double.class) {
                            return Double.valueOf(0.0d);
                        }
                        if (cls2 == Character.class) {
                            return "";
                        }
                        if (cls2 == Long.class) {
                            return 0L;
                        }
                        if (cls2 == Float.class) {
                            return Float.valueOf(0.0f);
                        }
                        return null;
                    }
                    return 0;
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    Object obj2 = this.a;
                    if (obj2 == null) {
                        return LIZ(Reflect.wrapper(method.getReturnType()));
                    }
                    try {
                        return Reflect.on(obj2).call(method.getName(), method.getParameterTypes(), objArr).get();
                    } catch (ReflectException e) {
                        CatcherTrace.reportThrowable(e, "c.b.li.liv576", "inv1", "com/bytedance/common/utility/reflect/ReflectException", ProfileManager.VERSION);
                        return LIZ(Reflect.wrapper(method.getReturnType()));
                    }
                }
            });
            ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).registerService(cls, t3);
            return t3;
        }
        return t2;
    }

    public static <T extends IService> void LIZ(Class<T> cls, T t2) {
        Lazy lazy = ServiceCache.LIZ;
        ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).registerService(cls, t2);
    }
}
