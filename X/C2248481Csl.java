package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Csl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248481Csl {
    public static boolean LIZ(String permissionKey) {
        Intrinsics.checkNotNullParameter(permissionKey, "permissionKey");
        if (!Intrinsics.areEqual(permissionKey, "friends") && !Intrinsics.areEqual(permissionKey, "closeFriends") && !Intrinsics.areEqual(permissionKey, "dontShare") && !Intrinsics.areEqual(permissionKey, "mate") && !Intrinsics.areEqual(permissionKey, "matedontShare")) {
            return false;
        }
        return true;
    }
}
