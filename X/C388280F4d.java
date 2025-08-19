package X;

/* renamed from: X.0F4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388280F4d extends AbstractC372100Ebd {
    public InterfaceC388290F4e<?> LIZ;

    public C388280F4d(InterfaceC388290F4e<?> interfaceC388290F4e) {
        this.LIZ = interfaceC388290F4e;
    }

    @Override // X.AbstractC372100Ebd
    public final boolean LIZ(AbstractC372080Ebb<?> abstractC372080Ebb) {
        if (abstractC372080Ebb == this.LIZ.getKey()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC372100Ebd
    public final Object LIZIZ(C372070Eba c372070Eba) {
        if (c372070Eba == this.LIZ.getKey()) {
            return this.LIZ.getValue();
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }
}
