package X;

import android.content.Context;
import android.os.Vibrator;

/* renamed from: X.18fw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21386118fw {
    public static Vibrator LIZ;

    public static Vibrator LIZ(Context context) {
        if (LIZ == null) {
            synchronized (C21386118fw.class) {
                if (LIZ == null) {
                    LIZ = (Vibrator) context.getSystemService("vibrator");
                }
            }
        }
        return LIZ;
    }
}
