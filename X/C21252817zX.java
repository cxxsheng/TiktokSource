package X;

/* renamed from: X.17zX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21252817zX {
    public static final int LIZ(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }
}
