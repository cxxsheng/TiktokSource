package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0qWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557630qWk {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt__StringsJVMKt.startsWith$default(lowerCase, "tel:", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(lowerCase, "sms:", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(lowerCase, "mailto:", false, 2, null)) {
            return true;
        }
        return false;
    }
}
