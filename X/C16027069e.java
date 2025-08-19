package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.utils.JsonUtilsKt;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "已迁移到liveinteract-api")
/* renamed from: X.069e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C16027069e {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZJ(Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        LIZLLL(logMap);
    }

    public static void LIZ(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (C270180Abd.LIZ(linkMode, 8)) {
            ((HashMap) logMap).put("interact_function", "chat_room");
        } else {
            if (!C270180Abd.LIZ(linkMode, 32)) {
                return;
            }
            ((HashMap) logMap).put("interact_function", "chat_room");
        }
    }

    public static void LIZIZ(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        if (currentRoom != null) {
            logMap.put("live_type", C0C7G.LIZ(currentRoom.getStreamType()));
        }
    }

    public static void LIZLLL(Map logMap) {
        C274770Aj2 c274770Aj2;
        String str;
        JSONObject jsonObject;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        try {
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            if ((filter instanceof C274770Aj2) && (c274770Aj2 = (C274770Aj2) filter) != null && (str = c274770Aj2.LJJI) != null && (jsonObject = JsonUtilsKt.toJsonObject(str)) != null) {
                String strOptString = jsonObject.optString("video_id");
                if (strOptString != null) {
                    ((HashMap) logMap).put("video_id", strOptString);
                }
                String strOptString2 = jsonObject.optString("video_live_label");
                if (strOptString2 != null) {
                    ((HashMap) logMap).put("video_live_label", strOptString2);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.liv382", "purel4livitlma", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveSdkLogUti", "can't parse json for relevant log", e);
        }
    }
}
