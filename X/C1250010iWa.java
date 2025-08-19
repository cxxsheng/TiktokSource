package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250010iWa {
    @JvmStatic
    public static final boolean LIZ(C1250020iWb c1250020iWb) {
        String str;
        String str2 = null;
        if (c1250020iWb != null) {
            str = c1250020iWb.LIZIZ;
            str2 = c1250020iWb.LIZJ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "application") && Intrinsics.areEqual(str2, "json")) {
            return true;
        }
        return false;
    }
}
