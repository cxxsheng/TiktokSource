package X;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.service.SendTrackServiceImpl;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19FA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19FA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String label, String refer, C19FN c19fn, IRoomState iRoomState, String str, int i) throws JSONException, NumberFormatException {
        Long lValueOf;
        String strLJIILIIL;
        Long lValueOf2;
        String ownerUserIdString;
        Long lValueOf3;
        String str2;
        String str3;
        String str4;
        String str5;
        UrlModel urlModel;
        long jLJIIIIZZ;
        C1484910odS c1484910odSLJ;
        String strLIZLLL;
        Map<String, String> reportParams;
        Map<String, String> reportParams2;
        Map<String, String> reportParams3;
        String strLJIILIIL2 = null;
        if ((i & 16) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        if (C21296618Ft.LIZLLL(iRoomState)) {
            Room roomLJII = LiveAdOuterService.LJIIL().LJII();
            C19EJ c19ejLIZ = C19EK.LIZ();
            c19ejLIZ.LIZ = "live_ad";
            c19ejLIZ.LIZIZ = label;
            if (c19fn != null) {
                lValueOf = Long.valueOf(c19fn.LJIIIIZZ());
            } else {
                lValueOf = null;
            }
            c19ejLIZ.LIZIZ(lValueOf);
            if (c19fn != null) {
                strLJIILIIL = c19fn.LJIILIIL();
            } else {
                strLJIILIIL = null;
            }
            c19ejLIZ.LIZLLL(strLJIILIIL);
            if (c19fn != null) {
                lValueOf2 = Long.valueOf(c19fn.LJIIIZ());
            } else {
                lValueOf2 = null;
            }
            c19ejLIZ.LIZJ(lValueOf2);
            c19ejLIZ.LJFF(refer);
            JSONObject jSONObject = new JSONObject();
            UserIdCompat.Companion companion = UserIdCompat.Companion;
            if (roomLJII != null) {
                ownerUserIdString = roomLJII.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            jSONObject.put("anchor_id", companion.toAwemeUserId(ownerUserIdString));
            if (roomLJII != null) {
                lValueOf3 = Long.valueOf(roomLJII.getId());
            } else {
                lValueOf3 = null;
            }
            jSONObject.put("room_id", lValueOf3);
            if (iRoomState != null && iRoomState.isPortrait()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            jSONObject.put("screen_type", str2);
            if (iRoomState != null && (reportParams3 = iRoomState.getReportParams()) != null) {
                str3 = reportParams3.get("enter_from_merge");
            } else {
                str3 = null;
            }
            jSONObject.put("enter_from_merge", str3);
            if (iRoomState != null && (reportParams2 = iRoomState.getReportParams()) != null) {
                str4 = reportParams2.get("enter_method");
            } else {
                str4 = null;
            }
            jSONObject.put("enter_method", str4);
            if (iRoomState != null && (reportParams = iRoomState.getReportParams()) != null) {
                str5 = reportParams.get("action_type");
            } else {
                str5 = null;
            }
            jSONObject.put("action_type", str5);
            if (str != null && str.length() > 0) {
                jSONObject.put("fail_reason", str);
                if (c19fn != null) {
                    strLIZLLL = c19fn.LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = c19fn.LIZJ();
                    }
                } else {
                    strLIZLLL = null;
                }
                jSONObject.put("card_url", strLIZLLL);
            }
            jSONObject.put("live_time", System.currentTimeMillis() - C928910aAg.LIZ);
            jSONObject.put("track_type", "auto");
            jSONObject.put("track_scene", "live_card");
            jSONObject.put("icon_type", "windmill");
            c19ejLIZ.LIZ(jSONObject);
            c19ejLIZ.LJI();
            if (Intrinsics.areEqual(label, "click")) {
                ISendTrackService iSendTrackServiceLJIIIIZZ = C21400218iD.LJIIIIZZ();
                if (c19fn != null && (c1484910odSLJ = c19fn.LJ()) != null) {
                    urlModel = new UrlModel();
                    urlModel.setUri(c1484910odSLJ.LIZ());
                    urlModel.setUrlList(c1484910odSLJ.LIZIZ());
                } else {
                    urlModel = null;
                }
                if (c19fn != null) {
                    jLJIIIIZZ = c19fn.LJIIIIZZ();
                    strLJIILIIL2 = c19fn.LJIILIIL();
                } else {
                    jLJIIIIZZ = 0;
                }
                ((SendTrackServiceImpl) iSendTrackServiceLJIIIIZZ).LJ(urlModel, strLJIILIIL2, jLJIIIIZZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r14, java.lang.String r15, X.C19FN r16, com.bytedance.android.livesdkapi.room.state.IRoomState r17, java.lang.String r18, boolean r19, java.lang.String r20, int r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19FA.LIZIZ(java.lang.String, java.lang.String, X.19FN, com.bytedance.android.livesdkapi.room.state.IRoomState, java.lang.String, boolean, java.lang.String, int):void");
    }
}
