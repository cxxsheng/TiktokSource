package X;

import android.app.Dialog;
import java.lang.ref.WeakReference;

/* renamed from: X.04px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1261804px {
    public static WeakReference<Dialog> LIZ;
    public static boolean LIZIZ;

    public static void LIZ() {
        Dialog dialog;
        WeakReference<Dialog> weakReference = LIZ;
        if (weakReference != null && (dialog = weakReference.get()) != null) {
            dialog.dismiss();
        }
    }
}
