package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02AD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AD {
    public static final int LIZ(String str, String other) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"\\."}, false, 0, 6, (Object) null).toArray(new String[0]);
        String[] strArr2 = (String[]) StringsKt__StringsKt.split$default((CharSequence) other, new String[]{"\\."}, false, 0, 6, (Object) null).toArray(new String[0]);
        int iMin = Math.min(strArr.length, strArr2.length);
        int iCompareTo = 0;
        for (int i = 0; i < iMin; i++) {
            String str2 = strArr[i];
            String str3 = strArr2[i];
            int length = str2.length() - str3.length();
            if (length == 0) {
                iCompareTo = str2.compareTo(str3);
            } else {
                return length;
            }
        }
        if (iCompareTo == 0) {
            return strArr.length - strArr2.length;
        }
        return iCompareTo;
    }
}
