package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330360CqV {
    public static int LIZ;

    public static float LIZ(int i, int i2) {
        if (i == 1) {
            return 0.618f;
        }
        if (i == 2) {
            return 0.461f;
        }
        if (i != 3) {
            return 1.0f;
        }
        return i2 != 0 ? 0.301f : 0.618f;
    }

    public static int LIZIZ(boolean z, float f, Context context) {
        float fLIZIZ;
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ == 0) {
            LIZ = UIUtils.getScreenWidth(context);
        }
        if (z) {
            fLIZIZ = (LIZ * f) + C357840Dtj.LIZIZ(48);
            iLIZIZ = C357840Dtj.LIZIZ(44);
        } else {
            fLIZIZ = (LIZ * f) + C357840Dtj.LIZIZ(12);
            iLIZIZ = C357840Dtj.LIZIZ(12);
        }
        return (int) (fLIZIZ + iLIZIZ);
    }
}
