package X;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06U3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06U3 extends OptionAction {
    public final ActionsManager LJ;
    public final C1585380rFV LJFF;

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LJI("long_press", false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06U3(ActionsManager actionsManager, C1585380rFV contact) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        Intrinsics.checkNotNullParameter(contact, "contact");
        this.LJ = actionsManager;
        this.LJFF = contact;
    }

    public final void LJI(String sharePlatform, boolean z) {
        String strLIZJ;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(sharePlatform, "sharePlatform");
        C1545505uc c1545505uc = new C1545505uc(3, this.LIZIZ, this.LJ.LIZJ, null, false, 24);
        C1585380rFV c1585380rFV = this.LJFF;
        c1585380rFV.LJIIL = z;
        c1545505uc.LJFF = c1585380rFV;
        RxBus.LIZJ().LIZ(c1545505uc);
        C1585380rFV c1585380rFV2 = this.LJFF;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str4 = "";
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
        if (LiveFlavorUtils.isDouyin) {
            strLIZJ = C18452074l.LIZJ();
        }
        HashMap map = new HashMap();
        map.put("enter_from_merge", strLIZJ);
        map.put("enter_method", str);
        map.put("action_type", str2);
        map.put("share_platform", sharePlatform);
        map.put("event_page", "live_detail");
        map.put("is_vr_machine", VrUtils.LJIIJJI(this.LJ.LIZLLL));
        if (z) {
            map.put("is_outer_head", ProfileManager.VERSION);
        }
        Map<String, String> toUserConversationId = ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).getToUserConversationId(c1585380rFV2);
        if (toUserConversationId != null) {
            if (toUserConversationId.containsKey("conversation_id")) {
                map.put("conversation_id", toUserConversationId.get("conversation_id"));
            } else if (toUserConversationId.containsKey("to_user_id")) {
                map.put("to_user_id", toUserConversationId.get("to_user_id"));
            }
        }
        String str5 = filter.getMap().get("is_second_label");
        if (str5 == null) {
            str5 = "";
        }
        map.put("is_second_label", str5);
        String str6 = filter.getMap().get("is_self_shared");
        if (str6 != null) {
            str4 = str6;
        }
        map.put("is_self_shared", str4);
        if (!TextUtils.isEmpty(c1585380rFV2.LJIIJ)) {
            map.put("is_from_shopping_guide", ProfileManager.VERSION);
            map.put("shopping_guide_id", c1585380rFV2.LJIIJ);
        }
        map.putAll(C1822006y7.LIZ(this.LIZIZ, (String) map.get("to_user_id")));
        C2359291HGy.LIZLLL().sendLog("livesdk_share", map, Room.class, LiveAdLog.inst(), C274780Aj3.class);
        Room room = this.LIZIZ;
        Map<String, String> toUserConversationId2 = ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).getToUserConversationId(this.LJFF);
        if (Intrinsics.areEqual(sharePlatform, "long_press")) {
            str3 = "press";
        } else {
            str3 = "click";
        }
        C1823206yJ.LIZJ(room, str3, toUserConversationId2);
    }
}
