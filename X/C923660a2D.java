package X;

import android.view.MotionEvent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a2D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923660a2D {
    public static int LIZJ;
    public static final HashMap<String, String> LIZ = new HashMap<>();
    public static String LIZIZ = "0";
    public static final ArrayList<C923650a2C> LIZLLL = new ArrayList<>();

    public static void LIZIZ() {
        HashMap<String, String> map = LIZ;
        ArrayList<C923650a2C> arrayList = LIZLLL;
        map.put("data", arrayList.toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_use_behavior_analysis", map, "com.ss.android.ugc.aweme.live.feedpage.LiveUserBehaviorGroup", "com.ss.android.ugc.aweme.live.feedpage.LiveUserBehaviorGroup", "sendLog", "()V", "0");
        arrayList.clear();
    }

    public static C923650a2C LIZ(MotionEvent ev, int i, String roomId, int i2, int i3, String eventType) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!Intrinsics.areEqual(LIZIZ, roomId) && LIZLLL.size() > 0) {
            LIZIZ();
            LIZIZ = roomId;
        }
        HashMap<String, String> map = LIZ;
        map.put("roomId", roomId);
        map.put("position", String.valueOf(i));
        map.put("eventType", eventType);
        map.put("width", String.valueOf(i2));
        map.put("height", String.valueOf(i3));
        C923650a2C c923650a2C = new C923650a2C(ev, i, LIZJ, i2, i3);
        LIZLLL.add(c923650a2C);
        return c923650a2C;
    }
}
