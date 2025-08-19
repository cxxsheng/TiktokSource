package X;

import android.content.Context;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669160tQd {
    public static boolean LIZIZ() {
        return C19591011e5.LIZLLL(C840820Wrt.LIZJ());
    }

    public static boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 28) {
            return C19591011e5.LJII(context, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
        }
        return C19591011e5.LJI(context);
    }
}
