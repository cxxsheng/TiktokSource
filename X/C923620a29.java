package X;

import android.view.MotionEvent;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a29, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923620a29 {
    public static int LIZLLL;
    public static HashMap<String, String> LIZ = new HashMap<>();
    public static int LIZIZ = 1;
    public static String LIZJ = "0";
    public static final ArrayList<C923630a2A> LJ = new ArrayList<>();

    public static void LIZIZ() {
        ArrayList<C923630a2A> arrayList = LJ;
        if (arrayList.size() > 0) {
            LIZ.put("data", arrayList.toString());
            C04QF c04qfLJI = C936980aNh.LJI();
            if (c04qfLJI != null) {
                c04qfLJI.sendLog("livesdk_use_behavior_analysis", LIZ, new Object[0]);
            }
            arrayList.clear();
            LIZJ = "0";
            HashMap<String, String> map = new HashMap<>();
            LIZ = map;
            map.put(Scene.SCENE_SERVICE, String.valueOf(LIZIZ));
            LIZ.put("touchSlop", String.valueOf(LIZLLL));
        }
    }

    public static C923630a2A LIZ(MotionEvent ev, int i, String roomId, int i2, int i3, String eventType) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!Intrinsics.areEqual("0", LIZJ) && !Intrinsics.areEqual(LIZJ, roomId) && LJ.size() > 0) {
            LIZIZ();
        }
        LIZJ = roomId;
        LIZ.put("roomId", roomId);
        LIZ.put("position", String.valueOf(i));
        LIZ.put("eventType", eventType);
        LIZ.put("width", String.valueOf(i2));
        LIZ.put("height", String.valueOf(i3));
        C923630a2A c923630a2A = new C923630a2A(ev, i, LIZLLL, i2, i3);
        LJ.add(c923630a2A);
        return c923630a2A;
    }
}
