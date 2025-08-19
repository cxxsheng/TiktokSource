package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.1EQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285461EQz {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final Map<Class<?>, C2285451EQy> LJFF = new IdentityHashMap();
    public final Map<Object, Object> LJI = new IdentityHashMap();
    public final Map<Class<?>, C2221681Bqd> LJII = new IdentityHashMap();
    public final Deque<Object> LJIIIIZZ = new ArrayDeque(16384);
    public long LJIIIZ;
    public long LJIIJ;

    static {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("java.lang.management.ManagementFactory");
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("java.lang.management.MemoryPoolMXBean");
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("java.lang.management.MemoryUsage");
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getMemoryPoolMXBeans", new Class[0]);
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("getUsage", new Class[0]);
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3.getMethod("getMax", new Class[0]);
        } catch (ClassNotFoundException | NoSuchMethodException | SecurityException e) {
            CatcherTrace.reportThrowable(e, "c.b.jed.mo.uti.ObjectSizeCalculator", "<clinit>", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
        }
    }

    public C2285461EQz(C1ER2 c1er2) {
        Objects.requireNonNull(c1er2);
        this.LIZ = 40;
        this.LIZIZ = 24;
        this.LIZJ = 8;
        this.LIZLLL = 8;
        this.LJ = 8;
    }

    public static long[] LIZ(Object obj) {
        long[] jArr;
        if (obj == null) {
            return new long[]{0, 0};
        }
        C2285461EQz c2285461EQz = new C2285461EQz(C1ER1.LIZ);
        synchronized (c2285461EQz) {
            ((IdentityHashMap) c2285461EQz.LJII).clear();
            while (true) {
                try {
                    c2285461EQz.LIZLLL(obj);
                    if (((ArrayDeque) c2285461EQz.LJIIIIZZ).isEmpty()) {
                        jArr = new long[]{c2285461EQz.LJIIIZ, c2285461EQz.LJIIJ};
                    } else {
                        if (c2285461EQz.LJIIJ == 0) {
                            c2285461EQz.LJIIJ = c2285461EQz.LJIIIZ;
                        }
                        obj = ((ArrayDeque) c2285461EQz.LJIIIIZZ).removeFirst();
                    }
                } finally {
                    ((IdentityHashMap) c2285461EQz.LJI).clear();
                    ((ArrayDeque) c2285461EQz.LJIIIIZZ).clear();
                    c2285461EQz.LJIIIZ = 0L;
                    c2285461EQz.LJIIJ = 0L;
                }
            }
        }
        return jArr;
    }

    public static long LIZIZ(Class<?> cls) {
        if (cls != Boolean.TYPE && cls != Byte.TYPE) {
            if (cls != Character.TYPE && cls != Short.TYPE) {
                if (cls != Integer.TYPE && cls != Float.TYPE) {
                    if (cls != Long.TYPE && cls != Double.TYPE) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Encountered unexpected primitive type ");
                        sb.append(cls.getName());
                        throw new AssertionError(StringBuilderCache.release(sb));
                    }
                    return 8L;
                }
                return 4L;
            }
            return 2L;
        }
        return 1L;
    }

    public final void LIZLLL(Object obj) throws IllegalAccessException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (!((IdentityHashMap) this.LJI).containsKey(obj)) {
            Class<?> cls = obj.getClass();
            if (cls == C1ER0.class) {
                ((C1ER0) obj).LIZ(this);
                return;
            }
            ((IdentityHashMap) this.LJI).put(obj, obj);
            if (cls.isArray()) {
                Class<?> cls2 = obj.getClass();
                Class<?> componentType = cls2.getComponentType();
                int length = Array.getLength(obj);
                if (componentType.isPrimitive()) {
                    long jLIZIZ = this.LIZ + (length * LIZIZ(componentType));
                    long j = this.LIZJ;
                    LIZJ(cls2, (((jLIZIZ + j) - 1) / j) * j);
                    return;
                }
                long j2 = this.LIZJ;
                LIZJ(cls2, ((((this.LIZ + (length * this.LIZLLL)) + j2) - 1) / j2) * j2);
                if (length == 0) {
                    return;
                }
                if (length != 1) {
                    final Object[] objArr = (Object[]) obj;
                    ((ArrayDeque) this.LJIIIIZZ).addLast(new Object(objArr) { // from class: X.1ER0
                        public final Object[] LIZ;

                        {
                            this.LIZ = objArr;
                        }

                        public final void LIZ(C2285461EQz c2285461EQz) {
                            for (Object obj2 : this.LIZ) {
                                if (obj2 != null) {
                                    c2285461EQz.LIZLLL(obj2);
                                }
                            }
                        }
                    });
                    return;
                } else {
                    Object obj2 = Array.get(obj, 0);
                    if (obj2 == null) {
                        return;
                    }
                    ((ArrayDeque) this.LJIIIIZZ).addLast(obj2);
                    return;
                }
            }
            C2285451EQy c2285451EQy = (C2285451EQy) ((IdentityHashMap) this.LJFF).get(cls);
            if (c2285451EQy == null) {
                c2285451EQy = new C2285451EQy(this, cls);
                ((IdentityHashMap) this.LJFF).put(cls, c2285451EQy);
            }
            LIZJ(obj.getClass(), c2285451EQy.LIZ);
            for (Field field : c2285451EQy.LIZJ) {
                try {
                    Object obj3 = field.get(obj);
                    if (obj3 != null) {
                        ((ArrayDeque) this.LJIIIIZZ).addLast(obj3);
                    }
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.b.jed.mo.uti.ObjectSizeCalculator$ClassSizeInfo", "enqueueReferencedObjects", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    AssertionError assertionError = new AssertionError("Unexpected denial of access to " + field);
                    assertionError.initCause(e);
                    throw assertionError;
                }
            }
        }
    }

    public final void LIZJ(Class<?> cls, long j) {
        C2221681Bqd c2221681Bqd = (C2221681Bqd) ((IdentityHashMap) this.LJII).get(cls);
        if (c2221681Bqd == null) {
            c2221681Bqd = new C2221681Bqd(cls);
            ((IdentityHashMap) this.LJII).put(cls, c2221681Bqd);
        }
        c2221681Bqd.LIZIZ++;
        c2221681Bqd.LIZJ += j;
        this.LJIIIZ += j;
    }
}
