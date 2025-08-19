package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ELh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283981ELh {
    public static void LIZ(String value) {
        String str;
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(value, "button")) {
            str = "click";
        } else if (Intrinsics.areEqual(value, "draw")) {
            str = "pull";
        } else {
            str = "";
        }
        C2284231EMg.LJIILJJIL = str;
    }
}
