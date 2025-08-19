package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtBottomDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287570B8u {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(DmtBottomDialog dmtBottomDialog) {
        Activity activity;
        if (dmtBottomDialog == null || !dmtBottomDialog.isShowing()) {
            return;
        }
        Context context = dmtBottomDialog.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.content.ContextWrapper");
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        if ((baseContext instanceof Activity) && (activity = (Activity) baseContext) != null && !activity.isDestroyed() && !activity.isFinishing()) {
            try {
                dmtBottomDialog.dismiss();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.dm.ui.ut.uik1", "dismiss$awemeuikit_release", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
