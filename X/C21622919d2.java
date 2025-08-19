package X;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.bytedance.commerce.base.context.ApplicationUtil;

/* renamed from: X.19d2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21622919d2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context) {
        Vibrator vibrator;
        if (context != null) {
            Object systemService = ApplicationUtil.INSTANCE.getApplication().getSystemService("vibrator");
            if (systemService instanceof Vibrator) {
                vibrator = (Vibrator) systemService;
            } else {
                vibrator = null;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                if (vibrator != null) {
                    vibrator.vibrate(VibrationEffect.createOneShot(20L, -1));
                }
            } else {
                if (vibrator == null) {
                    return;
                }
                vibrator.vibrate(30L);
            }
        }
    }
}
