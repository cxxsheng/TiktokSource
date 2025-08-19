package X;

import android.os.Build;
import android.text.TextUtils;

/* renamed from: X.0il8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259030il8 {
    public static boolean LIZ() {
        if (!TextUtils.equals(Build.MANUFACTURER.toLowerCase(), "genymotion") && !TextUtils.equals(Build.MODEL.toLowerCase(), "virtual machine") && !Build.DEVICE.contains("generic_")) {
            return true;
        }
        return false;
    }
}
