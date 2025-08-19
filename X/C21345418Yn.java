package X;

/* renamed from: X.18Yn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21345418Yn {
    public static final /* synthetic */ int LIZ = 0;

    static {
        "0123456789ABCDEF".toCharArray();
    }

    public static int LIZ(long j, long j2) {
        int i;
        if (j2 > 0) {
            i = (int) (((j * 1.0d) / j2) * 100.0d);
        } else {
            i = 0;
        }
        return Math.min(Math.max(0, i), 100);
    }
}
