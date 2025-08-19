package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y9H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850600y9H {
    public static boolean LIZ(String str) {
        if (!Intrinsics.areEqual(str, "co_play_watch_host") && !Intrinsics.areEqual(str, "co_play_watch_guest")) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(String str) {
        if (LIZ(str) || Intrinsics.areEqual(str, "lianmai") || Intrinsics.areEqual(str, "live")) {
            return true;
        }
        return false;
    }
}
