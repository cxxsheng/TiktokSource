package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use ObjectContainer instead")
/* renamed from: X.0S0P, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S0P {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C0S0P LIZ;
    public final Map<Class<?>, Object> LIZIZ;
    public boolean LIZJ;

    public C0S0P() {
        this(0);
    }

    public C0S0P(int i) {
        this.LIZ = null;
        this.LIZIZ = new HashMap();
    }

    public final synchronized <T extends InterfaceC383470Ety> T LIZ(Class<T> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = ((HashMap) this.LIZIZ).get(clazz);
        if (obj != null) {
            return (T) obj;
        }
        Iterator it = ((HashMap) this.LIZIZ).keySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (LIZIZ(clazz, (Class) next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Class cls = (Class) next;
        C0S0P c0s0p = this.LIZ;
        if (cls != null) {
            Object obj2 = ((HashMap) this.LIZIZ).get(cls);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of com.bytedance.als.ApiCenter.get");
            return (T) obj2;
        }
        if (c0s0p != null) {
            return (T) c0s0p.LIZ(clazz);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not found ");
        sb.append(clazz);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final synchronized <T extends InterfaceC383470Ety> T LIZJ(Class<T> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = ((HashMap) this.LIZIZ).get(clazz);
        if (obj != null) {
            return (T) obj;
        }
        Iterator it = ((HashMap) this.LIZIZ).keySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (LIZIZ(clazz, (Class) next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Class cls = (Class) next;
        C0S0P c0s0p = this.LIZ;
        if (cls != null) {
            Object obj2 = ((HashMap) this.LIZIZ).get(cls);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of com.bytedance.als.ApiCenter.opt");
            return (T) obj2;
        }
        if (c0s0p == null) {
            return null;
        }
        return (T) c0s0p.LIZJ(clazz);
    }

    public final <T extends InterfaceC383470Ety> void LIZLLL(T instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (this.LIZJ) {
            return;
        }
        Class<?> cls = instance.getClass();
        if (!Intrinsics.areEqual(cls, InterfaceC383470Ety.class)) {
            for (Class cls2 : ((HashMap) this.LIZIZ).keySet()) {
                if (!Intrinsics.areEqual(cls, cls2)) {
                    if (!LIZIZ(cls, cls2)) {
                        if (LIZIZ(cls2, cls)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(cls);
                            sb.append(" parent found ");
                            sb.append(cls2);
                            throw new IllegalStateException(StringBuilderCache.release(sb));
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(cls);
                        sb2.append(" child found ");
                        sb2.append(cls2);
                        throw new IllegalStateException(StringBuilderCache.release(sb2));
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(cls);
                    sb3.append(" already register");
                    throw new IllegalStateException(StringBuilderCache.release(sb3));
                }
            }
            ((HashMap) this.LIZIZ).put(cls, instance);
            return;
        }
        throw new IllegalArgumentException("ApiComponent can't register, use subclass instead");
    }

    public static boolean LIZIZ(Class cls, Class cls2) {
        if (cls.isInterface()) {
            Class<?>[] interfaces = cls2.getInterfaces();
            Intrinsics.checkNotNullExpressionValue(interfaces, "interfaces");
            for (Class<?> i : interfaces) {
                if (Intrinsics.areEqual(i, cls)) {
                    return true;
                }
                Intrinsics.checkNotNullExpressionValue(i, "i");
                if (LIZIZ(cls, i)) {
                    return true;
                }
            }
            return false;
        }
        while (!Intrinsics.areEqual(cls2, Object.class)) {
            if (Intrinsics.areEqual(cls2, cls)) {
                return true;
            }
            cls2 = cls2.getSuperclass();
            Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<*>");
        }
        return false;
    }
}
