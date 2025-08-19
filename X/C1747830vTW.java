package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vTW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747830vTW {
    public static final String LIZIZ(C15NB c15nb) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(c15nb, "<this>");
        C1747820vTV c1747820vTV = c15nb.i;
        if (c1747820vTV == null || (strLIZ = c1747820vTV.LIZ()) == null || strLIZ.length() <= 0 || Intrinsics.areEqual(strLIZ, "0")) {
            return null;
        }
        return strLIZ;
    }

    public static final String LIZ(C15NB c15nb) {
        C1747810vTU c1747810vTU;
        Intrinsics.checkNotNullParameter(c15nb, "<this>");
        C1747820vTV c1747820vTV = c15nb.i;
        if (c1747820vTV != null && (c1747810vTU = c1747820vTV.LIZ) != null) {
            String strLIZIZ = c1747810vTU.LIZIZ();
            String strLIZJ = c1747810vTU.LIZJ();
            if (strLIZIZ != null && strLIZIZ.length() != 0 && strLIZJ != null && strLIZJ.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZIZ);
                sb.append(':');
                sb.append(strLIZJ);
                return StringBuilderCache.release(sb);
            }
        }
        return null;
    }
}
