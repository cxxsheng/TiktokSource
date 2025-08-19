package X;

import O.O;

/* renamed from: X.0jF0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1277550jF0 {
    public static /* synthetic */ int LIZ(int i, String str) throws NumberFormatException {
        if (str.length() > 1 && str.charAt(0) == '+') {
            str = str.substring(1);
        }
        long j = Long.parseLong(str, i);
        if ((4294967295L & j) == j) {
            return (int) j;
        }
        throw new NumberFormatException(O.C("Input ", str, " in base ", Integer.valueOf(i), " is not in the range of an unsigned integer"));
    }
}
