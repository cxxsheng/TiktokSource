package X;

import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0rQC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592010rQC {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(long j, String engineName) {
        Room value;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.SpeechEngineInit, value, null);
        c944720aaBLIZ.LJIILIIL(0);
        c944720aaBLIZ.LJIILJJIL("init engine success");
        c944720aaBLIZ.LJ("engine_name", engineName);
        c944720aaBLIZ.LJII(j);
        c944720aaBLIZ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LIZJ(long j, boolean z) {
        int i;
        String str;
        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.SpeechEngineInstallPlugin, null, null);
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        c944720aaBLIZ.LJIILIIL(i);
        if (z) {
            str = "success";
        } else {
            str = "failed";
        }
        c944720aaBLIZ.LJIILJJIL(str);
        c944720aaBLIZ.LJII(j);
        c944720aaBLIZ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LIZLLL(int i, long j, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.SpeechEngineLoadPlugin, null, null);
        c944720aaBLIZ.LJIILIIL(i);
        c944720aaBLIZ.LJIILJJIL(msg);
        c944720aaBLIZ.LJII(j);
        c944720aaBLIZ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LIZ(int i, long j, String engineName) {
        Room value;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.SpeechEngineInit, value, null);
        c944720aaBLIZ.LJIILIIL(i);
        c944720aaBLIZ.LJIILJJIL("init engine failed");
        c944720aaBLIZ.LJ("engine_name", engineName);
        c944720aaBLIZ.LJII(j);
        c944720aaBLIZ.LIZ().LIZ();
    }

    public static void LJFF(InteractivityMonitor.Event event, String str, long j) throws JSONException {
        Room value;
        InterfaceC1162204Zt<Room> room;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(event, value, null);
        c944720aaBLIZ.LJIILIIL(0);
        c944720aaBLIZ.LJIILJJIL("success");
        c944720aaBLIZ.LJII(System.currentTimeMillis() - j);
        if (str == null) {
            str = "null";
        }
        c944720aaBLIZ.LJIIIIZZ(str, "logId");
        c944720aaBLIZ.LIZ().LIZ();
    }

    public static void LJ(InteractivityMonitor.Event event, Throwable th, long j) throws JSONException {
        String message;
        int errorCode;
        Room value;
        InterfaceC1162204Zt<Room> room;
        if (th == null) {
            return;
        }
        String str = "null";
        if (th instanceof CustomApiServerException) {
            CustomApiServerException customApiServerException = (CustomApiServerException) th;
            errorCode = customApiServerException.getErrorCode();
            message = customApiServerException.getErrorMsg();
            if (message == null) {
                message = "known server error";
            }
            String xTtLogId = customApiServerException.getXTtLogId();
            if (xTtLogId != null) {
                str = xTtLogId;
            }
        } else {
            message = th.getMessage();
            if (message == null) {
                message = "unknown local error";
            }
            errorCode = -10086;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(event, value, null);
        c944720aaBLIZ.LJIILIIL(errorCode);
        c944720aaBLIZ.LJIILJJIL(message);
        c944720aaBLIZ.LJII(System.currentTimeMillis() - j);
        c944720aaBLIZ.LJIIIIZZ(str, "logId");
        c944720aaBLIZ.LIZ().LIZ();
    }
}
