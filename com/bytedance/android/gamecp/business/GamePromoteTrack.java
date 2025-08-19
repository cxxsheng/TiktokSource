package com.bytedance.android.gamecp.business;

import X.C0A9T;
import X.C11U6;
import X.C1627510sLS;
import X.C183P;
import X.C19545211Sd;
import X.C19548611Tl;
import X.C19552811Vb;
import X.C19602311fu;
import X.C19602411fv;
import X.C19603311g4;
import X.C19617511iM;
import X.C456990HpG;
import X.InterfaceC19642211mL;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.bytedance.android.gamecp.base.Result;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.android.gamecp.business.props.info.PropDetailInfo;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GamePromoteTrack {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJI(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 5 ? i != 6 ? i != 7 ? "" : "update" : "launch" : "retry" : "install" : "continue_download" : "pause_download" : "download";
    }

    public static int LJII() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        if (!(c1627510sLSLJFF instanceof C19617511iM)) {
            c1627510sLSLJFF = null;
        }
        C19617511iM c19617511iM = (C19617511iM) c1627510sLSLJFF;
        if (c19617511iM != null) {
            return c19617511iM.e;
        }
        return 0;
    }

    public static String LJIIIZ() {
        InterfaceC19642211mL interfaceC19642211mLUser;
        String currentUserId;
        IHostUserService userService = HostProxy.getHostService().getUserService();
        if (userService != null && (interfaceC19642211mLUser = userService.user()) != null && (currentUserId = interfaceC19642211mLUser.getCurrentUserId()) != null) {
            return currentUserId;
        }
        return null;
    }

    public static void LIZJ(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZIZ(linkedHashMap);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            logMap.put(entry.getKey(), entry.getValue());
        }
    }

    public static String LJ(C19545211Sd c19545211Sd) {
        Long l;
        int i;
        String str = null;
        if (c19545211Sd != null) {
            l = c19545211Sd.LJJJIL;
        } else {
            l = null;
        }
        if (!C11U6.LJII(l)) {
            if (c19545211Sd != null) {
                str = c19545211Sd.LJFF;
            }
            if (Intrinsics.areEqual(str, "game_ad")) {
                return "view";
            }
            return "grayed";
        }
        if (c19545211Sd != null) {
            i = c19545211Sd.LJJZZIII;
        } else {
            i = 0;
        }
        return LJI(i);
    }

    public static String LJFF(String couponType) {
        Intrinsics.checkNotNullParameter(couponType, "couponType");
        switch (couponType.hashCode()) {
            case 49:
                if (!couponType.equals(ProfileManager.VERSION)) {
                    return "";
                }
                return "general";
            case 50:
                if (!couponType.equals("2")) {
                    return "";
                }
                return "direct";
            case 51:
                if (!couponType.equals("3")) {
                    return "";
                }
                return "first";
            default:
                return "";
        }
    }

    public static void LIZIZ(Map logMap) {
        Object obj;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C19548611Tl c19548611TlLIZIZ = C11U6.LIZIZ();
        boolean zLIZLLL = c19548611TlLIZIZ.LIZLLL();
        String str = "2";
        String str2 = ProfileManager.VERSION;
        if (!zLIZLLL) {
            obj = "2";
        } else {
            obj = ProfileManager.VERSION;
        }
        logMap.put("pure_mode", obj);
        if (c19548611TlLIZIZ.LIZJ()) {
            str = ProfileManager.VERSION;
        }
        logMap.put("pure_enhanced_mode", str);
        logMap.put("os", c19548611TlLIZIZ.LIZIZ());
        String strLIZ = c19548611TlLIZIZ.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        logMap.put("harmony_display_version", strLIZ);
        if (!C456990HpG.LIZ(HostProxy.getHostService().getHostContext().getAppContext())) {
            str2 = "0";
        }
        logMap.put("is_grant_permission", str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2 A[Catch: all -> 0x0112, TryCatch #0 {all -> 0x0112, blocks: (B:54:0x00d9, B:56:0x00e2, B:57:0x00e4, B:59:0x00eb, B:60:0x00ed, B:62:0x00f4, B:63:0x00f6, B:51:0x00d2), top: B:70:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00eb A[Catch: all -> 0x0112, TryCatch #0 {all -> 0x0112, blocks: (B:54:0x00d9, B:56:0x00e2, B:57:0x00e4, B:59:0x00eb, B:60:0x00ed, B:62:0x00f4, B:63:0x00f6, B:51:0x00d2), top: B:70:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f4 A[Catch: all -> 0x0112, TryCatch #0 {all -> 0x0112, blocks: (B:54:0x00d9, B:56:0x00e2, B:57:0x00e4, B:59:0x00eb, B:60:0x00ed, B:62:0x00f4, B:63:0x00f6, B:51:0x00d2), top: B:70:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0023 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(X.C19545211Sd r20) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.GamePromoteTrack.LJIIJ(X.11Sd):void");
    }

    public static void LJIILL(C19545211Sd c19545211Sd, String clickPosition) throws JSONException {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
        JSONObject jSONObjectLIZJ = DownloadInfoFactory.LIZJ(c19545211Sd);
        jSONObjectLIZJ.put("click_position", clickPosition);
        Map mapLJ = C19552811Vb.LJ(jSONObjectLIZJ);
        LIZJ(mapLJ);
        C19552811Vb.LJII("download_block_pop_click", false, mapLJ, new String[0]);
    }

    public static void LJIILLIIL(C19545211Sd c19545211Sd, String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
        JSONObject jSONObjectLIZJ = DownloadInfoFactory.LIZJ(c19545211Sd);
        jSONObjectLIZJ.put("result", result);
        Map mapLJ = C19552811Vb.LJ(jSONObjectLIZJ);
        LIZJ(mapLJ);
        C19552811Vb.LJII("download_block_login_result", false, mapLJ, new String[0]);
    }

    public static void LJIIZILJ(C19545211Sd c19545211Sd, String blockReason) {
        Intrinsics.checkNotNullParameter(blockReason, "blockReason");
        DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
        JSONObject jSONObjectLIZJ = DownloadInfoFactory.LIZJ(c19545211Sd);
        jSONObjectLIZJ.put("block_reason", blockReason);
        Map mapLJ = C19552811Vb.LJ(jSONObjectLIZJ);
        LIZJ(mapLJ);
        C19552811Vb.LJII("download_block", false, mapLJ, new String[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJIIIIZZ(com.bytedance.android.gamecp.business.props.info.PropDetailInfo r10, java.util.Map r11) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.GamePromoteTrack.LJIIIIZZ(com.bytedance.android.gamecp.business.props.info.PropDetailInfo, java.util.Map):java.util.Map");
    }

    public static void LJIIJJI(PropDetailInfo propDetailInfo, String status, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(status, "status");
        Map mapLJIIIIZZ = LJIIIIZZ(propDetailInfo, params);
        mapLJIIIIZZ.put("status", status);
        C19602411fv.LIZIZ(false, LJII(), "livesdk_gcom_user_id_verifiy_result_show", mapLJIIIIZZ, null);
    }

    public static void LJIIL(PropDetailInfo propDetailInfo, String str, Map params) {
        C0A9T c0a9t;
        String str2;
        Intrinsics.checkNotNullParameter(params, "params");
        Map mapLJIIIIZZ = LJIIIIZZ(propDetailInfo, params);
        if (propDetailInfo != null && (c0a9t = propDetailInfo.f) != null && (str2 = c0a9t.b) != null && str2.length() > 0) {
            mapLJIIIIZZ.put("user_game_id", str2);
        }
        if (str != null && str.length() > 0) {
            mapLJIIIIZZ.put("add_from", str);
        }
        C19602411fv.LIZIZ(false, LJII(), "livesdk_gcom_user_order_enter_id_show", mapLJIIIIZZ, null);
    }

    public static void LJIILIIL(PropDetailInfo propDetailInfo, String str, Integer num, String str2) {
        String str3;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("user_id", LJIIIZ());
        String str4 = null;
        if (propDetailInfo != null) {
            str3 = propDetailInfo.a;
        } else {
            str3 = null;
        }
        pairArr[1] = TuplesKt.to("game_id", str3);
        if (propDetailInfo != null) {
            str4 = propDetailInfo.b;
        }
        pairArr[2] = TuplesKt.to("game_name", str4);
        pairArr[3] = TuplesKt.to("enter_from", str);
        pairArr[4] = TuplesKt.to("coupon_id", str2);
        LJIJI("livesdk_gcom_coupon_card_select_confirm", MapsKt__MapsKt.mutableMapOf(pairArr), str, num);
    }

    public static void LJIJI(String str, Map map, String str2, Integer num) {
        if (num != null && num.intValue() == 2) {
            if (Intrinsics.areEqual(str2, "activity")) {
                C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
                if (!(c1627510sLSLJFF instanceof C19602311fu)) {
                    c1627510sLSLJFF = null;
                }
                C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
                if (c19602311fu == null) {
                    c19602311fu = (C19602311fu) C183P.LIZ(AFLambdaS337S0000000_39.get$arr$(15)).getFirst();
                    c19602311fu.share();
                }
                c19602311fu.C = (String) map.get("enter_from");
            }
            C19602411fv.LIZIZ(false, 2, str, map, null);
            return;
        }
        C19602411fv.LIZIZ(false, LJII(), str, map, null);
    }

    public static void LJIJ(Result result, String str, String str2, int i, Map map) {
        Intrinsics.checkNotNullParameter(result, "result");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", String.valueOf(result.getValue())), TuplesKt.to("logId", str), TuplesKt.to(MiPushMessage.KEY_EXTRA, str2), TuplesKt.to("code", String.valueOf(i)));
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        C19552811Vb.LJI("gamecp_get_download_result", new String[]{"Room", "PageSourceLog"}, mapMutableMapOf);
    }

    public static void LIZ(int i, String str, String str2, String str3, String str4, String str5) {
        C19552811Vb.LJI("livesdk_game_promote_anchor_download", new String[]{"Room", "PageSourceLog"}, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_name", String.valueOf(str)), TuplesKt.to("game_id", String.valueOf(str2)), TuplesKt.to("prorate_min", String.valueOf(str3)), TuplesKt.to("prorate_max", String.valueOf(str4)), TuplesKt.to("status", LJI(i)), TuplesKt.to("enter_from", "promote_detail"), TuplesKt.to("anchor_id", C19603311g4.LIZJ()), TuplesKt.to("live_type", C19603311g4.LIZ()), TuplesKt.to("game_rating", str5)));
    }

    public static void LJIILJJIL(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, Long l) {
        Object obj;
        String str7;
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("game_id", str);
        pairArr[1] = TuplesKt.to("game_name", str2);
        pairArr[2] = TuplesKt.to("prop_id", str3);
        pairArr[3] = TuplesKt.to("prop_name", str4);
        pairArr[4] = TuplesKt.to("enter_from", str5);
        Boolean bool3 = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(bool, bool3);
        String str8 = ProfileManager.VERSION;
        if (!zAreEqual) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[5] = TuplesKt.to("is_discount", obj);
        if (!Intrinsics.areEqual(bool2, bool3)) {
            str8 = "0";
        }
        pairArr[6] = TuplesKt.to("is_introduce", str8);
        if (l != null && l.longValue() == 2) {
            str7 = "cdkey";
        } else {
            str7 = "direct";
        }
        pairArr[7] = TuplesKt.to("prop_type", str7);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str6 != null && str6.length() > 0) {
            mapMutableMapOf.put("all_props_from", str6);
        }
        C19552811Vb.LJI("livesdk_gcom_user_purchase_click", new String[]{"Room", "PageSourceLog"}, mapMutableMapOf);
    }

    public static void LIZLLL(String str, String str2, boolean z, String str3, String str4, String str5, int i, boolean z2, String str6, String str7, Long l, String str8, String str9, String couponType, String str10, Boolean bool, Integer num, String str11, String str12, String traceId, String str13, long j, String str14, int i2) {
        Object obj;
        Object obj2;
        int iIntValue;
        String str15 = str13;
        String str16 = str12;
        Boolean bool2 = bool;
        String str17 = str10;
        String str18 = str11;
        String str19 = str14;
        String str20 = str9;
        String str21 = str8;
        if ((i2 & 2048) != 0) {
            l = 0L;
        }
        if ((i2 & 4096) != 0) {
            str21 = "";
        }
        if ((i2 & 8192) != 0) {
            str20 = "";
        }
        if ((32768 & i2) != 0) {
            str17 = "";
        }
        if ((65536 & i2) != 0) {
            bool2 = Boolean.FALSE;
        }
        if ((262144 & i2) != 0) {
            num = 0;
        }
        if ((524288 & i2) != 0) {
            str18 = null;
        }
        if ((1048576 & i2) != 0) {
            str16 = "";
        }
        if ((4194304 & i2) != 0) {
            str15 = "";
        }
        if ((i2 & ViewCompat.MEASURED_STATE_TOO_SMALL) != 0) {
            str19 = "false";
        }
        Intrinsics.checkNotNullParameter(couponType, "couponType");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        if (!Intrinsics.areEqual("game_ad", str4)) {
            Pair[] pairArr = new Pair[19];
            pairArr[0] = TuplesKt.to("game_name", str);
            pairArr[1] = TuplesKt.to("enter_from", str4);
            pairArr[2] = TuplesKt.to("start_page", str5);
            String str22 = "0";
            Object obj3 = "0";
            if (z) {
                str22 = ProfileManager.VERSION;
            }
            pairArr[3] = TuplesKt.to("is_introduce", str22);
            pairArr[4] = TuplesKt.to("show_type", str3);
            if (z2) {
                obj = obj3;
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[5] = TuplesKt.to("user_type", obj);
            pairArr[6] = TuplesKt.to("status", LJI(i));
            pairArr[7] = TuplesKt.to("game_id", str2);
            pairArr[8] = TuplesKt.to("game_ad_type", ProfileManager.VERSION);
            pairArr[9] = TuplesKt.to("user_id", LJIIIZ());
            pairArr[10] = TuplesKt.to("package_anchor_id", str6);
            pairArr[11] = TuplesKt.to("game_rating", str21);
            pairArr[12] = TuplesKt.to("game_rating_from_comment", str20);
            pairArr[13] = TuplesKt.to("if_clear_mode", HostProxy.getHostService().getLiveService().getIfClearModeValueWithClick());
            pairArr[14] = TuplesKt.to("coupon_type", couponType);
            pairArr[15] = TuplesKt.to("package_size", str16);
            pairArr[16] = TuplesKt.to("trace_id", traceId);
            pairArr[17] = TuplesKt.to("duration", String.valueOf(j));
            pairArr[18] = TuplesKt.to("is_auto_download", str19);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            mapMutableMapOf.put("promote_detail_tab", str17);
            if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                obj2 = ProfileManager.VERSION;
            } else {
                obj2 = obj3;
            }
            mapMutableMapOf.put("is_fullscreen", obj2);
            if (!TextUtils.isEmpty(str7)) {
                if (!Intrinsics.areEqual(str7, "pass")) {
                    obj3 = ProfileManager.VERSION;
                }
                mapMutableMapOf.put("is_risk", obj3);
            }
            if (TextUtils.equals(str4, "game_ad")) {
                mapMutableMapOf.put("total_download_cnt", String.valueOf(l));
            }
            if (!TextUtils.isEmpty(str18)) {
                mapMutableMapOf.put("is_task", str18);
            }
            int currentScene = HostProxy.getHostService().getLiveService().getCurrentScene();
            if (currentScene != 4) {
                if (currentScene != 5) {
                    if (currentScene != 12) {
                        switch (currentScene) {
                            case 8:
                                mapMutableMapOf.put("function_type", "radio");
                                break;
                            case 9:
                                mapMutableMapOf.put("function_type", "ktv");
                                break;
                            case 10:
                                mapMutableMapOf.put("function_type", "watch");
                                break;
                        }
                    } else {
                        mapMutableMapOf.put("function_type", "party");
                    }
                } else {
                    mapMutableMapOf.put("function_type", "radio");
                    if (HostProxy.getHostService().getLiveService().isEqualOnVoice()) {
                        mapMutableMapOf.put("function_type", "party");
                    }
                }
            } else {
                mapMutableMapOf.put("function_type", "audience");
            }
            if (!TextUtils.isEmpty(str15)) {
                try {
                    JSONObject jSONObject = new JSONObject(str15);
                    mapMutableMapOf.put("benefit_detail_scene", jSONObject.optString("benefit_detail_scene"));
                    mapMutableMapOf.put("benefit_detail_type", jSONObject.optString("benefit_detail_type"));
                    mapMutableMapOf.put("benefit_content", jSONObject.optString("benefit_content"));
                    mapMutableMapOf.put("benefit_id", jSONObject.optString("benefit_id"));
                    mapMutableMapOf.put("benefit_extra", jSONObject.optString("benefit_extra"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam46", "pugipac1trad", "java/lang/Exception", ProfileManager.VERSION);
                    GameCPLogger.LIZIZ("", String.valueOf(e.getMessage()));
                }
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            C19602411fv.LIZIZ(false, iIntValue, "livesdk_game_promote_user_download", mapMutableMapOf, null);
        }
    }
}
