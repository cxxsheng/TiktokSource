package X;

import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revlink.impl.multianchor.player.utils.LiveType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21032417Cd {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(LiveType live, DeviceType device) {
        Intrinsics.checkNotNullParameter(live, "live");
        Intrinsics.checkNotNullParameter(device, "device");
        if (C17DP.LIZ(device) && !C21034117Cu.LIZ()) {
            return false;
        }
        if (live != LiveType.PC_LIVE && live != LiveType.VIDEO && live != LiveType.AUDIO && live != LiveType.SCREEN_RECORD) {
            return false;
        }
        return true;
    }
}
