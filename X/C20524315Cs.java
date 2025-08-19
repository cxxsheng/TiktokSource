package X;

/* renamed from: X.15Cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20524315Cs implements InterfaceC2294981ElZ<Integer> {
    public final int LIZ;
    public final int LIZIZ;

    @Override // X.InterfaceC2294981ElZ
    public final int LIZ() {
        return (this.LIZIZ - this.LIZ) + 1;
    }

    @Override // X.InterfaceC2294981ElZ
    public final Integer getItem(int i) {
        if (i >= 0 && i < LIZ()) {
            return Integer.valueOf((this.LIZ + i) % 24);
        }
        return 0;
    }

    public C20524315Cs(int i, int i2) {
        this.LIZ = i;
        if (i2 > i) {
            this.LIZIZ = i2;
        } else {
            this.LIZIZ = i2 + 24;
        }
    }
}
