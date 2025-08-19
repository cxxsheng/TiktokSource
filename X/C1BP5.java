package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1BP5, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BP5 {
    public static final /* synthetic */ C1BP5 LIZ = new C1BP5();

    public static boolean LIZJ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return StringsKt__StringsJVMKt.startsWith$default(reason, "account_change_", false, 2, null);
    }

    public static boolean LIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!Intrinsics.areEqual(reason, "edit_sync") && !Intrinsics.areEqual(reason, "from_business") && !Intrinsics.areEqual(reason, "net_resume")) {
            return true;
        }
        return false;
    }

    public static String LIZIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (LIZJ(reason)) {
            return "account_change";
        }
        if (Intrinsics.areEqual(reason, "edit_sync")) {
            return "edit";
        }
        if (Intrinsics.areEqual(reason, "from_business")) {
            return "from_business";
        }
        if (!Intrinsics.areEqual(reason, "sync_local_data") && !Intrinsics.areEqual(reason, "mpf_create")) {
            return reason;
        }
        return "cold_launch";
    }
}
