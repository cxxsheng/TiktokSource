package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595420rVh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(C1595140rVF event, Throwable th, long j, String str, Room room) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ("request_unpin", event.LIZ, th, j, str, room, String.valueOf(event.LIZJ));
    }

    public static void LIZIZ(String str, PinType pinType, long j, String str2, Room room, String str3) {
        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.PinRequest, room, str3);
        c944720aaBLIZ.LJIILIIL(0);
        c944720aaBLIZ.LJIILJJIL("success");
        c944720aaBLIZ.LJ("request_type", str);
        c944720aaBLIZ.LJ("pin_type", pinType.getDesc());
        c944720aaBLIZ.LJII(System.currentTimeMillis() - j);
        if (str2 == null) {
            str2 = "0";
        }
        c944720aaBLIZ.LJIIIIZZ(str2, "log_id");
        c944720aaBLIZ.LIZ().LIZ();
    }

    public static void LIZ(String str, PinType pinType, Throwable th, long j, String str2, Room room, String str3) {
        int errorCode;
        String str4;
        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.PinRequest, room, str3);
        if (th instanceof ApiServerException) {
            errorCode = ((ApiException) th).getErrorCode();
        } else {
            errorCode = 999;
        }
        c944720aaBLIZ.LJIILIIL(errorCode);
        if (th == null) {
            str4 = "unknown";
        } else if (th instanceof ApiServerException) {
            str4 = "api error";
        } else {
            str4 = "local error";
        }
        c944720aaBLIZ.LJIILJJIL(str4);
        c944720aaBLIZ.LJ("request_type", str);
        c944720aaBLIZ.LJ("pin_type", pinType.getDesc());
        c944720aaBLIZ.LJII(System.currentTimeMillis() - j);
        if (str2 == null) {
            str2 = "0";
        }
        c944720aaBLIZ.LJIIIIZZ(str2, "log_id");
        c944720aaBLIZ.LIZ().LIZ();
    }
}
