package X;

/* renamed from: X.0FHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391680FHf {
    public final C0EV9<Object> LIZ;
    public final C391680FHf LIZIZ;
    public final Object LIZJ;

    public final boolean LIZ() {
        if (this.LIZ.getValue() == this.LIZJ) {
            C391680FHf c391680FHf = this.LIZIZ;
            if (c391680FHf != null && c391680FHf.LIZ()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public C391680FHf(C0EV9<? extends Object> c0ev9, C391680FHf c391680FHf) {
        this.LIZ = c0ev9;
        this.LIZIZ = c391680FHf;
        this.LIZJ = c0ev9.getValue();
    }
}
