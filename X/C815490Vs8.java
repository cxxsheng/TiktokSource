package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("publish_video_strategy_type")
/* renamed from: X.0Vs8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815490Vs8 {
    static {
        new C815490Vs8();
    }

    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "publish_video_strategy_type", 31744, 2);
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "publish_video_strategy_type", 31744, 2) == 2) {
            return true;
        }
        return false;
    }
}
