package X;

import com.bytedance.android.livesdk.config.AnchorRoomLoadOptConfig;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.07QV, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07QV {
    public static final Boolean LIZ = new SSettingKey<Boolean>() { // from class: X.07QW
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue();

    public static boolean LIZ() {
        if (LIZ.booleanValue() && !AnchorRoomLoadOptConfig.INSTANCE.isAnchor()) {
            return true;
        }
        return false;
    }
}
