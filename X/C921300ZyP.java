package X;

import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.model.LiveLogFlushConfig;
import com.bytedance.android.livesdkapi.service.ILiveService;

/* renamed from: X.0ZyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921300ZyP {
    public static final void LIZ(int i, long j) {
        LiveLogFlushConfig liveLogFlushConfig;
        if (i < 0) {
            return;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveLogFlushConfig = (LiveLogFlushConfig) liveService.getLiveSettingValue("live_log_flush_config", new LiveLogFlushConfig())) == null) {
            liveLogFlushConfig = new LiveLogFlushConfig();
        }
        if (i != 3) {
            if (i != 4 || !liveLogFlushConfig.LIZIZ || j < liveLogFlushConfig.LIZJ) {
                return;
            }
        } else if (!liveLogFlushConfig.LIZ) {
            return;
        }
        C19841512dO.LIZ();
    }
}
