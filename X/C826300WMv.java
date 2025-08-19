package X;

import android.app.Dialog;
import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0WMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826300WMv {
    public static Dialog LIZ;
    public static ImageView LIZIZ;

    public static void LIZ() {
        LIZIZ = null;
        Dialog dialog = LIZ;
        if (dialog != null && dialog.isShowing()) {
            try {
                dialog.dismiss();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sec2.cap6.cap7", "disloa", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        LIZ = null;
    }
}
