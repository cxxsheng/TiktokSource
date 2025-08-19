package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0akE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950950akE {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        if (i == 0) {
            return String.valueOf(i);
        }
        String strLIZIZ = C952260amL.LIZIZ("%.2f", Float.valueOf(i / 100.0f));
        Intrinsics.checkNotNull(strLIZIZ);
        return strLIZIZ;
    }
}
