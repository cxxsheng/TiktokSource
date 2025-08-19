package X;

/* renamed from: X.1Fwx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327521Fwx {
    public static String LIZ(AbstractC2327671FxC abstractC2327671FxC) {
        String str = abstractC2327671FxC.LIZ;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = abstractC2327671FxC.LIZLLL().get("alt");
            if (str2 != null && str2.length() != 0) {
                return str2;
            }
            return "￼";
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }
}
