package X;

import android.app.Dialog;
import java.lang.ref.WeakReference;

/* renamed from: X.0HFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442220HFp {
    public static WeakReference<Dialog> LIZ;

    public static boolean LIZ() {
        Dialog dialog;
        WeakReference<Dialog> weakReference = LIZ;
        if (weakReference != null && (dialog = weakReference.get()) != null && dialog.isShowing()) {
            return true;
        }
        return false;
    }
}
