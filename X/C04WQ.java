package X;

import Y.AObjectS273S0000000_2;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import kotlin.jvm.functions.Function2;

/* renamed from: X.04WQ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04WQ {
    public static boolean LIZ = false;
    public static String LIZIZ = "unknown";
    public static boolean LIZJ = true;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;

    public static void LIZIZ(boolean z) {
        if (z) {
            LIZ("live_desktop_business", "leave_live_room", "", LiveAudienceAvatarConfig.DEFAULT, new AObjectS273S0000000_2(2));
        }
    }

    public static void LIZJ(String str, String str2) {
        HashMap map = new HashMap();
        map.put("guide_type", str2);
        map.put("install_type", LIZIZ);
        C2359291HGy.LIZLLL().sendLog(str, map, Room.class, C274780Aj3.class);
    }

    public static void LIZ(String str, String str2, String str3, String str4, Function2 function2) {
        ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).canShowDesktopGuide(str, str2, str3, str4, "ug_desktop_guide", function2);
    }
}
