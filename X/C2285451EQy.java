package X;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.LinkedList;

/* renamed from: X.1EQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2285451EQy {
    public final long LIZ;
    public final long LIZIZ;
    public final Field[] LIZJ;

    public C2285451EQy(C2285461EQz c2285461EQz, Class<?> cls) throws SecurityException {
        long jLIZIZ;
        LinkedList linkedList = new LinkedList();
        long j = 0;
        for (Field field : cls.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers())) {
                Class<?> type = field.getType();
                if (type.isPrimitive()) {
                    jLIZIZ = C2285461EQz.LIZIZ(type);
                } else {
                    field.setAccessible(true);
                    linkedList.add(field);
                    jLIZIZ = c2285461EQz.LIZLLL;
                }
                j += jLIZIZ;
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && superclass != Object.class) {
            C2285451EQy c2285451EQy = (C2285451EQy) ((IdentityHashMap) c2285461EQz.LJFF).get(superclass);
            if (c2285451EQy == null) {
                c2285451EQy = new C2285451EQy(c2285461EQz, superclass);
                ((IdentityHashMap) c2285461EQz.LJFF).put(superclass, c2285451EQy);
            }
            long j2 = c2285451EQy.LIZIZ;
            long j3 = c2285461EQz.LJ;
            j += (((j2 + j3) - 1) / j3) * j3;
            linkedList.addAll(Arrays.asList(c2285451EQy.LIZJ));
        }
        this.LIZIZ = j;
        long j4 = c2285461EQz.LIZJ;
        this.LIZ = ((((c2285461EQz.LIZIZ + j) + j4) - 1) / j4) * j4;
        this.LIZJ = (Field[]) linkedList.toArray(new Field[linkedList.size()]);
    }
}
