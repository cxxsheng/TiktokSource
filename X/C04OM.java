package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04OM, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04OM {
    public static long LIZ;
    public static long LIZIZ;
    public static final /* synthetic */ int LIZJ = 0;

    public static boolean LIZ() {
        if (!C1124204Ld.LIZ.getValue().booleanValue()) {
            ALogger.d("InnerHotLoadManager", "prevented by LIVE_HOT_REFRESH");
            return false;
        }
        if (Math.random() > new SSettingKey<Float>() { // from class: X.01ja
            {
                Float.valueOf(1.0f);
            }
        }.getValue().floatValue()) {
            ALogger.d("InnerHotLoadManager", "prevented by probability");
            return false;
        }
        if ((System.currentTimeMillis() - LIZ) / 1000 < new SSettingKey<Integer>() { // from class: X.04ON
        }.getValue().intValue()) {
            ALogger.d("InnerHotLoadManager", "prevented by duration");
            return false;
        }
        return true;
    }
}
