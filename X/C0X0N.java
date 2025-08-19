package X;

import com.GlobalProxyLancet;
import com.bytedance.classroom.sdk.platform.spi.ServiceFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0X0N, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X0N {
    public static final C0X0N LIZ = new C0X0N();
    public static final ConcurrentHashMap<Class<?>, Object> LIZIZ = new ConcurrentHashMap<>();

    public static Object LIZ(Class cls) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ServiceFinder serviceFinder = (ServiceFinder) cls.getAnnotation(ServiceFinder.class);
        if (serviceFinder == null) {
            return null;
        }
        try {
            Constructor declaredConstructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(serviceFinder.serviceName()).getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            if (cls.isInstance(objNewInstance)) {
                LIZIZ.put(cls, objNewInstance);
                return objNewInstance;
            }
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.cla.sd.pla.spi.ser5", "findServiceBySign", "java/lang/ClassCastException", ProfileManager.VERSION);
        } catch (ClassNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cla.sd.pla.spi.ser5", "findServiceBySign", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            return null;
        } catch (ExceptionInInitializerError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cla.sd.pla.spi.ser5", "findServiceBySign", "java/lang/ExceptionInInitializerError", ProfileManager.VERSION);
            return null;
        } catch (IllegalAccessException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.cla.sd.pla.spi.ser5", "findServiceBySign", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            return null;
        } catch (InstantiationException e5) {
            CatcherTrace.reportThrowable(e5, "c.b.cla.sd.pla.spi.ser5", "findServiceBySign", "java/lang/InstantiationException", ProfileManager.VERSION);
            return null;
        } catch (SecurityException e6) {
            CatcherTrace.reportThrowable(e6, "c.b.cla.sd.pla.spi.ser5", "findServiceBySign", "java/lang/SecurityException", ProfileManager.VERSION);
            e6.getClass().getClassLoader().getClass();
            cls.getClassLoader().getClass();
            return null;
        }
        return null;
    }

    @JvmStatic
    public static final <T> T LIZIZ(Class<T> clazz) {
        Object obj;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        synchronized (C0X0N.class) {
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LIZIZ;
            obj = concurrentHashMap.get(clazz);
            if (obj == null) {
                obj = null;
            }
            if (obj == null) {
                Set<Map.Entry<Class<?>, Object>> setEntrySet = concurrentHashMap.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Intrinsics.checkNotNull(entry);
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                    Object value = entry.getValue();
                    if (clazz.isAssignableFrom((Class) key) && value != null) {
                        LIZIZ.put(clazz, value);
                        obj = (T) value;
                    }
                }
            }
            if (obj == null) {
                LIZ.getClass();
                obj = (T) LIZ(clazz);
            }
        }
        return (T) obj;
    }

    @JvmStatic
    public static final <T> void LIZJ(KClass<T> clazz, T service) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(service, "service");
        if (clazz.isInstance(service)) {
            LIZIZ.put(JvmClassMappingKt.getJavaObjectType(clazz), service);
            return;
        }
        throw new IllegalArgumentException("Service type error!");
    }
}
