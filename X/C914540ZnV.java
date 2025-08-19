package X;

import android.content.Intent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.notification.AudioLiveNotificationUtil;
import com.bytedance.android.livesdk.notification.AudioLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ZnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914540ZnV {
    public static void LIZ() {
        if (!((C914550ZnW) AudioLiveNotificationUtil.LIZ.getValue()).LIZ()) {
            AudioLiveService.k = true;
            if (!AudioLiveService.j) {
                ALogger.i("AudioLiveService", "livesdk_live_backstage_stop_return");
                return;
            }
        }
        try {
            ALogger.i("AudioLiveService", "livesdk_live_backstage_stop_service");
            C442650HHg.LIZ().stopService(new Intent(C442650HHg.LIZ(), (Class<?>) AudioLiveService.class));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.no.aud73", "stoser", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
