package X;

import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19FB, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19FB {
    @JvmStatic
    public static void LIZ(String label, IRoomState roomState) {
        Long lValueOf;
        String strLJIILIIL;
        String str;
        Map<String, C19FN> cardsInfo;
        C19FN c19fn;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(roomState, "roomState");
        LiveAdItem liveAdItemLIZIZ = C19FO.LIZ.LIZIZ(C1233110i5K.LIZ(roomState.getRoomId()));
        Long lValueOf2 = null;
        if (liveAdItemLIZIZ != null && (cardsInfo = liveAdItemLIZIZ.getCardsInfo()) != null && (c19fn = cardsInfo.get("6")) != null) {
            lValueOf = Long.valueOf(c19fn.LJIIIIZZ());
            strLJIILIIL = c19fn.LJIILIIL();
            lValueOf2 = Long.valueOf(c19fn.LJIIIZ());
        } else {
            lValueOf = null;
            strLJIILIIL = null;
        }
        boolean zIsPortrait = roomState.isPortrait();
        C19EJ c19ejLIZ = C19EK.LIZ();
        c19ejLIZ.LIZ = "live_ad";
        c19ejLIZ.LIZIZ = label;
        c19ejLIZ.LIZIZ(lValueOf);
        c19ejLIZ.LIZLLL(strLJIILIIL);
        c19ejLIZ.LIZJ(lValueOf2);
        c19ejLIZ.LJFF("icon");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("anchor_id", roomState.getRoomAnchorId());
        jSONObject.put("room_id", roomState.getRoomId());
        if (zIsPortrait) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        jSONObject.put("screen_type", str);
        jSONObject.put("enter_from_merge", C21296618Ft.LIZIZ(roomState));
        jSONObject.put("enter_method", C21296618Ft.LIZJ(roomState));
        jSONObject.put("action_type", C21296618Ft.LIZ(roomState));
        jSONObject.put("live_time", System.currentTimeMillis() - C928910aAg.LIZ);
        jSONObject.put("icon_type", "windmill");
        c19ejLIZ.LIZ(jSONObject);
        c19ejLIZ.LJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x019d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01ae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021e  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r23, com.bytedance.android.livesdkapi.room.state.IRoomState r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19FB.LIZIZ(java.lang.String, com.bytedance.android.livesdkapi.room.state.IRoomState, java.lang.String):void");
    }
}
