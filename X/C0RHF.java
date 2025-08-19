package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RHF, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RHF {
    public static boolean LIZ(String str) {
        if (!Intrinsics.areEqual(str, "sticker_category:favorite") && !Intrinsics.areEqual(str, "sticker_category:search") && !Intrinsics.areEqual(str, "sticker_category:viewed") && !Intrinsics.areEqual(str, "diy")) {
            return false;
        }
        return true;
    }
}
