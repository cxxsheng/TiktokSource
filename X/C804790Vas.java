package X;

/* renamed from: X.0Vas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804790Vas extends AbstractC804820Vav {
    @Override // X.AbstractC804820Vav
    public final String LIZIZ() {
        return "unicom_v2";
    }

    @Override // X.AbstractC804820Vav
    public final String LIZJ() {
        return "unicom";
    }

    public C804790Vas() {
        super(-1);
    }

    @Override // X.AbstractC804820Vav
    public final String LIZ() {
        C0VY3 config;
        C0VYL c0vyl;
        InterfaceC799790VIw interfaceC799790VIwLIZ = C0VY2.LIZ(InterfaceC799770VIu.class);
        if (!(interfaceC799790VIwLIZ instanceof InterfaceC804880Vb1)) {
            interfaceC799790VIwLIZ = null;
        }
        InterfaceC804880Vb1 interfaceC804880Vb1 = (InterfaceC804880Vb1) interfaceC799790VIwLIZ;
        if (interfaceC804880Vb1 == null || (config = interfaceC804880Vb1.getConfig()) == null || (c0vyl = config.LIZLLL) == null) {
            return null;
        }
        return c0vyl.LIZ;
    }

    public C804790Vas(int i) {
        super(i);
    }
}
