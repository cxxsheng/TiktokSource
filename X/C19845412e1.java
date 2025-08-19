package X;

/* renamed from: X.12e1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19845412e1 implements C04T1 {
    public C19846812eF LIZ;

    @Override // X.C04T1
    public final <T> T LIZ(Class<T> cls) {
        if (C19845312e0.LIZIZ == null) {
            synchronized (C19845312e0.class) {
                if (C19845312e0.LIZIZ == null) {
                    C19845312e0.LIZIZ = new C19845312e0();
                }
            }
        }
        return (T) C19845312e0.LIZIZ.LIZ(cls, false);
    }

    public final <T> void LIZIZ(Class<T> cls, InterfaceC19845812e5<T> interfaceC19845812e5) {
        this.LIZ.LIZ.LIZJ(cls, interfaceC19845812e5);
    }
}
