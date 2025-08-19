package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0WbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830670WbW {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Long l) {
        long jLongValue = 0;
        if (l != null && l.longValue() >= 0) {
            jLongValue = l.longValue();
            if (jLongValue > 990000) {
                return "99万+";
            }
        }
        String strLIZ = C1HGI.LIZ(jLongValue);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getDisplayCount(...)");
        return StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
    }
}
