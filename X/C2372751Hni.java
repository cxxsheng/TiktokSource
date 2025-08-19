package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1Hni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372751Hni<T> {
    public static final C2372751Hni<Boolean> LIZLLL;
    public static final C2372751Hni<Void> LJ;
    public static final Map<Class<?>, C2372751Hni<?>> LJFF;
    public final String LIZ;
    public final C2372761Hnj LIZIZ;
    public final C2372771Hnk LIZJ;

    public final String toString() {
        return this.LIZ;
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    static {
        C2372751Hni<Boolean> c2372751Hni = new C2372751Hni<>(C2372761Hnj.g);
        LIZLLL = c2372751Hni;
        C2372751Hni c2372751Hni2 = new C2372751Hni(C2372761Hnj.h);
        C2372751Hni c2372751Hni3 = new C2372751Hni(C2372761Hnj.i);
        C2372751Hni c2372751Hni4 = new C2372751Hni(C2372761Hnj.j);
        C2372751Hni c2372751Hni5 = new C2372751Hni(C2372761Hnj.k);
        C2372751Hni c2372751Hni6 = new C2372751Hni(C2372761Hnj.l);
        C2372751Hni c2372751Hni7 = new C2372751Hni(C2372761Hnj.f4999m);
        C2372751Hni c2372751Hni8 = new C2372751Hni(C2372761Hnj.n);
        C2372751Hni<Void> c2372751Hni9 = new C2372751Hni<>(C2372761Hnj.o);
        LJ = c2372751Hni9;
        new C2372751Hni(C2372761Hnj.v);
        new C2372751Hni(C2372761Hnj.w);
        HashMap map = new HashMap();
        LJFF = map;
        map.put(Boolean.TYPE, c2372751Hni);
        map.put(Byte.TYPE, c2372751Hni2);
        map.put(Character.TYPE, c2372751Hni3);
        map.put(Double.TYPE, c2372751Hni4);
        map.put(Float.TYPE, c2372751Hni5);
        map.put(Integer.TYPE, c2372751Hni6);
        map.put(Long.TYPE, c2372751Hni7);
        map.put(Short.TYPE, c2372751Hni8);
        map.put(Void.TYPE, c2372751Hni9);
    }

    public C2372751Hni(C2372761Hnj c2372761Hnj) {
        this(c2372761Hnj.a, c2372761Hnj);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C2372751Hni) && ((C2372751Hni) obj).LIZ.equals(this.LIZ)) {
            return true;
        }
        return false;
    }

    public static <T> C2372751Hni<T> LIZ(Class<T> cls) {
        C2372761Hnj c2372761HnjLJ;
        if (cls.isPrimitive()) {
            return (C2372751Hni) ((HashMap) LJFF).get(cls);
        }
        String strReplace = cls.getName().replace('.', '/');
        if (!cls.isArray()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('L');
            sb.append(strReplace);
            sb.append(';');
            strReplace = StringBuilderCache.release(sb);
        }
        try {
            if (strReplace.equals("V")) {
                c2372761HnjLJ = C2372761Hnj.o;
            } else {
                c2372761HnjLJ = C2372761Hnj.LJ(strReplace);
            }
            return new C2372751Hni<>(strReplace, c2372761HnjLJ);
        } catch (NullPointerException unused) {
            throw new NullPointerException("descriptor == null");
        }
    }

    public C2372751Hni(String str, C2372761Hnj c2372761Hnj) {
        if (str != null && c2372761Hnj != null) {
            this.LIZ = str;
            this.LIZIZ = c2372761Hnj;
            C2372771Hnk c2372771Hnk = new C2372771Hnk(c2372761Hnj);
            C2372771Hnk c2372771Hnk2 = (C2372771Hnk) ((ConcurrentHashMap) C2372771Hnk.c).putIfAbsent(c2372761Hnj, c2372771Hnk);
            this.LIZJ = c2372771Hnk2 != null ? c2372771Hnk2 : c2372771Hnk;
            return;
        }
        throw null;
    }
}
