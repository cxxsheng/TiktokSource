package X;

/* renamed from: X.0rdm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600430rdm implements InterfaceC775090ULw {
    public final Float a;
    public final Integer b;
    public final Boolean c;
    public final Integer d;
    public final int e;

    public C1600430rdm() {
        this(null, null, null, null, 0, 31);
    }

    public C1600430rdm(Float f, Integer num, Boolean bool, Integer num2, int i, int i2) {
        f = (i2 & 1) != 0 ? Float.valueOf(1.0f) : f;
        num = (i2 & 2) != 0 ? 0 : num;
        bool = (i2 & 4) != 0 ? Boolean.FALSE : bool;
        num2 = (i2 & 8) != 0 ? -1 : num2;
        i = (i2 & 16) != 0 ? 0 : i;
        this.a = f;
        this.b = num;
        this.c = bool;
        this.d = num2;
        this.e = i;
    }
}
