package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0WAJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WAJ {
    public boolean LIZ;
    public C0WAK LIZIZ;

    public static void LIZ() {
    }

    public final <T> T LIZIZ(Class<T> cls) {
        C0WAK c0wak = this.LIZIZ;
        if (c0wak != null) {
            return (T) c0wak.LIZ(cls);
        }
        C0WAH c0wah = C0WAI.LIZ;
        c0wah.getClass();
        String name = cls.getName();
        T t2 = (T) ((ConcurrentHashMap) c0wah.LIZ).get(name);
        if (t2 == null && !c0wah.LIZIZ.contains(name)) {
            c0wah.LIZIZ.add(cls.getName());
            return null;
        }
        return t2;
    }
}
