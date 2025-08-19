package X;

/* renamed from: X.0z8G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888410z8G {
    public static int LIZ(Object obj, Object obj2) {
        int iHashCode;
        int iHashCode2 = 0;
        if (obj == null) {
            iHashCode = 0;
        } else {
            iHashCode = obj.hashCode();
        }
        if (obj2 != null) {
            iHashCode2 = obj2.hashCode();
        }
        return ((iHashCode + 31) * 31) + iHashCode2;
    }
}
