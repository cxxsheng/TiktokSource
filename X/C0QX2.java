package X;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.port.ViewZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QX2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QX2 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context) {
        if (context == null) {
            return false;
        }
        try {
            Object systemService = context.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            boolean zIsEnabled = accessibilityManager.isEnabled();
            boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            if (!zIsEnabled || !zIsTouchExplorationEnabled) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ut.alb4", "isaccena2", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LIZIZ(TextView view, Float f) {
        Intrinsics.checkNotNullParameter(view, "view");
        float fFontScale = C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale();
        if (f != null && fFontScale > f.floatValue()) {
            fFontScale = f.floatValue();
        }
        float fViewZoomRatio = C2268221DjV.LIZ().LJJLIIIJLJLI().viewZoomRatio();
        Object tag = view.getTag(R.id.n95);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(tag, bool)) {
            return;
        }
        view.setTag(R.id.n95, bool);
        ViewZoomUtils viewZoomUtils = ViewZoomUtils.LIZ;
        ViewZoomUtils.LIZLLL(fViewZoomRatio, view);
        float textSize = view.getTextSize();
        if (textSize > 0.0f) {
            view.setTextSize(0, textSize * fFontScale);
        }
        view.requestLayout();
    }
}
