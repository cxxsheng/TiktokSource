package X;

/* renamed from: X.15Ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20524415Ct implements InterfaceC2294981ElZ<Integer> {
    public final int LIZ;
    public final int LIZIZ;

    @Override // X.InterfaceC2294981ElZ
    public final int LIZ() {
        return (this.LIZIZ - this.LIZ) + 1;
    }

    @Override // X.InterfaceC2294981ElZ
    public final Integer getItem(int i) {
        if (i >= 0 && i < LIZ()) {
            return Integer.valueOf(this.LIZ + i);
        }
        return 0;
    }

    public C20524415Ct(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
