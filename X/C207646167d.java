package X;

import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.HashMap;

/* renamed from: X.167d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207646167d {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0343 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0247  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.poi.model.PoiBundle LIZ(android.content.Intent r59) {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207646167d.LIZ(android.content.Intent):com.ss.android.ugc.aweme.poi.model.PoiBundle");
    }

    public static void LIZJ(PoiBundle poiBundle, Intent intent) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String str;
        String str2;
        String str3;
        String str4 = "";
        if (intent == null || (stringExtra = intent.getStringExtra("poi_backend_type")) == null) {
            stringExtra = "";
        }
        if (C028N.LIZ(stringExtra) && poiBundle != null && (((str3 = poiBundle.backendType) == null || str3.length() == 0) && poiBundle != null)) {
            poiBundle.backendType = stringExtra;
        }
        if (intent == null || (stringExtra2 = intent.getStringExtra("biz_code")) == null) {
            stringExtra2 = "";
        }
        if (C028N.LIZ(stringExtra2) && poiBundle != null && (((str2 = poiBundle.bizCode) == null || str2.length() == 0) && poiBundle != null)) {
            poiBundle.bizCode = stringExtra2;
        }
        if (intent == null || (stringExtra3 = intent.getStringExtra("enter_from")) == null) {
            stringExtra3 = "";
        }
        if (C028N.LIZ(stringExtra3) && poiBundle != null && (((str = poiBundle.from) == null || str.length() == 0) && poiBundle != null)) {
            poiBundle.from = stringExtra3;
        }
        if (intent != null && (stringExtra4 = intent.getStringExtra("forward_params")) != null) {
            str4 = stringExtra4;
        }
        if (C028N.LIZ(str4) && poiBundle != null) {
            String str5 = poiBundle.forwardParams;
            if ((str5 == null || str5.length() == 0) && poiBundle != null) {
                poiBundle.forwardParams = str4;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Object LIZIZ(PoiBundle poiBundle, String str) {
        HashMap<String, String> map;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        HashMap<String, String> map4;
        HashMap<String, String> map5;
        HashMap<String, String> map6;
        try {
            if (C028N.LIZ(str) && poiBundle != null && str != null) {
                int i = 1;
                switch (str.hashCode()) {
                    case -2024591524:
                        if (str.equals("sort_id")) {
                            return poiBundle.sortId;
                        }
                        break;
                    case -2012801195:
                        if (!str.equals("log_extra") || (map = poiBundle.adParams) == null) {
                            return null;
                        }
                        return map.get("log_extra");
                    case -1856473217:
                        if (str.equals("external_bdp_log")) {
                            return poiBundle.externalBdpLog;
                        }
                        break;
                    case -1807755978:
                        if (str.equals("request_params")) {
                            return poiBundle.requestParams;
                        }
                        break;
                    case -1715103554:
                        if (str.equals("show_groupon_model_view")) {
                            if (!poiBundle.isGrouponAnchor) {
                                i = 0;
                            }
                            return Integer.valueOf(i);
                        }
                        break;
                    case -1661555648:
                        if (str.equals("forward_params")) {
                            return poiBundle.forwardParams;
                        }
                        break;
                    case -1660546362:
                        if (str.equals("poi_map_card_show_id")) {
                            return poiBundle.poiMapCardShowId;
                        }
                        break;
                    case -1638066887:
                        if (str.equals("carry_extra_params")) {
                            return poiBundle.carryExtraParams;
                        }
                        break;
                    case -1599390983:
                        if (str.equals("previous_enter_from")) {
                            return poiBundle.previousEnterFrom;
                        }
                        break;
                    case -1579089965:
                        if (str.equals("scroll_to_subview")) {
                            return poiBundle.scrollToSubview;
                        }
                        break;
                    case -1558128114:
                        if (str.equals("life_bdx_tag")) {
                            return poiBundle.lifeBdxTag;
                        }
                        break;
                    case -1512022125:
                        if (str.equals("aweme_id")) {
                            return poiBundle.realAwemeId;
                        }
                        break;
                    case -1399630957:
                        if (!str.equals("spu_platform_sources")) {
                            return null;
                        }
                        return Integer.valueOf(poiBundle.spuPlatformSources);
                    case -1199229282:
                        if (str.equals("trace_session_id")) {
                            return poiBundle.prePageEnterId;
                        }
                        break;
                    case -1195408547:
                        if (str.equals("sticker_id")) {
                            return poiBundle.sticker;
                        }
                        break;
                    case -1152230954:
                        if (!str.equals("ad_type") || (map2 = poiBundle.adParams) == null) {
                            return null;
                        }
                        return map2.get("ad_type");
                    case -1111127272:
                        if (!str.equals("source_aid")) {
                            return null;
                        }
                        return poiBundle.awemeid;
                    case -907155211:
                        if (str.equals("tab_name")) {
                            return poiBundle.tabName;
                        }
                        break;
                    case -907036010:
                        if (str.equals("tab_rank")) {
                            return Integer.valueOf(poiBundle.tabRank);
                        }
                        break;
                    case -881390075:
                        if (str.equals("tab_id")) {
                            return poiBundle.tabId;
                        }
                        break;
                    case -831224811:
                        if (str.equals("ad_extra_data")) {
                            return poiBundle.adExtraData;
                        }
                        break;
                    case -818786127:
                        if (str.equals("enter_from")) {
                            return poiBundle.from;
                        }
                        break;
                    case -763853694:
                        if (str.equals("tag_show")) {
                            return poiBundle.tagShow;
                        }
                        break;
                    case -685906904:
                        if (str.equals("enter_method")) {
                            String str2 = poiBundle.enterMethod;
                            if (str2 != null && str2.length() != 0) {
                                i = 0;
                            }
                            if (i != 0) {
                                return poiBundle.clickMethod;
                            }
                            return poiBundle.enterMethod;
                        }
                        break;
                    case -504857758:
                        if (str.equals("enter_source")) {
                            return poiBundle.enterSource;
                        }
                        break;
                    case -368673156:
                        if (str.equals("groupon_modal_url")) {
                            return poiBundle.modalViewUrl;
                        }
                        break;
                    case -358273109:
                        if (!str.equals("creative_id") || (map3 = poiBundle.adParams) == null) {
                            return null;
                        }
                        return map3.get("creative_id");
                    case -318184504:
                        if (str.equals("preview")) {
                            if (poiBundle.isPreviewMode) {
                                return ProfileManager.VERSION;
                            }
                            return "0";
                        }
                        break;
                    case -278568326:
                        if (str.equals("from_user_id")) {
                            return poiBundle.fromUserId;
                        }
                        break;
                    case -204688730:
                        if (str.equals("ad_creativeid")) {
                            return poiBundle.adCreativeId;
                        }
                        break;
                    case -108550573:
                        if (str.equals("pre_poi_enter_id")) {
                            return poiBundle.prePoiEnterId;
                        }
                        break;
                    case -41830683:
                        if (str.equals("anchor_id")) {
                            return poiBundle.anchorId;
                        }
                        break;
                    case 3355:
                        if (str.equals("id")) {
                            return poiBundle.poiId;
                        }
                        break;
                    case 17792474:
                        if (str.equals("poi_backend_type")) {
                            return poiBundle.backendType;
                        }
                        break;
                    case 80559620:
                        if (str.equals("from_page")) {
                            return poiBundle.previousFromPage;
                        }
                        break;
                    case 95205214:
                        if (!str.equals("extra_session_params") || (map4 = poiBundle.extraSessionParams) == null) {
                            return null;
                        }
                        return C02A7.LIZIZ(map4);
                    case 112359031:
                        if (str.equals("challenge_id")) {
                            return poiBundle.challengeId;
                        }
                        break;
                    case 188761248:
                        if (str.equals("life_extra_info")) {
                            return poiBundle.lifeExtraInfo;
                        }
                        break;
                    case 358994092:
                        if (!str.equals("groupon_product_id")) {
                            return null;
                        }
                        return poiBundle.grouponProductId;
                    case 359733187:
                        if (str.equals("service_icon")) {
                            return Integer.valueOf(poiBundle.serviceIcon);
                        }
                        break;
                    case 360082052:
                        if (str.equals("service_type")) {
                            return poiBundle.serviceType;
                        }
                        break;
                    case 403563039:
                        if (str.equals("outer_group_id")) {
                            return poiBundle.outerGroupId;
                        }
                        break;
                    case 412893118:
                        if (str.equals("ad_groupid")) {
                            return poiBundle.adGroupId;
                        }
                        break;
                    case 452293647:
                        if (str.equals("poi_type")) {
                            return poiBundle.poiType;
                        }
                        break;
                    case 482585157:
                        if (str.equals("scroll_offset")) {
                            return Integer.valueOf(poiBundle.scrollOffset);
                        }
                        break;
                    case 502589089:
                        if (str.equals("content_source")) {
                            return poiBundle.contentSource;
                        }
                        break;
                    case 506361563:
                        if (!str.equals("group_id")) {
                            return null;
                        }
                        return poiBundle.awemeid;
                    case 697094214:
                        if (str.equals("show_ironman_modal_view")) {
                            if (!poiBundle.isMiniShowAnchor) {
                                i = 0;
                            }
                            return Integer.valueOf(i);
                        }
                        break;
                    case 716462122:
                        if (str.equals("card_source")) {
                            if (poiBundle.hasActivity) {
                                return ProfileManager.VERSION;
                            }
                            return "0";
                        }
                        break;
                    case 726831056:
                        if (str.equals("from_group_id")) {
                            return poiBundle.fromGroupId;
                        }
                        break;
                    case 772103280:
                        if (str.equals("previous_enter_method")) {
                            return poiBundle.previousEnterMethod;
                        }
                        break;
                    case 840255706:
                        if (str.equals("poi_map_page_card_distance_m")) {
                            return poiBundle.poiMapPageCardDistanceM;
                        }
                        break;
                    case 879406521:
                        if (!str.equals("ad_isOtherChannel") || (map5 = poiBundle.adParams) == null) {
                            return null;
                        }
                        return map5.get("is_other_channel");
                    case 894115902:
                        if (str.equals("life_share_ext")) {
                            return poiBundle.lifeShareExt;
                        }
                        break;
                    case 907165803:
                        if (str.equals("scroll_to_component")) {
                            return poiBundle.scrollToComponent;
                        }
                        break;
                    case 1081669168:
                        if (str.equals("attached_activity_id")) {
                            return poiBundle.activityId;
                        }
                        break;
                    case 1248457578:
                        if (str.equals("from_room_id")) {
                            return poiBundle.fromRoomId;
                        }
                        break;
                    case 1277375294:
                        if (str.equals("outer_group_type")) {
                            return poiBundle.outGroupType;
                        }
                        break;
                    case 1278877081:
                        if (str.equals("biz_code")) {
                            return poiBundle.bizCode;
                        }
                        break;
                    case 1364878333:
                        if (str.equals("search_params")) {
                            return poiBundle.searchParams;
                        }
                        break;
                    case 1405149140:
                        if (str.equals("coupon_id")) {
                            return poiBundle.couponId;
                        }
                        break;
                    case 1427797992:
                        if (str.equals("ad_logextra")) {
                            return poiBundle.adLogExtra;
                        }
                        break;
                    case 1475600463:
                        if (str.equals("author_id")) {
                            return poiBundle.authorId;
                        }
                        break;
                    case 1478871264:
                        if (!str.equals("spu_platform_source")) {
                            return null;
                        }
                        return Integer.valueOf(poiBundle.spuPlatformSources);
                    case 1609017170:
                        if (!str.equals("ad_entrance") || (map6 = poiBundle.adParams) == null) {
                            return null;
                        }
                        return map6.get("ad_entrance");
                    case 1753008747:
                        if (!str.equals("product_id")) {
                            return null;
                        }
                        return poiBundle.grouponProductId;
                    case 1883381616:
                        if (str.equals("reply_comment_id")) {
                            return Long.valueOf(poiBundle.replyCommentId);
                        }
                        break;
                    case 1947629410:
                        if (str.equals("tab_scene")) {
                            return poiBundle.tabScene;
                        }
                        break;
                    case 2017970744:
                        if (str.equals("anchor_content_json")) {
                            return poiBundle.anchorContentJson;
                        }
                        break;
                    case 2057662966:
                        if (str.equals("poi_map_trace_session_id")) {
                            return poiBundle.poiMapSessionId;
                        }
                        break;
                    case 2126379083:
                        if (str.equals("to_user_id")) {
                            return poiBundle.toUserId;
                        }
                        break;
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.poi24", "gvafpoibun", "java/lang/Exception", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZIZ(e);
            return null;
        }
    }
}
