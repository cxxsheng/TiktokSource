package X;

import android.text.TextUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.playback.LogExtraData;
import com.bytedance.android.ec.model.playback.LogExtraDataKt;
import com.bytedance.android.ec.model.playback.PlaybackEventExtraData;
import com.bytedance.android.livesdk.livecommerce.playback.applog.ExplainPlayBackPDPEntryLogExtra;
import com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OFm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620550OFm {
    public static C620570OFo LIZ(C620580OFp param) {
        String strValueOf;
        String strValueOf2;
        String sourcePage;
        String commodityType;
        String followStatus;
        String eComEntranceForm;
        String enterMethod;
        String withSku;
        String userId;
        String roomId;
        String fragmentId;
        String enterScene;
        String entranceInfo;
        String strOptString;
        String enterScene2;
        String strOptString2;
        String searchParam;
        Map<String, String> map;
        Map<String, String> map2;
        Integer modelType;
        String carrierSource;
        String entranceInfo2;
        Intrinsics.checkNotNullParameter(param, "param");
        C620570OFo c620570OFo = new C620570OFo();
        c620570OFo.LIZIZ = C0HHS.LIZ();
        C620600OFr c620600OFr = param.LIZ;
        if (c620600OFr == null) {
            strValueOf = "";
            strValueOf2 = "";
        } else {
            strValueOf2 = String.valueOf(c620600OFr.LIZ);
            strValueOf = String.valueOf(c620600OFr.LIZIZ);
        }
        LogExtraData logExtraData = param.LIZIZ;
        String string = null;
        if (logExtraData != null) {
            sourcePage = logExtraData.getSourcePage();
        } else {
            sourcePage = null;
        }
        c620570OFo.LIZ("source_page", sourcePage, "");
        c620570OFo.LIZ("commodity_id", strValueOf2, "");
        c620570OFo.LIZ("product_id", strValueOf, "");
        PlaybackEventExtraData playbackEventExtraData = param.LIZJ;
        if (playbackEventExtraData != null) {
            commodityType = playbackEventExtraData.getCommodityType();
        } else {
            commodityType = null;
        }
        c620570OFo.LIZ("commodity_type", commodityType, "");
        PlaybackEventExtraData playbackEventExtraData2 = param.LIZJ;
        if (playbackEventExtraData2 != null) {
            followStatus = playbackEventExtraData2.getFollowStatus();
        } else {
            followStatus = null;
        }
        c620570OFo.LIZ("follow_status", String.valueOf(followStatus), "0");
        LogExtraData logExtraData2 = param.LIZIZ;
        if (logExtraData2 != null) {
            eComEntranceForm = logExtraData2.getEComEntranceForm();
        } else {
            eComEntranceForm = null;
        }
        c620570OFo.LIZ("enter_from_merge", eComEntranceForm, "");
        LogExtraData logExtraData3 = param.LIZIZ;
        if (logExtraData3 != null) {
            enterMethod = logExtraData3.getEnterMethod();
        } else {
            enterMethod = null;
        }
        c620570OFo.LIZ("enter_method", enterMethod, "");
        PlaybackEventExtraData playbackEventExtraData3 = param.LIZJ;
        if (playbackEventExtraData3 != null) {
            withSku = playbackEventExtraData3.getWithSku();
        } else {
            withSku = null;
        }
        c620570OFo.LIZ("with_sku", withSku, "");
        PlaybackEventExtraData playbackEventExtraData4 = param.LIZJ;
        if (playbackEventExtraData4 != null) {
            userId = playbackEventExtraData4.getUserId();
        } else {
            userId = null;
        }
        c620570OFo.LIZ("author_id", userId, "");
        LogExtraData logExtraData4 = param.LIZIZ;
        if (logExtraData4 != null) {
            roomId = logExtraData4.getRoomId();
        } else {
            roomId = null;
        }
        c620570OFo.LIZ("room_id", roomId, "");
        if (!EComABUtils.isOuterEntranceInfoReport()) {
            LogExtraData logExtraData5 = param.LIZIZ;
            if (logExtraData5 != null) {
                entranceInfo2 = logExtraData5.getEntranceInfo();
            } else {
                entranceInfo2 = null;
            }
            c620570OFo.LIZ("entrance_info", entranceInfo2, "");
        }
        LogExtraData logExtraData6 = param.LIZIZ;
        if (logExtraData6 != null) {
            fragmentId = logExtraData6.getFragmentId();
        } else {
            fragmentId = null;
        }
        c620570OFo.LIZ("fragment_id", fragmentId, "");
        LogExtraData logExtraData7 = param.LIZIZ;
        if (logExtraData7 != null) {
            enterScene = logExtraData7.getEnterScene();
        } else {
            enterScene = null;
        }
        c620570OFo.LIZ("enter_scene", enterScene, "");
        LogExtraData logExtraData8 = param.LIZIZ;
        if (logExtraData8 != null) {
            entranceInfo = logExtraData8.getEntranceInfo();
        } else {
            entranceInfo = null;
        }
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo);
        LogExtraData logExtraData9 = param.LIZIZ;
        if (logExtraData9 != null && (carrierSource = logExtraData9.getCarrierSource()) != null && carrierSource.length() > 0) {
            c620570OFo.LIZ("carrier_source", carrierSource, "");
        } else {
            if (jSONObjectOrNull == null || (strOptString = jSONObjectOrNull.optString("carrier_source")) == null) {
                strOptString = "";
            }
            c620570OFo.LIZ("carrier_source", strOptString, "");
        }
        LogExtraData logExtraData10 = param.LIZIZ;
        if (logExtraData10 != null) {
            enterScene2 = logExtraData10.getEnterScene();
        } else {
            enterScene2 = null;
        }
        if (Intrinsics.areEqual(enterScene2, "search")) {
            c620570OFo.LIZ("ecom_group_type", "product_card", "");
        } else {
            if (jSONObjectOrNull != null) {
                strOptString2 = jSONObjectOrNull.optString("ecom_group_type");
            } else {
                strOptString2 = null;
            }
            c620570OFo.LIZ("ecom_group_type", strOptString2, "product_card");
        }
        c620570OFo.LIZ("source_method", "replay_popup_card", "");
        if (jSONObjectOrNull != null) {
            String strOptString3 = jSONObjectOrNull.optString("group_id");
            HashMap<String, String> map3 = c620570OFo.LIZ;
            if (!TextUtils.isEmpty(strOptString3) && !TextUtils.equals("null", strOptString3)) {
                if (strOptString3 == null) {
                    strOptString3 = "";
                }
                map3.put("live_group_id", strOptString3);
            }
        }
        LogExtraData logExtraData11 = param.LIZIZ;
        if (logExtraData11 != null && LogExtraDataKt.isFromProductDetail(logExtraData11)) {
            c620570OFo.LIZ("page_name", "product_detail_replay", "");
        }
        LogExtraData logExtraData12 = param.LIZIZ;
        if (logExtraData12 != null) {
            searchParam = logExtraData12.getSearchParam();
        } else {
            searchParam = null;
        }
        c620570OFo.LIZ("search_params", searchParam, "");
        ExplainPlayBackPDPEntryLogExtra explainPlayBackPDPEntryLogExtra = param.LIZLLL;
        if (explainPlayBackPDPEntryLogExtra != null) {
            c620570OFo.LIZ("is_float", explainPlayBackPDPEntryLogExtra.isFloat(), "");
            c620570OFo.LIZ("entrance_form", explainPlayBackPDPEntryLogExtra.getEntranceForm(), "");
        }
        PlaybackEventExtraData playbackEventExtraData5 = param.LIZJ;
        if (playbackEventExtraData5 != null && (modelType = playbackEventExtraData5.getModelType()) != null) {
            string = modelType.toString();
        }
        HashMap<String, String> map4 = c620570OFo.LIZ;
        if (!TextUtils.isEmpty(string) && !TextUtils.equals("null", string)) {
            if (string == null) {
                string = "";
            }
            map4.put("model_type", string);
        }
        if (ExplainPlaybackUtils.LIZLLL()) {
            C620600OFr c620600OFr2 = param.LIZ;
            if (EComABUtils.isOuterEntranceInfoReport() && c620600OFr2 != null && (map2 = c620600OFr2.LIZJ) != null) {
                c620570OFo.LIZ("author_type", map2.get("author_type"), "");
                c620570OFo.LIZ("video_id", map2.get("video_id"), "");
                c620570OFo.LIZ("total_duration", map2.get("total_duration"), "");
                c620570OFo.LIZ("video_quality", map2.get("video_quality"), "");
            }
            if (EComABUtils.isOuterEntranceInfoReport() && jSONObjectOrNull != null) {
                Iterator<String> itKeys = jSONObjectOrNull.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString4 = jSONObjectOrNull.optString(next);
                    if (next != null) {
                        int iHashCode = next.hashCode();
                        if (iHashCode != -758956222) {
                            if (iHashCode != -316981042) {
                                if (iHashCode != 186187293 || !next.equals("ecom_group_type")) {
                                }
                            } else if (!next.equals("live_group_id")) {
                            }
                        } else if (!next.equals("carrier_source")) {
                        }
                    }
                    Intrinsics.checkNotNull(next);
                    c620570OFo.LIZ(next, strOptString4, "");
                }
            }
        } else {
            C620600OFr c620600OFr3 = param.LIZ;
            if (c620600OFr3 != null && (map = c620600OFr3.LIZJ) != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    String str = c620570OFo.LIZ.get(key);
                    if (str == null || str.length() == 0) {
                        c620570OFo.LIZ(key, value, "");
                    }
                }
            }
            if (jSONObjectOrNull != null) {
                Iterator<String> itKeys2 = jSONObjectOrNull.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    String str2 = c620570OFo.LIZ.get(next2);
                    if (str2 == null || str2.length() == 0) {
                        Intrinsics.checkNotNull(next2);
                        c620570OFo.LIZ(next2, jSONObjectOrNull.optString(next2), "");
                    }
                }
            }
        }
        return c620570OFo;
    }
}
