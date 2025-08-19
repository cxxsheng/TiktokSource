package X;

import android.content.Intent;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowService;

/* renamed from: X.0HlO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454590HlO {
    public static void LIZ() {
        if (new SSettingKey<Boolean>() { // from class: X.04Xw
            {
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            if (!VideoFloatWindowService.isStarted) {
                return;
            } else {
                VideoFloatWindowService.isStoped = true;
            }
        } else {
            VideoFloatWindowService.isStoped = true;
            if (!VideoFloatWindowService.isStarted) {
                return;
            }
        }
        C442650HHg.LIZ().stopService(new Intent(C442650HHg.LIZ(), (Class<?>) VideoFloatWindowService.class));
    }
}
