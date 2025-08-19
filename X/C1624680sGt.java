package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionEntry;
import com.bytedance.scene.Scene;

/* renamed from: X.0sGt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624680sGt {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, C1624700sGv c1624700sGv) {
        Room value;
        InterfaceC1162204Zt<Room> room;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.ImageRecognitionRequest, value, null);
        c944720aaBLIZ.LJIILIIL(c1624700sGv.LIZJ);
        c944720aaBLIZ.LJIILJJIL(c1624700sGv.LIZLLL);
        c944720aaBLIZ.LJ(Scene.SCENE_SERVICE, String.valueOf(i));
        c944720aaBLIZ.LJII(c1624700sGv.LJIIJ);
        c944720aaBLIZ.LJIIIIZZ(c1624700sGv.LJIILJJIL, "log_id");
        c944720aaBLIZ.LJIIIIZZ(String.valueOf(c1624700sGv.LJIILIIL), "req_id");
        c944720aaBLIZ.LIZ().LIZ();
    }

    public static void LIZ(int i, ImageRecognitionEntry imageRecognitionEntry, C1624700sGv c1624700sGv) {
        Room value;
        InterfaceC1162204Zt<Room> room;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.ImageRecognition, value, null);
        c944720aaBLIZ.LJIILIIL(c1624700sGv.LIZJ);
        c944720aaBLIZ.LJIILJJIL(c1624700sGv.LIZLLL);
        c944720aaBLIZ.LJII(c1624700sGv.LJIIL);
        c944720aaBLIZ.LJ(Scene.SCENE_SERVICE, String.valueOf(i));
        c944720aaBLIZ.LJ("entry", imageRecognitionEntry.getDesc());
        c944720aaBLIZ.LJ("error_info", c1624700sGv.LJ);
        c944720aaBLIZ.LJI(c1624700sGv.LJII, "save_frame_cost");
        c944720aaBLIZ.LJI(c1624700sGv.LJIIIIZZ, "crop_cost");
        c944720aaBLIZ.LJI(c1624700sGv.LJIIIZ, "compress_cost");
        c944720aaBLIZ.LJI(c1624700sGv.LJIIJ, "request_cost");
        c944720aaBLIZ.LJI(c1624700sGv.LJIIJJI, "handle_res_cost");
        c944720aaBLIZ.LJIIIIZZ(c1624700sGv.LJIILJJIL, "log_id");
        c944720aaBLIZ.LIZ().LIZ();
    }
}
