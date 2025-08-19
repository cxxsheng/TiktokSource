package X;

import Y.ACallableS406S0100000_19;
import android.content.Context;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.livesdk.impl.liveentrance.LiveEntranceConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ULR, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0ULR implements InterfaceC772980UDt {
    public final void LIZ(Context context) {
        if (context == null) {
            return;
        }
        C0UK7.LIZ.getClass();
        try {
            LiveEntranceConfig liveEntranceConfig = (LiveEntranceConfig) ABManager.getInstance().getValue(true, "live_square_entrance_style_config", 31744, LiveEntranceConfig.class);
            if (liveEntranceConfig != null) {
                Task.callInBackground(new ACallableS406S0100000_19(liveEntranceConfig, 58));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.li.im.liv210.liv345", "gcon", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
