package X;

import android.content.Context;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1419670mwE {
    public static final /* synthetic */ int LIZ = 0;

    public static Context LIZ() {
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        return contextLJI;
    }

    public static String LIZIZ(int i, Object... formatArgs) {
        boolean z;
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        if (formatArgs.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String strLJJIII = C1621630sBy.LJJIII(i);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            return strLJJIII;
        }
        String strLJJIIJ = C1621630sBy.LJJIIJ(i, Arrays.copyOf(formatArgs, formatArgs.length));
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        return strLJJIIJ;
    }
}
