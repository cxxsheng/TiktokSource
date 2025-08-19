package X;

/* renamed from: X.1G92, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G92 implements C1G95 {
    public static volatile C1G92 a;

    public static C1G95 LIZIZ() {
        if (a == null) {
            synchronized (C1G92.class) {
                if (a == null) {
                    a = new C1G92();
                }
            }
        }
        return a;
    }
}
