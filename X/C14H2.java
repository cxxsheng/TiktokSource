package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14H2, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14H2 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str, String s2) {
        Intrinsics.checkNotNullParameter(s2, "s2");
        if (!LIZIZ(str) || !LIZIZ(s2)) {
            if (str != null && Intrinsics.areEqual(str, s2)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
