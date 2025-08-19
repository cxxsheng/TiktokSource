package X;

import com.bytedance.android.live.link.player.DeviceType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17DP, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17DP {
    public static final boolean LIZ(DeviceType deviceType) {
        Intrinsics.checkNotNullParameter(deviceType, "<this>");
        if (deviceType != DeviceType.PAD_V && deviceType != DeviceType.PAD_H) {
            return false;
        }
        return true;
    }
}
