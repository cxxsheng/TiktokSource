package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HPA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPA {
    public static final C0HPA LIZJ = new C0HPA();
    public final Map<Class<?>, C0HPC> LIZ = new HashMap();
    public final Map<Class<?>, Boolean> LIZIZ = new HashMap();

    public final C0HPC LIZIZ(Class<?> cls) {
        C0HPC c0hpc = (C0HPC) ((HashMap) this.LIZ).get(cls);
        if (c0hpc != null) {
            return c0hpc;
        }
        return LIZ(cls, null);
    }

    public final C0HPC LIZ(Class<?> cls, Method[] methodArr) throws SecurityException {
        int i;
        C0HPC c0hpcLIZIZ;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (c0hpcLIZIZ = LIZIZ(superclass)) != null) {
            map.putAll(c0hpcLIZIZ.LIZIZ);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0HPB, Lifecycle.Event> entry : LIZIZ(cls2).LIZIZ.entrySet()) {
                LIZJ(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            OnLifecycleEvent onLifecycleEvent = (OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class);
            if (onLifecycleEvent != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (LifecycleOwner.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                } else {
                    i = 0;
                }
                Lifecycle.Event eventValue = onLifecycleEvent.value();
                if (parameterTypes.length > 1) {
                    if (Lifecycle.Event.class.isAssignableFrom(parameterTypes[1])) {
                        if (eventValue == Lifecycle.Event.ON_ANY) {
                            i = 2;
                        } else {
                            throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                        }
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                }
                if (parameterTypes.length <= 2) {
                    LIZJ(map, new C0HPB(method, i), eventValue, cls);
                    z = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0HPC c0hpc = new C0HPC(map);
        ((HashMap) this.LIZ).put(cls, c0hpc);
        ((HashMap) this.LIZIZ).put(cls, Boolean.valueOf(z));
        return c0hpc;
    }

    public static void LIZJ(Map map, C0HPB c0hpb, Lifecycle.Event event, Class cls) {
        HashMap map2 = (HashMap) map;
        Object obj = map2.get(c0hpb);
        if (obj != null) {
            if (event != obj) {
                Method method = c0hpb.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Method ");
                sb.append(method.getName());
                sb.append(" in ");
                sb.append(cls.getName());
                sb.append(" already declared with different @OnLifecycleEvent value: previous value ");
                sb.append(obj);
                sb.append(", new value ");
                sb.append(event);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return;
        }
        map2.put(c0hpb, event);
    }
}
