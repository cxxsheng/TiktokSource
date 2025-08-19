package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1353070lCo {
    public static boolean LIZ;

    public static boolean LIZ(String str, String str2) {
        if (!LIZ || str == null || StringsKt__StringsKt.isBlank(str) || str2 == null || StringsKt__StringsKt.isBlank(str2) || !Intrinsics.areEqual(str, (Object) null) || !Intrinsics.areEqual((Object) null, str2)) {
            return false;
        }
        return true;
    }
}
