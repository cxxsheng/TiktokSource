package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aaQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944870aaQ {
    public static final boolean LIZ;

    static {
        Boolean value = new SettingKey<Boolean>() { // from class: X.080Y
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.booleanValue();
    }

    @JvmStatic
    public static final void LIZ(InteractivityMonitor.Event event, IRoom iRoom, Integer num, String str) {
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
        if (str == null) {
            str = "";
        }
        c944720aaBLIZ.LJIILJJIL(str);
        c944720aaBLIZ.LIZ().LIZ();
    }
}
