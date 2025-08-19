package X;

/* renamed from: X.1Apv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195761Apv {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(Long l, boolean z) {
        if (l != null) {
            if (l.longValue() == 0 && z) {
                return 1;
            }
            if (l.longValue() == 0 && !z) {
                return 2;
            }
            if (l.longValue() == 5 && !z) {
                return 3;
            }
            return 0;
        }
        return 0;
    }
}
