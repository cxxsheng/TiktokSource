package X;

import android.content.Context;

/* renamed from: X.0seC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1639130seC {
    public static boolean LIZ(Context context) {
        if (context == null) {
            return false;
        }
        if (!context.getResources().getConfiguration().locale.getLanguage().equals("ar") && context.getResources().getConfiguration().getLayoutDirection() != 1) {
            return false;
        }
        return true;
    }
}
