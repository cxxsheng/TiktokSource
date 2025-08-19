package X;

/* renamed from: X.0vPO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745270vPO {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        if (i == 1) {
            return "private";
        }
        if (i != 2) {
            return null;
        }
        return "group";
    }

    public static String LIZIZ(int i, long j, boolean z) {
        return i == 3 ? "multi" : i == 2 ? j == 0 ? "exchange" : "reply" : !z ? "exchange" : "reply";
    }
}
