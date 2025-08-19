package X;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304050jvk {
    public static boolean LIZ;
    public static Pair<String, String> LIZIZ;
    public static boolean LIZJ = true;
    public static boolean LIZLLL;

    public static boolean LIZ() {
        if (LIZJ) {
            return true;
        }
        LIZJ = true;
        return false;
    }

    public static void LIZIZ(String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LIZ = true;
        LIZIZ = new Pair<>(enterFrom, enterMethod);
    }
}
