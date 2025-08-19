package X;

import android.os.Bundle;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.service.SendTrackServiceImpl;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19FC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19FC implements C19FE {
    public static final C19FC LIZ = new C19FC();

    public final void LIZJ(String label, String refer, JSONObject jSONObject) {
        long id;
        String ownerUserIdString;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        Room roomLJII = LiveAdOuterService.LJIIL().LJII();
        C19FU c19fu = C19FO.LIZ;
        if (roomLJII != null) {
            id = roomLJII.getId();
        } else {
            id = 0;
        }
        LiveAdItem liveAdItemLIZIZ = c19fu.LIZIZ(id);
        if (liveAdItemLIZIZ == null) {
            return;
        }
        long creativeId = liveAdItemLIZIZ.getCreativeId();
        if (creativeId <= 0) {
            return;
        }
        String logExtra = liveAdItemLIZIZ.getLogExtra();
        long groupId = liveAdItemLIZIZ.getGroupId();
        C19EJ c19ejLIZ = C19EK.LIZ();
        c19ejLIZ.LIZ = "live_ad";
        c19ejLIZ.LIZIZ = label;
        c19ejLIZ.LIZIZ(Long.valueOf(creativeId));
        c19ejLIZ.LIZLLL(logExtra);
        c19ejLIZ.LIZJ(Long.valueOf(groupId));
        c19ejLIZ.LJFF(refer);
        JSONObject jSONObject2 = new JSONObject();
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        Long lValueOf = null;
        if (roomLJII != null) {
            ownerUserIdString = roomLJII.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        jSONObject2.put("anchor_id", companion.toAwemeUserId(ownerUserIdString));
        if (roomLJII != null) {
            lValueOf = Long.valueOf(roomLJII.getId());
        }
        jSONObject2.put("room_id", lValueOf);
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.get(next));
            }
        }
        c19ejLIZ.LIZ(jSONObject2);
        c19ejLIZ.LJI();
    }

    public final void LIZ(String label, boolean z, Bundle params) {
        long id;
        List<String> listLIZIZ;
        JSONObject jSONObject;
        String ownerUserIdString;
        String str;
        String strOptString;
        String strOptString2;
        C19FI c19fi;
        InterfaceC21543919Cw adTrackService;
        String strOptString3;
        String str2;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(params, "params");
        Room roomLJII = LiveAdOuterService.LJIIL().LJII();
        C19FU c19fu = C19FO.LIZ;
        if (roomLJII != null) {
            id = roomLJII.getId();
        } else {
            id = 0;
        }
        LiveAdItem liveAdItemLIZIZ = c19fu.LIZIZ(id);
        if (liveAdItemLIZIZ == null) {
            return;
        }
        long creativeId = liveAdItemLIZIZ.getCreativeId();
        if (creativeId <= 0) {
            return;
        }
        String logExtra = liveAdItemLIZIZ.getLogExtra();
        long groupId = liveAdItemLIZIZ.getGroupId();
        C1484910odS clickTrackUrlList = liveAdItemLIZIZ.getClickTrackUrlList();
        Long lValueOf = null;
        if (clickTrackUrlList != null) {
            listLIZIZ = clickTrackUrlList.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        Object obj = params.get("is_portrait");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = params.get("mob_params");
        if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
            jSONObject = new JSONObject(str2);
        } else {
            jSONObject = null;
        }
        C19EJ c19ejLIZ = C19EK.LIZ();
        c19ejLIZ.LIZ = "live_ad";
        c19ejLIZ.LIZIZ = label;
        c19ejLIZ.LIZIZ(Long.valueOf(creativeId));
        c19ejLIZ.LIZLLL(logExtra);
        c19ejLIZ.LIZJ(Long.valueOf(groupId));
        c19ejLIZ.LJFF("icon");
        JSONObject jSONObject2 = new JSONObject();
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        if (roomLJII != null) {
            ownerUserIdString = roomLJII.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        jSONObject2.put("anchor_id", companion.toAwemeUserId(ownerUserIdString));
        if (roomLJII != null) {
            lValueOf = Long.valueOf(roomLJII.getId());
        }
        jSONObject2.put("room_id", lValueOf);
        if (zBooleanValue) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        jSONObject2.put("screen_type", str);
        String str3 = "";
        if (jSONObject == null || (strOptString = jSONObject.optString("enter_from_merge")) == null) {
            strOptString = "";
        }
        jSONObject2.put("enter_from_merge", strOptString);
        if (jSONObject == null || (strOptString2 = jSONObject.optString("enter_method")) == null) {
            strOptString2 = "";
        }
        jSONObject2.put("enter_method", strOptString2);
        if (jSONObject != null && (strOptString3 = jSONObject.optString("action_type")) != null) {
            str3 = strOptString3;
        }
        jSONObject2.put("action_type", str3);
        if (z) {
            jSONObject2.put("live_time", System.currentTimeMillis() - C928910aAg.LIZ);
        }
        c19ejLIZ.LIZ(jSONObject2);
        c19ejLIZ.LJI();
        if (Intrinsics.areEqual(label, "click") && (c19fi = C928880aAd.LIZ.LIZ) != null && (adTrackService = c19fi.getAdTrackService()) != null) {
            adTrackService.LIZ(listLIZIZ, Long.valueOf(creativeId), logExtra);
        }
    }

    public final void LIZIZ(String label, IRoomState iRoomState, JSONObject jSONObject) {
        long j;
        String ownerUserIdString;
        Long lValueOf;
        String str;
        String str2;
        String str3;
        String str4;
        Map<String, String> reportParams;
        Map<String, String> reportParams2;
        Map<String, String> reportParams3;
        String roomId;
        Intrinsics.checkNotNullParameter(label, "label");
        if (!C21296618Ft.LIZLLL(iRoomState)) {
            return;
        }
        C19FU c19fu = C19FO.LIZ;
        if (iRoomState != null && (roomId = iRoomState.getRoomId()) != null) {
            j = Long.parseLong(roomId);
        } else {
            j = 0;
        }
        LiveAdItem liveAdItemLIZIZ = c19fu.LIZIZ(j);
        if (liveAdItemLIZIZ == null || liveAdItemLIZIZ.getCreativeId() <= 0) {
            return;
        }
        Room roomLJII = LiveAdOuterService.LJIIL().LJII();
        C19EJ c19ejLIZ = C19EK.LIZ();
        c19ejLIZ.LIZ = "live_ad";
        c19ejLIZ.LIZIZ = label;
        c19ejLIZ.LIZIZ(Long.valueOf(liveAdItemLIZIZ.getCreativeId()));
        c19ejLIZ.LIZLLL(liveAdItemLIZIZ.getLogExtra());
        c19ejLIZ.LIZJ(Long.valueOf(liveAdItemLIZIZ.getGroupId()));
        c19ejLIZ.LJFF("card_new");
        JSONObject jSONObject2 = new JSONObject();
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        UrlModel urlModel = null;
        if (roomLJII != null) {
            ownerUserIdString = roomLJII.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        jSONObject2.put("anchor_id", companion.toAwemeUserId(ownerUserIdString));
        if (roomLJII != null) {
            lValueOf = Long.valueOf(roomLJII.getId());
        } else {
            lValueOf = null;
        }
        jSONObject2.put("room_id", lValueOf);
        if (iRoomState != null && iRoomState.isPortrait()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        jSONObject2.put("screen_type", str);
        if (iRoomState != null && (reportParams3 = iRoomState.getReportParams()) != null) {
            str2 = reportParams3.get("enter_from_merge");
        } else {
            str2 = null;
        }
        jSONObject2.put("enter_from_merge", str2);
        if (iRoomState != null && (reportParams2 = iRoomState.getReportParams()) != null) {
            str3 = reportParams2.get("enter_method");
        } else {
            str3 = null;
        }
        jSONObject2.put("enter_method", str3);
        if (iRoomState != null && (reportParams = iRoomState.getReportParams()) != null) {
            str4 = reportParams.get("action_type");
        } else {
            str4 = null;
        }
        jSONObject2.put("action_type", str4);
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.get(next));
            }
        }
        jSONObject2.put("live_time", System.currentTimeMillis() - C928910aAg.LIZ);
        c19ejLIZ.LIZ(jSONObject2);
        c19ejLIZ.LJI();
        if (Intrinsics.areEqual(label, "click")) {
            ISendTrackService iSendTrackServiceLJIIIIZZ = C21400218iD.LJIIIIZZ();
            C1484910odS clickTrackUrlList = liveAdItemLIZIZ.getClickTrackUrlList();
            if (clickTrackUrlList != null) {
                urlModel = new UrlModel();
                urlModel.setUri(clickTrackUrlList.LIZ());
                urlModel.setUrlList(clickTrackUrlList.LIZIZ());
            }
            ((SendTrackServiceImpl) iSendTrackServiceLJIIIIZZ).LJ(urlModel, liveAdItemLIZIZ.getLogExtra(), liveAdItemLIZIZ.getCreativeId());
        }
    }
}
