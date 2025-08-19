package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.commercialize.model.AdDislikeModel;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.SimilarAdGapType;
import com.ss.android.ugc.aweme.feed.model.SimilarAdInfo;
import com.ss.android.ugc.aweme.feed.model.SimilarAdModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.ad.AsyncAdInfo;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.VideoTagStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13HS, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13HS {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZIZ(Object obj) {
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), obj);
            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
            return jSONObjectAnyToJSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.awe38", "cjtrewtrcat1", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static boolean LIZJ(String lokiComponent) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        try {
            objCreateFailure = new JSONObject(lokiComponent);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.awe38", "issim2adlokcom2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("host_data");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("is_similar_ad_full_screen_container")) {
            return true;
        }
        return false;
    }

    public static JSONObject LIZLLL(Aweme aweme) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        IRoom iRoom;
        int iIntValue;
        long jLongValue;
        SimilarAdGapType similarAdGapType;
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        JSONObject jSONObject3 = new JSONObject();
        String aid = aweme.getAid();
        String str2 = "0";
        if (aid == null) {
            aid = "0";
        }
        jSONObject3.put("aweme_id", aid);
        jSONObject3.put("aweme_type", aweme.getAwemeType());
        String desc = aweme.getDesc();
        if (desc == null) {
            desc = "";
        }
        jSONObject3.put("desc", desc);
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        if (feedEventCardInfo != null && (str = feedEventCardInfo.businessId) != null) {
            jSONObject3.put("feed_event_card_business_id", str);
        }
        String str3 = aweme.itemPitayaParam;
        if (str3 != null) {
            try {
                jSONObject = new JSONObject(str3);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.awe38", "pajstrwtrcat1", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            jSONObject3.put("item_pitaya_param", jSONObject);
        }
        User author = aweme.getAuthor();
        if (author != null) {
            JSONObject jSONObject4 = new JSONObject();
            String uid = author.getUid();
            if (uid != null) {
                str2 = uid;
            }
            jSONObject4.put("uid", str2);
            jSONObject4.put("room_id", author.roomId);
            jSONObject3.put("author", jSONObject4);
        }
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            jSONObject3.put("statistics", LIZIZ(statistics));
        }
        List<VideoTagStruct> list = aweme.videoTag;
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(LIZIZ(it.next()));
            }
            jSONObject3.put("video_tag", jSONArray);
        }
        Video video = aweme.getVideo();
        if (video != null) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("duration", video.getDuration());
            jSONObject3.put(UGCMonitor.TYPE_VIDEO, jSONObject5);
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        long labelType = 0;
        if (awemeRawAdLIZIZ != null) {
            JSONObject jSONObject6 = new JSONObject();
            Long adId = awemeRawAdLIZIZ.getAdId();
            if (adId != null) {
                jLongValue = adId.longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject6.put("ad_id", jLongValue);
            jSONObject6.put("creative_id", awemeRawAdLIZIZ.getCreativeIdStr());
            jSONObject6.put("ad_source_type", awemeRawAdLIZIZ.getAdSourceType());
            jSONObject6.put("system_origin", awemeRawAdLIZIZ.getSystemOrigin());
            jSONObject6.put("original_system_origin", awemeRawAdLIZIZ.getOriginalSystemOrigin());
            jSONObject6.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
            jSONObject6.put("comment_extra", awemeRawAdLIZIZ.getCommentExtra());
            jSONObject6.put("group_type", awemeRawAdLIZIZ.getGroupType());
            jSONObject3.put("raw_ad_data", jSONObject6);
            if (awemeRawAdLIZIZ.getEnableSimilarAd()) {
                SimilarAdInfo similarAdInfo = awemeRawAdLIZIZ.getSimilarAdInfo();
                if (similarAdInfo != null) {
                    similarAdGapType = similarAdInfo.getSimilarAdGapType();
                } else {
                    similarAdGapType = null;
                }
                if (similarAdGapType == SimilarAdGapType.GAP_0) {
                    jSONObject3.put("async_get_ad_type", 2);
                }
            }
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null) {
            JSONObject jSONObject7 = new JSONObject();
            Integer type = anchorInfo.getType();
            if (type != null) {
                iIntValue = type.intValue();
            } else {
                iIntValue = -1;
            }
            jSONObject7.put("type", iIntValue);
            jSONObject7.put(MiPushMessage.KEY_EXTRA, anchorInfo.getExtra());
            jSONObject7.put("title_tag", anchorInfo.getTitleTag());
            jSONObject7.put("log_extra", anchorInfo.getLogExtra());
            jSONObject3.put("anchor_info", jSONObject7);
        }
        AwemeStatus status = aweme.getStatus();
        if (status != null) {
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("with_fusion_goods", status.isWithGoods());
            jSONObject3.put("status", jSONObject8);
        }
        RoomFeedCellStruct roomFeedCellStruct = aweme.getRoomFeedCellStruct();
        if (roomFeedCellStruct != null && (iRoom = roomFeedCellStruct.rawRoom) != null) {
            JSONObject jSONObject9 = new JSONObject();
            JSONObject jSONObject10 = new JSONObject();
            ILabelInfo dynamicLabel = iRoom.getDynamicLabel();
            if (dynamicLabel != null) {
                labelType = dynamicLabel.getLabelType();
            }
            jSONObject10.put("label_type", labelType);
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("dynamic_label", jSONObject10);
            jSONObject11.put("item_explicit_info", iRoom.getItemExplicitInfo());
            jSONObject9.put("rawdata", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject11));
            jSONObject3.put("cell_room", jSONObject9);
        }
        String str4 = aweme.extraInfo;
        if (str4 != null) {
            try {
                jSONObject2 = new JSONObject(str4);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.ut.awe38", "pajstrwtrcat1", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject2 = new JSONObject();
            }
            jSONObject3.put("extra_info", jSONObject2);
        }
        jSONObject3.put("is_life_item", aweme.isLifeItem);
        PoiStruct poiStruct = aweme.getPoiStruct();
        if (poiStruct != null) {
            jSONObject3.put("poi_backend_type", LIZIZ(poiStruct.poiBackendType));
            JSONObject jSONObject12 = new JSONObject();
            PoiExtJsonStruct poiExtJsonStruct = poiStruct.poiJsonStruct;
            if (poiExtJsonStruct != null) {
                jSONObject12.put("product_type", poiExtJsonStruct.getProductType());
            }
            jSONObject3.put("ext_json", jSONObject12);
        }
        Boolean boolIsEcomLive = aweme.isEcomLive();
        Intrinsics.checkNotNullExpressionValue(boolIsEcomLive, "isEcomLive(...)");
        jSONObject3.put("is_ecom_live", boolIsEcomLive.booleanValue());
        jSONObject3.put("is_from_ad", aweme.isAd());
        AsyncAdInfo asyncAdInfo = aweme.getAsyncAdInfo();
        if (asyncAdInfo != null) {
            if (asyncAdInfo.getAsyncGetAdTs() != -1) {
                jSONObject3.put("async_get_ad_ts", asyncAdInfo.getAsyncGetAdTs());
            }
            if (asyncAdInfo.isAsyncAd()) {
                jSONObject3.put("is_async_ad", true);
            }
        }
        return jSONObject3;
    }

    public static Aweme LIZ(AdDislikeModel adDislikeModel, int i, List list, String logExtraStr, List list2, long j, String awemeId, SimilarAdModel similarAdModel) throws JSONException {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(logExtraStr, "logExtraStr");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(similarAdModel, "similarAdModel");
        Aweme aweme = new Aweme();
        aweme.setAd(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        String strSubstring = awemeId.substring(0, 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        aweme.setAid(StringBuilderCache.release(sb));
        AwemeRawAd awemeRawAd = new AwemeRawAd();
        awemeRawAd.setEnableSimilarAd(true);
        Long lValueOf2 = Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        awemeRawAd.setAdId(lValueOf2);
        awemeRawAd.setCreativeId(lValueOf2);
        awemeRawAd.setAdSourceType(1);
        awemeRawAd.setLogExtra(logExtraStr);
        SimilarAdInfo similarAdInfo = new SimilarAdInfo(SimilarAdGapType.GAP_N);
        similarAdInfo.setSimilarAdModel(similarAdModel);
        awemeRawAd.setSimilarAdInfo(similarAdInfo);
        if (list2 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list2);
            awemeRawAd.setLokiComponents(arrayList);
        }
        awemeRawAd.setAdFeedbackTags(list);
        awemeRawAd.setAdFeedbackPanelStyle(i);
        awemeRawAd.setAdDislikeModel(adDislikeModel);
        AwemeRawAdExtensions.LJIJI(aweme, awemeRawAd);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_rerank_add_ad", true);
        jSONObject.put("is_rerank_add_similar_ad", true);
        jSONObject.put("similar_ad_trigger_aweme_id", awemeId);
        jSONObject.put("async_get_ad_type", 2);
        aweme.extraInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        AsyncAdInfo asyncAdInfo = new AsyncAdInfo();
        asyncAdInfo.setAsyncGetAdTs(j);
        aweme.setAsyncAdInfo(asyncAdInfo);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AwemeAdRankUtils: cache gapN aweme: ");
        sb2.append(aweme.getAid());
        sb2.append("; ts: ");
        AsyncAdInfo asyncAdInfo2 = aweme.getAsyncAdInfo();
        if (asyncAdInfo2 != null) {
            lValueOf = Long.valueOf(asyncAdInfo2.getAsyncGetAdTs());
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        sb2.append("; awemeRawAd: ");
        sb2.append(AwemeRawAdExtensions.LIZIZ(aweme));
        StringBuilderCache.release(sb2);
        return aweme;
    }
}
