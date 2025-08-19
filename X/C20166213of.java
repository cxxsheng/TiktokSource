package X;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;

/* renamed from: X.13of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20166213of {
    public static String LIZ(Context context) {
        return context.getAttributionTag();
    }

    public static Display LIZIZ(Context context) {
        try {
            return context.getDisplay();
        } catch (UnsupportedOperationException unused) {
            return ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0);
        }
    }
}
