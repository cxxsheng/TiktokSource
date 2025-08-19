package X;

import android.content.Context;
import android.util.DisplayMetrics;

/* renamed from: X.0ysC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878450ysC {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    public static float LIZ(Context context, float f) {
        if (context != null) {
            return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
        }
        return 0.0f;
    }

    public static int LIZJ(Context context, float f) {
        if (context != null) {
            return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
        }
        return 0;
    }
}
