package X;

import android.view.View;
import com.bytedance.android.chunkstreamprediction.InterruptibleDrawingViewHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0h2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1192970h2a {
    public static void LIZ(View view, Runnable runnable) {
        LIZIZ(view, runnable, "", Boolean.FALSE);
    }

    public static void LIZIZ(View view, Runnable runnable, String str, Boolean bool) {
        if (bool.booleanValue()) {
            runnable = new InterruptibleDrawingViewHelper.DefaultMobRunnable(str, runnable);
        }
        try {
            InterruptibleDrawingViewHelper.LIZIZ(view, runnable);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.chu.sea211", "ms", "java/lang/ClassCastException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null && message.contains(InterfaceC1193000h2d.class.getSimpleName())) {
                Object tag = view.getTag(R.id.mf4);
                if (!(tag instanceof InterfaceC1193000h2d)) {
                    EnsureManager.ensureNotReachHere(e, "Tag of id [item_view_with_interruptible_drawing_view], value is " + tag);
                    return;
                }
                throw new RuntimeException(e);
            }
            throw new RuntimeException(e);
        }
    }
}
