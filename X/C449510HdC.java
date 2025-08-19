package X;

/* renamed from: X.0HdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449510HdC {
    public static volatile C449510HdC LIZJ;
    public volatile C449520HdD LIZ;
    public volatile C0HIJ LIZIZ;

    public static C449510HdC LIZ() {
        if (LIZJ == null) {
            synchronized (C449510HdC.class) {
                if (LIZJ == null) {
                    LIZJ = new C449510HdC();
                }
            }
        }
        return LIZJ;
    }

    public final InterfaceC449540HdF LIZIZ() {
        if (this.LIZ == null) {
            synchronized (this) {
                if (this.LIZ == null) {
                    this.LIZ = new C449520HdD();
                }
            }
        }
        return this.LIZ;
    }
}
