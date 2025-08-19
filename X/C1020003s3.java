package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03s3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1020003s3 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str, String str2) {
        if (LIZIZ(str) && LIZIZ(str2)) {
            return true;
        }
        return Intrinsics.areEqual(str, str2);
    }
}
