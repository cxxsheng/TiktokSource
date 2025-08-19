package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;

/* renamed from: X.06my, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1752906my {
    public static int LIZIZ(Context context) {
        if (context == null) {
            return 0;
        }
        int screenWidth = UIUtils.getScreenWidth(context);
        int screenHeight = UIUtils.getScreenHeight(context);
        if (screenHeight >= screenWidth) {
            return screenHeight;
        }
        return screenWidth;
    }

    public static int LIZJ(Context context) {
        if (context == null) {
            return 0;
        }
        int screenWidth = UIUtils.getScreenWidth(context);
        int screenHeight = UIUtils.getScreenHeight(context);
        if (screenHeight <= screenWidth) {
            return screenHeight;
        }
        return screenWidth;
    }

    public static float LIZ(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static int LIZLLL(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
