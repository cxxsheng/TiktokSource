package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.platform.godzilla.common.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02VD, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C02VD extends C02VI implements InvocationHandler {
    public static final Map<String, C02VI> e = new HashMap();
    public static final Map<Class<?>, Class<?>> f;
    public Object b;
    public boolean d;
    public final HashMap<String, C02VI> a = new HashMap<>();
    public final boolean c = true;

    static {
        HashMap map = new HashMap();
        f = map;
        map.put(Boolean.class, Boolean.TYPE);
        map.put(Byte.class, Byte.TYPE);
        map.put(Character.class, Character.TYPE);
        map.put(Short.class, Short.TYPE);
        map.put(Integer.class, Integer.TYPE);
        map.put(Long.class, Long.TYPE);
        map.put(Double.class, Double.TYPE);
        map.put(Float.class, Float.TYPE);
    }

    public static void LIZJ(String str, C02VI c02vi) {
        ((HashMap) e).put(str, c02vi);
    }

    @Override // X.C02VI
    public final Object LIZIZ(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        C02VI c02vi = (C02VI) ((HashMap) e).get(name);
        if (c02vi == null && (c02vi = this.a.get(name)) == null) {
            return null;
        }
        return c02vi.LIZIZ(obj, method, objArr);
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws SecurityException {
        Object objLIZ;
        if (this.d) {
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            if (!this.c) {
                return method.invoke(this.b, objArr);
            }
            try {
                objLIZ = LIZIZ(this.b, method, objArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pla.god.cr.boostcrash.api.deadobject.MethodProxy", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                th.toString();
                Logger.LIZ();
                objLIZ = null;
            }
            if (objLIZ == null) {
                try {
                    objLIZ = method.invoke(this.b, objArr);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.pla.god.cr.boostcrash.api.deadobject.MethodProxy", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    th2.toString();
                    Logger.LIZ();
                }
            }
            try {
                objLIZ = LIZ(this.b, method, objArr, objLIZ);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.pla.god.cr.boostcrash.api.deadobject.MethodProxy", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                th3.toString();
                Logger.LIZ();
            }
            if (objLIZ != null) {
                return objLIZ;
            }
            Class<?> returnType = method.getReturnType();
            if (returnType == null) {
                return null;
            }
            boolean zIsPrimitive = returnType.isPrimitive();
            Object obj2 = returnType;
            if (!zIsPrimitive) {
                Object obj3 = ((HashMap) f).get(returnType);
                obj2 = obj3;
                if (obj3 == null) {
                    return null;
                }
            }
            if (obj2 == Boolean.TYPE) {
                return Boolean.FALSE;
            }
            if (obj2 == Void.TYPE) {
                return new Object();
            }
            return 0;
        }
        throw new IllegalStateException("setTarget must be invoked before this invoke");
    }

    @Override // X.C02VI
    public final Object LIZ(Object obj, Method method, Object[] objArr, Object obj2) {
        String name = method.getName();
        C02VI c02vi = (C02VI) ((HashMap) e).get(name);
        if (c02vi != null || (c02vi = this.a.get(name)) != null) {
            return c02vi.LIZ(obj, method, objArr, obj2);
        }
        return obj2;
    }
}
