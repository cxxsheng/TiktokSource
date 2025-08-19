package X;

/* renamed from: X.0FD4, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FD4 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final int LIZ;

    public static String LIZ(int i) {
        return i == 0 ? "Normal" : i == 1 ? "Italic" : "Invalid";
    }

    public final int hashCode() {
        return this.LIZ;
    }

    public final String toString() {
        return LIZ(this.LIZ);
    }

    public final boolean equals(Object obj) {
        int i = this.LIZ;
        if (!(obj instanceof C0FD4) || i != ((C0FD4) obj).LIZ) {
            return false;
        }
        return true;
    }
}
