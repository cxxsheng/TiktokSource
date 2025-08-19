package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.0HJ2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJ2 {
    public static String LIZ(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return "is automotive device";
        }
        if (context.getPackageManager().hasSystemFeature("android.software.leanback")) {
            return "is leanback device";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "is watch device";
        }
        return ProfileManager.VERSION;
    }
}
