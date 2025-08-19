package X;

import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Ett, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2300141Ett {
    public boolean LIZ;
    public boolean LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(org.commonmark.node.Node r10) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2300141Ett.LIZIZ(org.commonmark.node.Node):void");
    }

    public static boolean LIZ(StringBuilder sb, int i) {
        if (i >= sb.length() || i < 0) {
            return false;
        }
        for (int i2 = 0; Character.isDigit(sb.charAt(i2)); i2++) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZJ(StringBuilder sb, char c) {
        int iIndexOf$default;
        if (sb.length() == 0 || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) sb, c, 0, false, 6, (Object) null)) < 0) {
            return false;
        }
        int i = iIndexOf$default + 1;
        while (i < sb.length() && i < iIndexOf$default + 3 && sb.charAt(i) == c) {
            i++;
        }
        sb.delete(iIndexOf$default, i);
        return true;
    }
}
