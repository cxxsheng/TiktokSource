package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EI9, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EI9 {
    public static C1EIA LIZ;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1EIA c1eia = LIZ;
        if (c1eia != null) {
            c1eia.d(tag, msg);
        }
    }

    public static void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1EIA c1eia = LIZ;
        if (c1eia != null) {
            c1eia.i(tag, msg);
        }
    }

    public static void LIZIZ(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1EIA c1eia = LIZ;
        if (c1eia != null) {
            c1eia.e(tag, msg, th);
        }
    }
}
