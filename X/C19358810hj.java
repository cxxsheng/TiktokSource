package X;

/* renamed from: X.10hj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19358810hj {
    public final C19358710hi LIZ = new C19358710hi();

    public final C19358710hi LIZ() {
        C19358710hi c19358710hi = this.LIZ;
        if (c19358710hi.LIZJ != -1) {
            return c19358710hi;
        }
        "You must set an action.".toString();
        throw new IllegalStateException("You must set an action.");
    }

    public final void LIZIZ(String str) {
        C19358710hi c19358710hi = this.LIZ;
        if (str == null) {
            str = "";
        }
        c19358710hi.LIZIZ = str;
    }

    public final void LIZJ(String str) {
        C19358710hi c19358710hi = this.LIZ;
        if (str == null) {
            str = "";
        }
        c19358710hi.LIZ = str;
    }
}
