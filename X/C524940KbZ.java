package X;

import android.content.Context;
import android.os.Build;

/* renamed from: X.0KbZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524940KbZ {
    public static final boolean LIZ(Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            C0KSG.LIZ.getClass();
            if (!C0KSG.LIZ(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                return false;
            }
            return true;
        }
        return true;
    }
}
