package androidx.core.view;

import X.C0WX8;
import X.C0WX9;
import android.os.Build;
import android.view.View;
import android.view.Window;

/* loaded from: classes14.dex */
public final class WindowCompat {
    public static WindowInsetsControllerCompat getInsetsController(Window window, View view) {
        return new WindowInsetsControllerCompat(window, view);
    }

    public static void setDecorFitsSystemWindows(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 30) {
            C0WX9.LIZ(window, z);
        } else {
            C0WX8.LIZ(window, z);
        }
    }
}
