package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("mute_aweme_avoid_shooting_music")
/* renamed from: X.0Fy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411530Fy8 {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (C0HU0.LIZ && ABManager.getInstance().getBooleanValue(true, "mute_aweme_avoid_shooting_music", 31744, false)) {
            z = true;
        }
        LIZ = z;
    }
}
