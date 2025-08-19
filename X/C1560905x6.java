package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05x6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1560905x6 {
    public static final boolean LIZ;

    static {
        Boolean bool = Boolean.TRUE;
        Object value = new SettingKey("live_room_controller_log_enable", "controller生命周期日志开关", bool, bool, true).getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = ((Boolean) value).booleanValue();
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ) {
            ALogger.i("CommonRoomControllerTracer", msg);
        }
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ) {
            ALogger.i("PreviewRoomControllerTracer", msg);
        }
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ) {
            ALogger.i("RoomControllerTracer", msg);
        }
    }
}
