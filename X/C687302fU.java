package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.utility.reflect.ReflectException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.02fU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C687302fU {
    public static WeakHashMap<Object, Map<Class, Object>> LIZ;

    public static Object LIZ(Class cls, final Object obj) {
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
        if (LIZ == null) {
            LIZ = new WeakHashMap<>();
        }
        Map<Class, Object> map = LIZ.get(obj);
        if (map == null) {
            map = new HashMap<>();
            LIZ.put(obj, map);
        }
        if (map.get(cls) == null) {
            if (obj == null) {
                objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = null;
            } else {
                objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(obj.getClass().getClassLoader(), new Class[]{cls}, new InvocationHandler(obj) { // from class: X.02VL
                    public final Object a;

                    {
                        this.a = obj;
                    }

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
                    public final Object invoke(Object obj2, Method method, Object[] objArr) {
                        Object obj3 = this.a;
                        if (obj3 == null) {
                            return LIZ(Reflect.wrapper(method.getReturnType()));
                        }
                        if (Proxy.isProxyClass(obj3.getClass())) {
                            return Proxy.getInvocationHandler(this.a).invoke(this.a, method, objArr);
                        }
                        try {
                            return Reflect.on(this.a).call(method.getName(), method.getParameterTypes(), objArr).get();
                        } catch (ReflectException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.uti1.pro258", "inv1", "com/bytedance/common/utility/reflect/ReflectException", ProfileManager.VERSION);
                            return LIZ(Reflect.wrapper(method.getReturnType()));
                        }
                    }
                });
            }
            map.put(cls, objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
        }
        return map.get(cls);
    }
}
