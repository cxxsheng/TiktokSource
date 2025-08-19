package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069S, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C069S {
    @JvmStatic
    public static final void LIZ(Room room, HashMap logMap) {
        String strLIZJ;
        String str;
        String str2;
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str3 = "";
        if (!filter.getMap().containsKey("enter_from_merge")) {
            strLIZJ = "";
        } else {
            strLIZJ = filter.getMap().get("enter_from_merge");
        }
        if (!filter.getMap().containsKey("enter_method")) {
            str = "";
        } else {
            str = filter.getMap().get("enter_method");
        }
        if (!filter.getMap().containsKey("action_type")) {
            str2 = "";
        } else {
            str2 = filter.getMap().get("action_type");
        }
        if (filter.getMap().containsKey("video_id")) {
            str3 = filter.getMap().get("video_id");
        }
        if (LiveFlavorUtils.isDouyin) {
            strLIZJ = C18452074l.LIZJ();
        }
        logMap.put("enter_from_merge", strLIZJ);
        logMap.put("enter_method", str);
        logMap.put("action_type", str2);
        logMap.put("request_page", "long_press");
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        logMap.put("to_user_id", String.valueOf(ownerUserIdString));
        logMap.put("event_page", "live_detail");
        logMap.put("is_vr_machine", VrUtils.LJIIJJI(null));
        logMap.put("video_id", str3);
    }
}
