package X;

import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05Dt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1359805Dt {
    public static long LIZ;
    public static long LIZIZ;
    public static int LIZJ = 1;
    public static String LIZLLL = "";
    public static Map<String, String> LJ = new LinkedHashMap();

    @JvmStatic
    public static final String LIZIZ(int i) {
        return i != 0 ? i != 1 ? i != 6 ? i != 8 ? "4" : "2" : "3" : "0" : ProfileManager.VERSION;
    }

    @JvmStatic
    public static final void LIZLLL() {
        if (LIZIZ == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - LIZIZ;
        LIZIZ = jCurrentTimeMillis;
        LJ.put("duration", String.valueOf(j));
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> map = LJ;
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("livesdk_live_set_orientation_cost", map, c274780Aj3, Room.class);
    }

    @JvmStatic
    public static final String LIZ(Room room, boolean z) {
        LiveMode streamType;
        if (z) {
            return "vs";
        }
        if (room != null) {
            streamType = room.getStreamType();
        } else {
            streamType = null;
        }
        return C0C7G.LIZ(streamType);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0236  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(int r26, int r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1359805Dt.LIZJ(int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
