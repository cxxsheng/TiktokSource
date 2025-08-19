package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0z2J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884720z2J {
    public static final InterfaceC1886640z5P LIZJ(C1886380z4z c1886380z4z) {
        C1886280z4p c1886280z4p;
        Intrinsics.checkNotNullParameter(c1886380z4z, "<this>");
        if (!(c1886380z4z instanceof C1886280z4p) || (c1886280z4p = (C1886280z4p) c1886380z4z) == null) {
            return null;
        }
        return c1886280z4p.LJIIJ();
    }

    public static final int LIZ(String str, boolean z, String[] strArr) {
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            String str2 = strArr[i];
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0) {
                if (z) {
                    iIndexOf$default += str2.length();
                }
                if (iIndexOf$default >= 0) {
                    return iIndexOf$default;
                }
            } else {
                i++;
            }
        }
        return -1;
    }

    public static final String LIZIZ(String str, String[] strArr, boolean z, String[] strArr2) {
        int iLIZ;
        int iLIZ2;
        if (str == null) {
            return null;
        }
        int i = 0;
        if (strArr.length == 0) {
            iLIZ = 0;
        } else {
            iLIZ = LIZ(str, true, strArr);
        }
        if (strArr2.length == 0) {
            iLIZ2 = str.length();
        } else {
            iLIZ2 = LIZ(str, false, strArr2);
        }
        if (iLIZ >= 0 || !z) {
            i = iLIZ;
        }
        if (iLIZ2 < 0) {
            iLIZ2 = str.length();
        }
        if (i < 0 || iLIZ2 < 0 || i >= iLIZ2) {
            return null;
        }
        String strSubstring = str.substring(i, iLIZ2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
