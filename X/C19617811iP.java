package X;

import com.bytedance.android.gamecp.business.GamePlatformType;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS71S1000000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11iP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19617811iP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final Integer num, String str, String str2, final Boolean bool, String str3, String str4) {
        String str5;
        String str6;
        Long roomId;
        String ownerUserId;
        int iHashCode;
        Function1<Map<String, String>, Unit> function1 = new Function1<Map<String, String>, Unit>() { // from class: com.bytedance.android.gamecp.business.track.GamePromoteOrderTrack$trackOrderClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String str7;
                Integer num2;
                Map<String, String> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                Boolean bool2 = bool;
                Boolean bool3 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool2, bool3)) {
                    str7 = ProfileManager.VERSION;
                } else {
                    str7 = "0";
                }
                it.put("is_benefit", str7);
                if (Intrinsics.areEqual(bool, bool3) && (num2 = num) != null) {
                    it.put("num_benefit", num2.toString());
                }
                return Unit.INSTANCE;
            }
        };
        if (str3 == null || ((iHashCode = str3.hashCode()) == -1898123339 ? !str3.equals("tab_comment") : !(iHashCode == -1615346206 ? str3.equals("tab_welfare") : iHashCode == 1547058068 && str3.equals("tab_game_detail")))) {
            str5 = str3;
        } else {
            str5 = "book_detail";
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", str5), TuplesKt.to("game_ad_type", str4), TuplesKt.to("user_id", C19603311g4.LIZJ()), TuplesKt.to("game_name", str), TuplesKt.to("game_id", str2));
        function1.invoke(mapMutableMapOf);
        String idStr = null;
        GameDetailTrackV2.LJII("livesdk_game_promote_user_game_book", mapMutableMapOf, null);
        if (Intrinsics.areEqual(str3, "tab_game_detail")) {
            str6 = "card_booking_button_detail";
        } else if (!Intrinsics.areEqual(str3, "game_ad")) {
            return;
        } else {
            str6 = "card_booking_button";
        }
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ != null) {
            roomId = roomLIZJ.getRoomId();
        } else {
            roomId = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (roomLIZJ != null) {
            ownerUserId = roomLIZJ.getOwnerUserId();
        } else {
            ownerUserId = null;
        }
        jSONObject.putOpt("anchor_id", ownerUserId);
        if (roomLIZJ != null) {
            idStr = roomLIZJ.getIdStr();
        }
        jSONObject.putOpt("room_id", idStr);
        jSONObject.putOpt("game_name", String.valueOf(str));
        jSONObject.putOpt("game_id", String.valueOf(str2));
        C19552811Vb.LJFF("click", str6, roomId, jSONObject, true);
    }

    public static void LIZ(Long l, C19617911iQ trackData, int i, boolean z, String tabList, String str, GamePlatformType gamePlatformType) {
        Object obj;
        long jLongValue;
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(gamePlatformType, "gamePlatformType");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("enter_from", trackData.LIZ);
        pairArr[1] = TuplesKt.to("coupon_type", trackData.LIZIZ);
        pairArr[2] = TuplesKt.to("page_type", trackData.LIZJ);
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("is_book", obj);
        C19621011iv c19621011iv = GameStageType.Companion;
        Integer numValueOf = Integer.valueOf(i);
        c19621011iv.getClass();
        if (C19621011iv.LIZ(numValueOf) == GameStageType.RESERVATION) {
            str2 = "0";
        }
        pairArr[4] = TuplesKt.to("online_or_not", str2);
        pairArr[5] = TuplesKt.to("tab_list", tabList);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        mapMutableMapOf.put("duration", String.valueOf((jCurrentTimeMillis - jLongValue) / 1000));
        if (gamePlatformType == GamePlatformType.MOBILE_GAME) {
            if (str == null) {
                str = "";
            }
            C19552811Vb.LIZ(str, mapMutableMapOf, new ALambdaS71S1000000_20("livesdk_game_promote_user_promote_detail_duration", 1));
            return;
        }
        GameDetailTrackV2.LJII("livesdk_game_promote_user_promote_detail_duration", mapMutableMapOf, null);
    }
}
