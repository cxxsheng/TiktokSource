package X;

import android.app.Activity;

/* renamed from: X.0ZPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903420ZPl {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Activity activity) {
        if (activity != null) {
            int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            if (rotation == 1 || rotation == 3) {
                return true;
            }
            return false;
        }
        return false;
    }
}
