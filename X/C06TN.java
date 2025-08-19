package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06TN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06TN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Dialog dialog) {
        Activity activity;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        Context context = dialog.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.content.ContextWrapper");
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        if ((baseContext instanceof Activity) && (activity = (Activity) baseContext) != null && !activity.isDestroyed() && !activity.isFinishing()) {
            try {
                dialog.dismiss();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.ui.dia6", "dis", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
