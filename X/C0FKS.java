package X;

/* renamed from: X.0FKS, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FKS implements InterfaceC371500Eaf {
    public static final C0FKS LIZ = new C0FKS();
    public static Boolean LIZIZ;

    @Override // X.InterfaceC371500Eaf
    public final boolean LIZ() {
        Boolean bool = LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        "canFocus is read before it is written".toString();
        throw new IllegalStateException("canFocus is read before it is written");
    }

    @Override // X.InterfaceC371500Eaf
    public final void LIZIZ(boolean z) {
        LIZIZ = Boolean.valueOf(z);
    }
}
