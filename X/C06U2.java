package X;

import android.view.View;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06U2, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06U2 extends OptionAction {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06U2(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZLLL(Function1<? super Map<String, ? extends Object>, Unit> function1) {
        HashMap map = new HashMap();
        C069S.LIZ(this.LIZIZ, map);
        map.put("layer_show_page", "live_detail");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_dislike_sort_show", map, C274780Aj3.class, Room.class, LiveShareLog.class, LiveAdLog.inst());
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZ(View v) {
        String strLIZJ;
        String str;
        String str2;
        String ownerUserIdString;
        C274770Aj2 c274770Aj2;
        String strLIZJ2;
        C274770Aj2 c274770Aj22;
        String strLIZJ3;
        Intrinsics.checkNotNullParameter(v, "v");
        RxBus.LIZJ().LIZ(new LiveEvent(53, this.LIZIZ));
        if (C1892407Mp.LIZ()) {
            HashMap map = new HashMap();
            C069S.LIZ(this.LIZIZ, map);
            map.put("layer_show_page", "live_detail");
            map.put("dislike_type", "dislike_content");
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            if ((filter instanceof C274770Aj2) && (c274770Aj22 = (C274770Aj2) filter) != null && (strLIZJ3 = c274770Aj22.LIZJ()) != null && strLIZJ3.length() > 0) {
                map.put("group_member_id", strLIZJ3);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_dislike", map, C274780Aj3.class, Room.class, LiveShareLog.class, LiveAdLog.inst());
            C2359291HGy.LIZLLL().sendLog("livesdk_live_dislike_sort_click", map, C274780Aj3.class, Room.class, LiveShareLog.class, LiveAdLog.inst());
            return;
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str3 = "";
        if (!filter2.getMap().containsKey("enter_from_merge")) {
            strLIZJ = "";
        } else {
            strLIZJ = filter2.getMap().get("enter_from_merge");
        }
        if (!filter2.getMap().containsKey("enter_method")) {
            str = "";
        } else {
            str = filter2.getMap().get("enter_method");
        }
        if (!filter2.getMap().containsKey("action_type")) {
            str2 = "";
        } else {
            str2 = filter2.getMap().get("action_type");
        }
        if (filter2.getMap().containsKey("video_id")) {
            str3 = filter2.getMap().get("video_id");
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
        map2.put("dislike_type", "dislike_content");
        ILiveLogFilter filter3 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if ((filter3 instanceof C274770Aj2) && (c274770Aj2 = (C274770Aj2) filter3) != null && (strLIZJ2 = c274770Aj2.LIZJ()) != null && strLIZJ2.length() > 0) {
            map2.put("group_member_id", strLIZJ2);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_dislike", map2, C274780Aj3.class, Room.class, LiveAdLog.inst());
        C2359291HGy.LIZLLL().sendLog("live_dislike", map2, C274780Aj3.class, Room.class, LiveAdLog.inst());
        map2.put("layer_show_page", "live_detail");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_dislike_sort_click", map2, C274780Aj3.class, Room.class, LiveAdLog.inst());
    }
}
