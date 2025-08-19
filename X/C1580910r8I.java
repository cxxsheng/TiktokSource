package X;

import com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580910r8I {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j) {
        HashMap map = new HashMap();
        map.put("member_number", String.valueOf(j));
        LIZIZ("livesdk_match_chat_member_pallet_click", map);
    }

    public static void LIZIZ(String str, Map map) {
        C2359291HGy.LIZLLL().sendLog(str, map, C274780Aj3.class, Room.class, ILiveChatChannelLogger.class);
    }

    public static void LJI(long j, String location) {
        Intrinsics.checkNotNullParameter(location, "location");
        HashMap map = new HashMap();
        MultiTabType.Companion.getClass();
        map.put("tab_type", C1888207Kz.LIZ(j).getLogParam());
        map.put("location", location);
        LIZIZ("livesdk_match_chat_volume_ball_show", map);
    }

    public static void LIZJ(int i, int i2, String volumeType) {
        Intrinsics.checkNotNullParameter(volumeType, "volumeType");
        HashMap map = new HashMap();
        map.put("volume_type", volumeType);
        map.put("previous_volume", String.valueOf(i));
        map.put("now_volume", String.valueOf(i2));
        LIZIZ("livesdk_match_chat_volume_regulate", map);
    }

    public static void LJFF(long j, String location, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(location, "location");
        HashMap map = new HashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("previous_state", str);
        MultiTabType.Companion.getClass();
        map.put("tab_type", C1888207Kz.LIZ(j).getLogParam());
        map.put("location", location);
        LIZIZ("livesdk_match_chat_volume_ball_click", map);
    }

    public static void LJ(long j, String location, boolean z, boolean z2) {
        Object obj;
        Intrinsics.checkNotNullParameter(location, "location");
        HashMap map = new HashMap();
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_levitation_ball", obj);
        MultiTabType.Companion.getClass();
        map.put("tab_type", C1888207Kz.LIZ(j).getLogParam());
        if (!z2) {
            str = "0";
        }
        map.put("micro_state", str);
        map.put("location", location);
        LIZIZ("livesdk_match_chat_voice_button_show", map);
    }

    public static void LIZLLL(long j, String location, boolean z, boolean z2) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(location, "location");
        HashMap map = new HashMap();
        String str = "0";
        if (z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("previous_state", obj);
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_levitation_ball", obj2);
        MultiTabType.Companion.getClass();
        map.put("tab_type", C1888207Kz.LIZ(j).getLogParam());
        if (!z) {
            str = ProfileManager.VERSION;
        }
        map.put("micro_state", str);
        map.put("location", location);
        LIZIZ("livesdk_match_chat_voice_button_click", map);
    }
}
