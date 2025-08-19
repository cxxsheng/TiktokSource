package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.dislike.tip.RoomOptimizeRecommendTipHelper;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.model.DislikeConfigUtils;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1802406ux extends OptionAction {
    public final ActionsManager LJ;
    public final HashMap<String, String> LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1802406ux(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.LJ = actionsManager;
        this.LJFF = new HashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZ(View v) {
        String strLIZJ;
        String str;
        String str2;
        String str3;
        String ownerUserIdString;
        String str4;
        Context context;
        String strLJ;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyXl1;
        Integer value;
        InterfaceC1787506sY interfaceC1787506sY;
        Intrinsics.checkNotNullParameter(v, "v");
        ILoginGuideService.Companion.getClass();
        ILoginGuideService iLoginGuideServiceLIZ = C1802606uz.LIZ();
        if (iLoginGuideServiceLIZ != null && iLoginGuideServiceLIZ.intercept(new C1803806vB(new C1803906vC(C1802506uy.LIZJ)))) {
            return;
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String string = "";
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
        if (!filter.getMap().containsKey("video_id")) {
            str3 = "";
        } else {
            str3 = filter.getMap().get("video_id");
        }
        if (LiveFlavorUtils.isDouyin) {
            strLIZJ = C18452074l.LIZJ();
        }
        HashMap<String, String> map = this.LJFF;
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        map.put("enter_from_merge", strLIZJ);
        HashMap<String, String> map2 = this.LJFF;
        if (str == null) {
            str = "";
        }
        map2.put("enter_method", str);
        this.LJFF.put("action_type", str2);
        this.LJFF.put("request_page", "long_press");
        HashMap<String, String> map3 = this.LJFF;
        Room room = this.LIZIZ;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        map3.put("to_user_id", ownerUserIdString);
        this.LJFF.put("event_page", "live_detail");
        this.LJFF.put("video_id", str3);
        Room room2 = this.LIZIZ;
        if (room2 != null) {
            this.LJFF.put("anchor_id", room2.getOwnerUserIdString());
            this.LJFF.put("room_id", room2.getIdStr());
            this.LJFF.put("request_id", room2.getRequestId());
        }
        HashMap<String, String> map4 = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("long_press_dot_");
        sb.append(DislikeConfigUtils.getConfig().LIZLLL());
        boolean zBooleanValue = ((Boolean) new PluginProperty(StringBuilderCache.release(sb), Boolean.FALSE).LIZ()).booleanValue();
        String strValueOf = ProfileManager.VERSION;
        if (zBooleanValue) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        map4.put("is_red_dot_show", str4);
        C2359291HGy.LIZLLL().sendLog("livesdk_feedback_entrance_click", this.LJFF, C274780Aj3.class, Room.class, LiveAdLog.inst());
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            ActionsManager actionsManager = this.LJ;
            if (actionsManager != null && (interfaceC1787506sY = actionsManager.LIZ) != null) {
                context = interfaceC1787506sY.getContext();
            } else {
                context = null;
            }
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162704ZyXl1 = roomContextLIZLLL.Xl1()) != null && (value = interfaceC1162704ZyXl1.getValue()) != null) {
                try {
                    strValueOf = String.valueOf(value.intValue() + 1);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.dis1.act1.dis47", "gfeeur", "java/lang/Exception", strValueOf);
                }
            }
            C07FN config = DislikeConfigUtils.getConfig();
            if (config == null || (strLJ = config.LJ()) == null) {
                strLJ = "";
            }
            StringBuilder sb2 = new StringBuilder(strLJ);
            if (sb2.length() != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("&enter_from_merge=");
                sb3.append(this.LJFF.get("enter_from_merge"));
                sb3.append("&enter_method=");
                sb3.append(this.LJFF.get("enter_method"));
                sb3.append("&room_id=");
                sb3.append(this.LJFF.get("room_id"));
                sb3.append("&anchor_id=");
                sb3.append(this.LJFF.get("anchor_id"));
                sb2.append(StringBuilderCache.release(sb3));
                String str5 = this.LJFF.get("request_id");
                if (str5 != null && str5.length() > 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("&request_id=");
                    sb4.append(this.LJFF.get("request_id"));
                    sb2.append(StringBuilderCache.release(sb4));
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("&flow_type=room_fix_entrance&draw_order=");
                sb5.append(strValueOf);
                sb2.append(StringBuilderCache.release(sb5));
                string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            liveService.handleSchema(context, Uri.parse(string));
        }
        ((C1FNT) RoomOptimizeRecommendTipHelper.LIZ.getValue()).LIZ();
    }
}
