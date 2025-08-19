package X;

/* renamed from: X.18CV, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18CV implements C18CZ {
    public static final C18CV LIZIZ = new C18CV();
    public final /* synthetic */ C18CZ LIZ;

    @Override // X.C18CZ
    public final void start() {
        this.LIZ.start();
    }

    @Override // X.C18CZ
    public final void stop() {
        this.LIZ.stop();
    }

    public C18CV() {
        C18CZ c18cs;
        if (C18CW.LIZ.getValue().LIZJ()) {
            c18cs = new C18CS();
        } else {
            c18cs = new C18CZ() { // from class: X.18Ca
                @Override // X.C18CZ
                public final void start() {
                }

                @Override // X.C18CZ
                public final void stop() {
                }
            };
        }
        this.LIZ = c18cs;
    }
}
