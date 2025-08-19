package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.LiveLogFlushConfig;

/* renamed from: X.0ZyN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921280ZyN {
    public static final void LIZ(int i) {
        boolean z;
        if (i <= 0) {
            return;
        }
        LiveLogFlushConfig value = new SSettingKey<LiveLogFlushConfig>() { // from class: X.0ZyO
            {
                new LiveLogFlushConfig();
                new LiveLogFlushConfig();
            }
        }.getValue();
        if (i != 1) {
            if (i == 2) {
                z = value.mEnableDrawDurationOnemin;
            } else {
                return;
            }
        } else {
            z = value.mEnableDrawExitRoom;
        }
        if (z) {
            ((IHostLog) ServiceManager.LJIIJ(IHostLog.class)).flush();
        }
    }
}
