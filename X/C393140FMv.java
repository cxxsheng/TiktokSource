package X;

/* renamed from: X.0FMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393140FMv {
    public static final /* synthetic */ int LIZIZ = 0;
    public final int LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public final String toString() {
        int i = this.LIZ;
        if (i == 1) {
            return "Touch";
        }
        if (i == 2) {
            return "Keyboard";
        }
        return "Error";
    }

    public final boolean equals(Object obj) {
        int i = this.LIZ;
        if (!(obj instanceof C393140FMv) || i != ((C393140FMv) obj).LIZ) {
            return false;
        }
        return true;
    }
}
