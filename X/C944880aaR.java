package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aaR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944880aaR {
    public static final boolean LIZ;

    static {
        Boolean value = new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_AI_CLONE_TRACE_ENABLE
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.booleanValue();
    }

    @JvmStatic
    public static final void LIZ(InteractivityMonitor.Event event, IRoom iRoom, Integer num) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LIZ) {
            return;
        }
        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(event, iRoom, null);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        c944720aaBLIZ.LJIILIIL(iIntValue);
        c944720aaBLIZ.LIZ().LIZ();
    }
}
