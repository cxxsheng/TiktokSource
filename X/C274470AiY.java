package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0AiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274470AiY {
    @JvmStatic
    public static void LIZ() {
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            iHostAction.beginDoFrameBoost("live_inner_scroll");
        }
    }

    @JvmStatic
    public static void LIZIZ() {
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            iHostAction.endDoFrameBoost("live_inner_scroll");
        }
    }
}
