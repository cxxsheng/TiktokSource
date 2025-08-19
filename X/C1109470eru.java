package X;

import android.app.Activity;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.im.NotificationManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109470eru {
    public static final boolean LIZ(Activity activity) {
        if (!NotificationManager.LIZ().LJJJ(activity, Boolean.FALSE) && !NotificationManager.LIZ().LJJIIJZLJL()) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        try {
            if (bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.ut.ext49.uie", "safrec14", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "Streak safeRecycle");
        }
    }
}
