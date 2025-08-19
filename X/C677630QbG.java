package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.EnableRecordToolbarHideText;

/* renamed from: X.0QbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677630QbG {
    public static final double LIZ = (((LIZIZ() * 36.0d) + 36.0d) + 197.0d) + 32.0d;

    public static float LIZIZ() {
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().isZoomView()) {
            return C2268221DjV.LIZ().LJJLIIIJLJLI().viewZoomRatio();
        }
        return 1.0f;
    }

    public static boolean LIZ(int i, Context context) {
        boolean z = false;
        try {
            if (EnableRecordToolbarHideText.INSTANCE.supportHide()) {
                float fLIZJ = C706770RhA.LIZJ(context) / context.getResources().getDisplayMetrics().density;
                double dLIZIZ = (LIZ + ((i * 59) * LIZIZ())) - 12.0d;
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isSmallScreen screen:");
                sb.append(fLIZJ);
                sb.append(", threshold:");
                sb.append(dLIZIZ);
                sb.append(", toolbarNum:");
                sb.append(i);
                C1G59.LJIILJJIL(c530450KkS, "ToolbarConfigHelper", StringBuilderCache.release(sb));
                if (fLIZJ < dLIZIZ) {
                    z = true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.too21", "issma1scr", "java/lang/Exception", ProfileManager.VERSION);
        }
        return !z;
    }
}
