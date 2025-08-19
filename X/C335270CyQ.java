package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECAdLogParams;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.shopping.anchorv3.AnchorV3Starter;
import com.bytedance.android.shopping.api.anchorv3.ECLubanData;
import com.bytedance.android.shopping.api.anchorv3.ECSceneTransitionData;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.api.anchorv3.WireFrameSchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0CyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335270CyQ {
    public static JSONObject LIZ(AnchorV3Starter starter) {
        String entranceInfoString;
        String entranceInfoString2;
        JSONObject jSONObject;
        String strOptString;
        String json;
        String sellPoint;
        JSONObject jSONObjectLJIJI;
        String strOptString2;
        String strOptString3;
        Integer intOrNull;
        String strOptString4;
        String enterFrom;
        String strOptString5;
        String strOptString6;
        Integer numValueOf;
        String strOptString7;
        String moduleLabel;
        String strOptString8;
        String strOptString9;
        String strOptString10;
        String strOptString11;
        Integer numValueOf2;
        String strOptString12;
        String qianchuanAB;
        String creativeId;
        Integer numValueOf3;
        String pageId;
        String sourceType;
        String adExtraData;
        String groupId;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String strOptString13;
        String activityId;
        String newSourceId;
        String strOptString14;
        String strOptString15;
        String liveWindowRoomId;
        Integer numValueOf4;
        Integer numValueOf5;
        Integer numValueOf6;
        String iconType;
        Integer panelHeight;
        Integer panelHeightPercent;
        String requestPage;
        String actionType;
        String fractionListenerId;
        String logExtra;
        ECSceneTransitionData sceneTransitionData;
        String enableCommonAdTrack;
        Integer numIsFromAd;
        boolean z;
        String strOptString16;
        WireFrameSchemaInfo wireFrameSchemaInfo;
        String entranceInfoString3;
        Intrinsics.checkNotNullParameter(starter, "starter");
        IEntranceInfo iEntranceInfo = starter.LJJIJIL;
        JSONObject jSONObjectLIZJ = null;
        if (iEntranceInfo != null) {
            entranceInfoString = iEntranceInfo.getEntranceInfoString();
        } else {
            entranceInfoString = null;
        }
        if (entranceInfoString != null) {
            IEntranceInfo iEntranceInfo2 = starter.LJJIJIL;
            if (iEntranceInfo2 != null) {
                entranceInfoString3 = iEntranceInfo2.getEntranceInfoString();
            } else {
                entranceInfoString3 = null;
            }
            jSONObject = StringExtensionsKt.toJSONObject(entranceInfoString3);
        } else {
            starter.LIZJ();
            IEntranceInfo iEntranceInfo3 = starter.LJJIJIL;
            if (iEntranceInfo3 != null) {
                entranceInfoString2 = iEntranceInfo3.getEntranceInfoString();
            } else {
                entranceInfoString2 = null;
            }
            jSONObject = StringExtensionsKt.toJSONObject(entranceInfoString2);
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("product_id", starter.LIZIZ.getProductId());
            jSONObject2.put("promotion_id", starter.LIZIZ.getCurrentPromotionId());
            jSONObject2.put("shop_id", starter.LIZIZ.getShopId());
            JSONObject jSONObject3 = starter.LJIIL;
            if (jSONObject3 == null) {
                strOptString = null;
            } else {
                strOptString = jSONObject3.optString("hot_sale_sku_id");
            }
            jSONObject2.put("hot_sale_sku_id", strOptString);
            jSONObject2.put("product_type", starter.LIZLLL.optString(""));
            jSONObject2.put("cover_img", starter.LIZIZ.getFrameCovImage());
            jSONObject2.put("promotion_source", starter.LIZIZ.getPromotionSource());
            ECUIParam eCUIParam = starter.LJIILIIL;
            if (eCUIParam != null && (wireFrameSchemaInfo = eCUIParam.getWireFrameSchemaInfo()) != null) {
                json = GsonUtil.toJson(wireFrameSchemaInfo);
            } else {
                json = null;
            }
            jSONObject2.put("product_pre_info", json);
            jSONObject2.put("author_id", starter.LIZJ.getUserId());
            jSONObject2.put("author_open_id", starter.LIZJ.getUserId());
            jSONObject2.put("sec_author_id", starter.LIZJ.getSecUid());
            jSONObject2.put("item_id", starter.LIZJ.getItemId());
            jSONObject2.put("live_room_id", starter.LJIILL);
            jSONObject2.put("rank_id", starter.LIZIZ.getRankId());
            ECUIParam eCUIParam2 = starter.LJIILIIL;
            if (eCUIParam2 != null) {
                sellPoint = eCUIParam2.getSellPoint();
            } else {
                sellPoint = null;
            }
            jSONObject2.put("elastic_title", sellPoint);
            jSONObject2.put("target_id", starter.LIZIZ.getCurrentPromotionId());
            jSONObject2.put("small_video_id", starter.LIZLLL.optString("small_video_id"));
            jSONObject2.put("user_addr_id", starter.LJIILLIIL);
            String strOptString17 = starter.LIZLLL.optString("market_address");
            if (strOptString17 != null) {
                jSONObjectLJIJI = C337620D5h.LJIJI(strOptString17);
            } else {
                jSONObjectLJIJI = null;
            }
            if (jSONObjectLJIJI == null) {
                strOptString2 = null;
            } else {
                strOptString2 = jSONObjectLJIJI.optString("receive_address_id");
            }
            jSONObject2.put("receive_address_id", strOptString2);
            if (jSONObjectLJIJI == null || (strOptString3 = jSONObjectLJIJI.optString("address_type")) == null) {
                intOrNull = null;
            } else {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString3);
            }
            jSONObject2.put("address_type", intOrNull);
            jSONObject2.put("follow_status", String.valueOf(starter.LIZJ.getFollowStatus()));
            jSONObject2.put("ecom_entrance_form", starter.LJIIJJI.getEComEntranceForm());
            if (jSONObject == null) {
                strOptString4 = null;
            } else {
                strOptString4 = jSONObject.optString("carrier_source");
            }
            String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strOptString4);
            if (strTakeIfNotEmpty == null) {
                strTakeIfNotEmpty = starter.LJIIJJI.getEnterFrom();
            }
            jSONObject2.put("carrier_source", strTakeIfNotEmpty);
            JSONObject jSONObject4 = starter.LJIIL;
            if (jSONObject4 == null || (strOptString16 = jSONObject4.optString("enter_from")) == null || (enterFrom = StringUtilsKt.takeIfNotEmpty(strOptString16)) == null) {
                enterFrom = starter.LJIIJJI.getEnterFrom();
            }
            jSONObject2.put("enter_from", enterFrom);
            JSONObject jSONObject5 = starter.LJIIL;
            if (jSONObject5 == null) {
                strOptString5 = null;
            } else {
                strOptString5 = jSONObject5.optString("marketing_channel");
            }
            jSONObject2.put("marketing_channel", strOptString5);
            if (jSONObject == null || (strOptString6 = jSONObject.optString("ecom_scene_id")) == null) {
                JSONObject jSONObject6 = starter.LJIIL;
                if (jSONObject6 != null) {
                    strOptString6 = jSONObject6.optString("ecom_scene_id");
                } else {
                    strOptString6 = null;
                }
            }
            jSONObject2.put("ecom_scene_id", strOptString6);
            jSONObject2.put("enter_method", starter.LJIIJJI.getEnterMethod());
            jSONObject2.put("product_source_page", starter.LJIIJJI.getProductSourcePage());
            jSONObject2.put("module_label", starter.LJIIJJI.getModuleLabel());
            Boolean bool = starter.LJIIZILJ;
            if (bool != null) {
                numValueOf = Integer.valueOf(C337620D5h.LJIILIIL(bool));
            } else {
                numValueOf = null;
            }
            jSONObject2.put("from_video", numValueOf);
            jSONObject2.put("channel_opeimal_content", starter.LIZLLL.optString("channel_opeimal_content"));
            jSONObject2.put("domain_params", starter.LJIJI);
            if (jSONObject == null) {
                strOptString7 = null;
            } else {
                strOptString7 = jSONObject.optString("source_method");
            }
            jSONObject2.put("source_method", strOptString7);
            if (jSONObject == null || (moduleLabel = jSONObject.optString("module_label")) == null) {
                moduleLabel = starter.LJIIJJI.getModuleLabel();
            }
            jSONObject2.put("module_label", moduleLabel);
            if (jSONObject == null) {
                strOptString8 = null;
            } else {
                strOptString8 = jSONObject.optString("ecom_group_type");
            }
            jSONObject2.put("ecom_group_type", strOptString8);
            if (jSONObject == null) {
                strOptString9 = null;
            } else {
                strOptString9 = jSONObject.optString("share_content");
            }
            jSONObject2.put("share_content", strOptString9);
            if (jSONObject == null) {
                strOptString10 = null;
            } else {
                strOptString10 = jSONObject.optString("share_object");
            }
            jSONObject2.put("share_object", strOptString10);
            JSONObject jSONObject7 = starter.LJIIL;
            if (jSONObject7 == null) {
                strOptString11 = null;
            } else {
                strOptString11 = jSONObject7.optString("channel_id");
            }
            jSONObject2.put("channel_id", strOptString11);
            JSONObject jSONObject8 = starter.LJIIL;
            if (jSONObject8 == null) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(jSONObject8.optInt("channel_type"));
            }
            jSONObject2.put("channel_type", numValueOf2);
            JSONObject jSONObject9 = starter.LJIIL;
            if (jSONObject9 == null) {
                strOptString12 = null;
            } else {
                strOptString12 = jSONObject9.optString("open_mall_when_close");
            }
            jSONObject2.put("open_mall_when_close", strOptString12);
            ECLubanData eCLubanData = starter.LJIIJ;
            if (eCLubanData != null) {
                qianchuanAB = eCLubanData.getQianchuanAB();
            } else {
                qianchuanAB = null;
            }
            jSONObject2.put("qian_chuan_ab", qianchuanAB);
            ECAdLogExtra eCAdLogExtra = starter.LJ;
            if (eCAdLogExtra != null) {
                creativeId = eCAdLogExtra.getCreativeId();
            } else {
                creativeId = null;
            }
            String strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(creativeId);
            if (strTakeIfNotEmpty2 == null) {
                if (jSONObject == null) {
                    strTakeIfNotEmpty2 = null;
                } else {
                    strTakeIfNotEmpty2 = jSONObject.optString("creative_id");
                }
            }
            jSONObject2.put("creative_id", strTakeIfNotEmpty2);
            ECLubanData eCLubanData2 = starter.LJIIJ;
            if (eCLubanData2 != null) {
                numValueOf3 = Integer.valueOf(C337620D5h.LJIILIIL(Boolean.valueOf(eCLubanData2.isLuban())));
            } else {
                numValueOf3 = null;
            }
            jSONObject2.put("is_luban", numValueOf3);
            ECLubanData eCLubanData3 = starter.LJIIJ;
            if (eCLubanData3 != null) {
                pageId = eCLubanData3.getPageId();
            } else {
                pageId = null;
            }
            jSONObject2.put("page_id", pageId);
            ECLubanData eCLubanData4 = starter.LJIIJ;
            if (eCLubanData4 != null) {
                sourceType = eCLubanData4.getSourceType();
            } else {
                sourceType = null;
            }
            jSONObject2.put("source_type", sourceType);
            ECAdLogExtra eCAdLogExtra2 = starter.LJ;
            if (eCAdLogExtra2 != null) {
                adExtraData = eCAdLogExtra2.getAdExtraData();
            } else {
                adExtraData = null;
            }
            jSONObject2.put("ad_extra_data", adExtraData);
            jSONObject2.put("ad_ui_control_params", starter.LJIJ);
            ECAdLogExtra eCAdLogExtra3 = starter.LJ;
            if (eCAdLogExtra3 != null) {
                groupId = eCAdLogExtra3.getGroupId();
            } else {
                groupId = null;
            }
            jSONObject2.put("group_id", groupId);
            jSONObject2.put("is_ad_traffic", starter.LIZLLL.optInt("is_ad_traffic"));
            jSONObject2.put("shop_ad_data", starter.LIZLLL.optString("shop_ad_data"));
            jSONObject2.put("shop_web_url", starter.LIZLLL.optString("shop_web_url"));
            jSONObject2.put("shop_open_url", starter.LIZLLL.optString("shop_open_url"));
            jSONObject2.put("is_star_atlas", starter.LIZLLL.optInt("is_star_atlas"));
            ECAdLogParams eCAdLogParams = starter.LJJ;
            int iOptInt = 1;
            if (eCAdLogParams != null && (numIsFromAd = eCAdLogParams.isFromAd()) != null) {
                if (numIsFromAd.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
            jSONObject2.put("is_from_ad", boolValueOf);
            ECAdLogParams eCAdLogParams2 = starter.LJJ;
            if (eCAdLogParams2 != null && (enableCommonAdTrack = eCAdLogParams2.getEnableCommonAdTrack()) != null) {
                boolValueOf2 = Boolean.valueOf(Boolean.parseBoolean(enableCommonAdTrack));
            } else {
                boolValueOf2 = null;
            }
            jSONObject2.put("enable_common_ad_track", boolValueOf2);
            JSONObject jSONObject10 = starter.LJIIL;
            if (jSONObject10 == null) {
                strOptString13 = null;
            } else {
                strOptString13 = jSONObject10.optString("cps_track", null);
            }
            jSONObject2.put("cps_track", strOptString13);
            JSONObject jSONObject11 = starter.LJIIL;
            if (jSONObject11 != null) {
                iOptInt = jSONObject11.optInt("cps_report_type", 1);
            }
            jSONObject2.put("cps_report_type", iOptInt);
            ECBoltParam eCBoltParam = starter.LJFF;
            if (eCBoltParam != null) {
                activityId = eCBoltParam.getActivityId();
            } else {
                activityId = null;
            }
            jSONObject2.put("activity_id", activityId);
            ECBoltParam eCBoltParam2 = starter.LJFF;
            if (eCBoltParam2 != null) {
                newSourceId = eCBoltParam2.getNewSourceId();
            } else {
                newSourceId = null;
            }
            jSONObject2.put("new_source_id", newSourceId);
            JSONObject jSONObject12 = starter.LJIIL;
            if (jSONObject12 == null) {
                strOptString14 = null;
            } else {
                strOptString14 = jSONObject12.optString("ec_s");
            }
            jSONObject2.put("ec_s", strOptString14);
            JSONObject jSONObject13 = starter.LJIIL;
            if (jSONObject13 == null) {
                strOptString15 = null;
            } else {
                strOptString15 = jSONObject13.optString("reflow_decrypt");
            }
            jSONObject2.put("reflow_decrypt", strOptString15);
            jSONObject2.put("open_with_activity", C337620D5h.LJIILIIL(Boolean.valueOf(starter.LJIIIZ.getWrappedWithActivity())));
            ECUIParam eCUIParam3 = starter.LJIILIIL;
            if (eCUIParam3 != null) {
                liveWindowRoomId = eCUIParam3.getLiveWindowRoomId();
            } else {
                liveWindowRoomId = null;
            }
            jSONObject2.put("live_window_room_id", liveWindowRoomId);
            jSONObject2.put("full_mode", C337620D5h.LJIILIIL(Boolean.valueOf(starter.LJIIIZ.getFullMode())));
            jSONObject2.put("show_sku_panel", starter.LJIIIZ.getShowSkuPanel());
            jSONObject2.put("clear_screen_upon", starter.LIZLLL.optString("clear_screen_upon"));
            ECUIParam eCUIParam4 = starter.LJIILIIL;
            if (eCUIParam4 != null) {
                numValueOf4 = Integer.valueOf(C337620D5h.LJIILIIL(Boolean.valueOf(eCUIParam4.getDisableLiveWindow())));
            } else {
                numValueOf4 = null;
            }
            jSONObject2.put("disable_live_window", numValueOf4);
            ECUIParam eCUIParam5 = starter.LJIILIIL;
            if (eCUIParam5 != null) {
                numValueOf5 = Integer.valueOf(C337620D5h.LJIILIIL(Boolean.valueOf(eCUIParam5.getMuteSmallWindow())));
            } else {
                numValueOf5 = null;
            }
            jSONObject2.put("small_window_mute", numValueOf5);
            ECUIParam eCUIParam6 = starter.LJIILIIL;
            if (eCUIParam6 != null) {
                numValueOf6 = Integer.valueOf(C337620D5h.LJIILIIL(Boolean.valueOf(eCUIParam6.getVideoPriority())));
            } else {
                numValueOf6 = null;
            }
            jSONObject2.put("small_window_priority", numValueOf6);
            ECUIParam eCUIParam7 = starter.LJIILIIL;
            if (eCUIParam7 != null) {
                iconType = eCUIParam7.getIconType();
            } else {
                iconType = null;
            }
            jSONObject2.put("icon_type", iconType);
            ECUIParam eCUIParam8 = starter.LJIILIIL;
            if (eCUIParam8 != null) {
                panelHeight = eCUIParam8.getPanelHeight();
            } else {
                panelHeight = null;
            }
            jSONObject2.put("panel_height", panelHeight);
            ECUIParam eCUIParam9 = starter.LJIILIIL;
            if (eCUIParam9 != null) {
                panelHeightPercent = eCUIParam9.getPanelHeightPercent();
            } else {
                panelHeightPercent = null;
            }
            jSONObject2.put("height_percent", panelHeightPercent);
            jSONObject2.put("mask_color", starter.LJIJJLI);
            ECUIParam eCUIParam10 = starter.LJIILIIL;
            if (eCUIParam10 != null) {
                requestPage = eCUIParam10.getRequestPage();
            } else {
                requestPage = null;
            }
            jSONObject2.put("request_page", requestPage);
            ECUIParam eCUIParam11 = starter.LJIILIIL;
            if (eCUIParam11 != null) {
                actionType = eCUIParam11.getActionType();
            } else {
                actionType = null;
            }
            jSONObject2.put("action_type", actionType);
            ECUIParam eCUIParam12 = starter.LJIILIIL;
            if (eCUIParam12 != null && (sceneTransitionData = eCUIParam12.getSceneTransitionData()) != null) {
                jSONObject2.put("scene_transition_data", C337620D5h.LJIJJ(sceneTransitionData));
            }
            ECUIParam eCUIParam13 = starter.LJIILIIL;
            if (eCUIParam13 != null) {
                fractionListenerId = eCUIParam13.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            jSONObject2.put("fraction_listener_id", fractionListenerId);
            jSONObject2.put("ecom_share_track_params", starter.LJIIJJI.getEcomShareTrackParams());
            jSONObject2.put("event_additions", starter.LJIIJJI.getV3EventsAdditions());
            jSONObject2.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            ECAdLogExtra eCAdLogExtra4 = starter.LJ;
            if (eCAdLogExtra4 != null) {
                logExtra = eCAdLogExtra4.getLogExtra();
            } else {
                logExtra = null;
            }
            String strTakeIfNotEmpty3 = StringUtilsKt.takeIfNotEmpty(logExtra);
            if (strTakeIfNotEmpty3 == null) {
                if (jSONObject == null) {
                    strTakeIfNotEmpty3 = null;
                } else {
                    strTakeIfNotEmpty3 = jSONObject.optString("log_extra");
                }
            }
            jSONObject2.put("log_extra", strTakeIfNotEmpty3);
            Uri uri = starter.LJJI;
            if (uri != null) {
                jSONObjectLIZJ = C280700Asb.LIZJ(uri);
            }
            jSONObject2.put("origin_schema", jSONObjectLIZJ);
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.sch1.ezt", "gp", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }
}
