package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicEntranceList;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310770C0a {
    public static final String LIZJ(ILinkmicEntranceList entranceList) {
        Intrinsics.checkNotNullParameter(entranceList, "entranceList");
        String strLIZ = ((C310790C0c) C0Q6X.LJIIIZ.getValue(null, C0Q6X.LIZ[8])).LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(strLIZ).buildUpon();
        builderBuildUpon.appendQueryParameter("pos_list", GsonProtectorUtils.toJson(GsonHelper.get(), entranceList));
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final List<ILinkmicInteractEntrance> LIZ(List<ILinkmicInteractEntrance> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (ILinkmicInteractEntrance iLinkmicInteractEntrance : list) {
                long entranceId = iLinkmicInteractEntrance.getEntranceId();
                if (entranceId == ILinkmicInteractEntrance.LinkmicInteractEntranceID.LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_INVITE.getValue() || entranceId == ILinkmicInteractEntrance.LinkmicInteractEntranceID.LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_INVITE_LIST.getValue() || entranceId == ILinkmicInteractEntrance.LinkmicInteractEntranceID.LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_SET_MVP.getValue() || entranceId == ILinkmicInteractEntrance.LinkmicInteractEntranceID.LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_UNSET_MVP.getValue()) {
                    arrayList.add(iLinkmicInteractEntrance);
                }
            }
            list.removeAll(arrayList);
        }
        return arrayList;
    }

    public static final void LIZLLL(List<C310780C0b> itemList) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        for (C310780C0b c310780C0b : itemList) {
            long entranceId = c310780C0b.LJI.getEntranceId();
            if (entranceId == ILinkmicInteractEntrance.LinkmicInteractEntranceID.LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_INVITE.getValue()) {
                String str3 = c310780C0b.LJII;
                str3.toString();
                boolean zLJIIL = C310780C0b.LJIIL(c310780C0b.LJII);
                HashMap map = new HashMap();
                C06XT.LIZ(map);
                map.put("to_user_id", str3);
                if (zLJIIL) {
                    str = "anchor";
                } else {
                    str = "guest";
                }
                map.put("to_user_type", str);
                map.put("request_page", "link_interact_panel");
                MiddlewareLiveLogger.inst().sendLog("livesdk_room_meetgame_invite_icon_show", map, IRoom.class, C274780Aj3.class);
            } else if (entranceId == ILinkmicInteractEntrance.LinkmicInteractEntranceID.LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_INVITE_LIST.getValue()) {
                if (Intrinsics.areEqual(C309430Bxq.LJJJJZI(), c310780C0b.LJII)) {
                    str2 = "my_link_interact_panel";
                } else {
                    str2 = "other_link_interact_panel";
                }
                HashMap map2 = new HashMap();
                C06XT.LIZ(map2);
                map2.put("request_page", str2);
                MiddlewareLiveLogger.inst().sendLog("livesdk_room_meetgame_invite_message_icon_show", map2, IRoom.class, C274780Aj3.class);
            }
        }
    }

    public static final List<C310780C0b> LIZIZ(Context context, InterfaceC310990C0w action, List<? extends ILinkmicInteractEntrance> adventureList, String toUserId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(adventureList, "adventureList");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        ArrayList arrayList = new ArrayList();
        for (ILinkmicInteractEntrance iLinkmicInteractEntrance : adventureList) {
            if (iLinkmicInteractEntrance == null || (iLinkmicInteractEntrance.getStatus() != ILinkmicInteractEntrance.LinkmicEntranceStatus.ENTRANCE_STATUS_UNKONWN.getValue() && iLinkmicInteractEntrance.getStatus() != ILinkmicInteractEntrance.LinkmicEntranceStatus.ENTRANCE_STATUS_SHUTDOWN.getValue())) {
                if (iLinkmicInteractEntrance.getButtons() != null && (!r0.isEmpty())) {
                    arrayList.add(((ArrayList) adventureList).indexOf(iLinkmicInteractEntrance), new C310780C0b(context, iLinkmicInteractEntrance, action, toUserId));
                }
            }
        }
        return arrayList;
    }
}
