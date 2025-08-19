package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06XU, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06XU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, Map map, boolean z) {
        IRoom value;
        String ownerUserIdString;
        String string;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Long lValueOf = null;
        C07Y1 c07y1 = new C07Y1((String) C0Q6W.M.getValue(null, C0Q6W.LIZ[270]));
        C07Y1 value2 = c07y1.LIZLLL("url");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                value2.LIZIZ((String) entry.getKey(), (String) entry.getValue());
            }
        }
        Intrinsics.checkNotNullParameter(value2, "value");
        c07y1.LIZIZ.put("url", value2);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (value != null) {
            lValueOf = Long.valueOf(value.getId());
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        linkedHashMap.put("anchor_id", ownerUserIdString);
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter == null || (string = Integer.valueOf(linkUserInfoCenter.LIZJ()).toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("user_cnt", string);
        linkedHashMap.put("action_from", "start");
        linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
        if (value != null && value.isLiveTypeAudio()) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        linkedHashMap.put("live_type", str);
        linkedHashMap.put("business_type", "starWish");
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        linkedHashMap.put("user_id", currentUserIdStr);
        if (map != null) {
            for (Map.Entry entry2 : map.entrySet()) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str2 = "anchor";
        } else {
            str2 = "admin";
        }
        linkedHashMap.put("user_type", str2);
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            value2.LIZIZ((String) entry3.getKey(), (String) entry3.getValue());
        }
        if (z) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_chatroom_game_starwish_icon_click", linkedHashMap, IRoom.class);
        }
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
    }
}
