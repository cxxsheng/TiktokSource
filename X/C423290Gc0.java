package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gc0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423290Gc0 {
    @JvmStatic
    public static C429090GlM LIZIZ(int i, boolean z) {
        return new C429090GlM(i, null, null, z, 0, null, 48);
    }

    @JvmStatic
    public static C429090GlM LIZ(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        return new C429090GlM(i, null, errorMsg, true, 0, null, 16);
    }
}
