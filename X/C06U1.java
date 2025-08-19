package X;

import android.view.View;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06U1, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06U1 extends OptionAction {
    public final ActionsManager LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06U1(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.LJ = actionsManager;
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZ(View v) {
        String strLIZJ;
        String str;
        String str2;
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(v, "v");
        RxBus.LIZJ().LIZ(new LiveEvent(52, this.LIZIZ));
        if (C1892407Mp.LIZ()) {
            HashMap map = new HashMap();
            C069S.LIZ(this.LIZIZ, map);
            map.put("layer_show_page", "live_detail");
            map.put("dislike_type", "dislike_anchor");
            C2359291HGy.LIZLLL().sendLog("livesdk_dislike", map, C274780Aj3.class, Room.class, LiveShareLog.class, LiveAdLog.inst());
            C2359291HGy.LIZLLL().sendLog("livesdk_live_dislike_sort_click", map, C274780Aj3.class, Room.class, LiveShareLog.class, LiveAdLog.inst());
            return;
        }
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
        HashMap map2 = new HashMap();
        map2.put("enter_from_merge", strLIZJ);
        map2.put("enter_method", str);
        map2.put("action_type", str2);
        map2.put("request_page", "long_press");
        Room room = this.LIZIZ;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        map2.put("to_user_id", String.valueOf(ownerUserIdString));
        map2.put("event_page", "live_detail");
        map2.put("video_id", str3);
        map2.put("dislike_type", "dislike_anchor");
        map2.put("is_vr_machine", VrUtils.LJIIJJI(this.LJ.LIZLLL));
        C2359291HGy.LIZLLL().sendLog("livesdk_dislike", map2, C274780Aj3.class, Room.class, LiveAdLog.inst());
        C2359291HGy.LIZLLL().sendLog("live_dislike", map2, C274780Aj3.class, Room.class, LiveAdLog.inst());
        map2.put("layer_show_page", "live_detail");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_dislike_sort_click", map2, C274780Aj3.class, Room.class, LiveAdLog.inst());
    }
}
