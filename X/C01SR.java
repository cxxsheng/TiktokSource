package X;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01SR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01SR {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(String str) throws NumberFormatException {
        int iIndexOf$default;
        if (str != null && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "x", 0, false, 6, (Object) null)) > 0) {
            Intrinsics.checkNotNull(str);
            String strSubstring = str.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int i = Integer.parseInt(strSubstring);
            String strSubstring2 = str.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return new Pair(Integer.valueOf(i), Integer.valueOf(Integer.parseInt(strSubstring2)));
        }
        return null;
    }
}
