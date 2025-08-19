package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OsF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637200OsF {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Oqc
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.e("SimpleZDanmakuUtil", msg);
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("SimpleZDanmakuUtil", msg);
    }

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("SimpleZDanmakuSetting", msg);
    }
}
