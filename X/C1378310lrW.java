package X;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378310lrW {
    @JvmStatic
    public static int LIZ(int i, boolean z, boolean z2) {
        float f;
        if (z2) {
            return C0WQY.LIZ(187.0f) + i;
        }
        if (z) {
            f = 258.0f;
        } else {
            f = 224.0f;
        }
        return C0WQY.LIZ(f);
    }

    @JvmStatic
    public static int LIZIZ(Context context, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (((C706770RhA.LIZJ(context) - C0WQY.LIZ(56.0f)) - LIZ(i, z, z2)) - C706770RhA.LJFF(context)) - C706770RhA.LJIILIIL(context);
    }
}
