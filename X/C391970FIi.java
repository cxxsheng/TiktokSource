package X;

/* renamed from: X.0FIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391970FIi {
    public static final /* synthetic */ int LIZIZ = 0;
    public final int LIZ;

    public static String LIZ(int i) {
        return i == 1 ? "Ltr" : i == 2 ? "Rtl" : i == 3 ? "Content" : i == 4 ? "ContentOrLtr" : i == 5 ? "ContentOrRtl" : i == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final int hashCode() {
        return this.LIZ;
    }

    public final String toString() {
        return LIZ(this.LIZ);
    }

    public final boolean equals(Object obj) {
        int i = this.LIZ;
        if (!(obj instanceof C391970FIi) || i != ((C391970FIi) obj).LIZ) {
            return false;
        }
        return true;
    }
}
