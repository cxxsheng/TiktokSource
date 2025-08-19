package X;

/* renamed from: X.16FT, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16FT {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return "like";
            }
            if (num.intValue() == 2) {
                return "like_cancel";
            }
            if (num.intValue() == 3) {
                return "dislike";
            }
            if (num.intValue() == 4) {
                return "dislike_cancel";
            }
            return "";
        }
        return "";
    }
}
