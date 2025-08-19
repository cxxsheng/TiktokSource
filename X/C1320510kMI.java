package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kMI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320510kMI {
    public static boolean LIZ(String str, String str2) {
        if ((!Intrinsics.areEqual(str, "hot") && !Intrinsics.areEqual(str, "local")) || str2 == null || !StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "spot", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }
}
