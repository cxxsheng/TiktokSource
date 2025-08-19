package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType;
import com.ss.android.ugc.aweme.payment.trackevent.CeSaleType;
import com.ss.android.ugc.aweme.payment.trackevent.FeedAdsPaymentTrackUtil;
import com.ss.android.ugc.aweme.payment.trackevent.IsTrailer;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.AdEpisodeAwardInfo;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0u30, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692950u30 {
    public static String LIZIZ(Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        if (aweme != null) {
            if (aweme.isSeriesAweme()) {
                ArrayList arrayList = new ArrayList();
                if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && C1694940u6D.LJIIJ(seriesStructV2)) {
                    arrayList.add(CeContentSaleType.SERIES_VIP.getValue());
                }
                SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
                if (seriesStructV22 != null && C1694940u6D.LJFF(seriesStructV22)) {
                    arrayList.add(CeContentSaleType.IAA.getValue());
                } else {
                    SeriesStructV2 seriesStructV23 = aweme.seriesInfo;
                    if (seriesStructV23 != null && C1694940u6D.LJIIIIZZ(seriesStructV23)) {
                        arrayList.add(CeContentSaleType.IAP.getValue());
                    } else {
                        SeriesStructV2 seriesStructV24 = aweme.seriesInfo;
                        if (seriesStructV24 != null && C1694940u6D.LJIIIZ(seriesStructV24)) {
                            arrayList.add(CeContentSaleType.PLAY_AHEAD.getValue());
                        } else {
                            arrayList.add(CeContentSaleType.FREE.getValue());
                        }
                    }
                }
                return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            }
            if (aweme.isMixAweme()) {
                ArrayList arrayList2 = new ArrayList();
                SeriesStructV2 seriesStructV25 = aweme.seriesInfo;
                if (seriesStructV25 != null && C1694940u6D.LJFF(seriesStructV25)) {
                    arrayList2.add(CeContentSaleType.IAA.getValue());
                } else {
                    SeriesStructV2 seriesStructV26 = aweme.seriesInfo;
                    if (seriesStructV26 != null && C1694940u6D.LJIIIIZZ(seriesStructV26)) {
                        arrayList2.add(CeContentSaleType.IAP.getValue());
                    } else {
                        arrayList2.add(CeContentSaleType.FREE.getValue());
                    }
                }
                return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            }
            if (aweme.isCopyRightLongVideo()) {
                ArrayList arrayList3 = new ArrayList();
                if (C1693080u3D.LJIIJ(aweme)) {
                    arrayList3.add(CeContentSaleType.IAA.getValue());
                } else if (C1693080u3D.LIZLLL(aweme)) {
                    arrayList3.add(CeContentSaleType.IAP.getValue());
                } else {
                    arrayList3.add(CeContentSaleType.FREE.getValue());
                }
                return CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            }
            return "null";
        }
        return "null";
    }

    public static void LIZJ(String label, List linkList) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(linkList, "linkList");
        C12YV.LIZIZ(label, linkList);
    }

    public static Map LIZ(Aweme aweme, String str) {
        String mixId;
        String value;
        String strValueOf;
        Integer numValueOf;
        EpisodeInfoStructNew episodeInfoStructNew;
        MixStatisStruct mixStatisStruct;
        String str2;
        String str3;
        Object obj;
        String value2;
        String str4;
        long j;
        long j2;
        List<AdEpisodeAwardInfo> list;
        AdEpisodeAwardInfo adEpisodeAwardInfo;
        if (aweme == null || (!C1692470u2E.LJ(aweme) && !C1693080u3D.LJIIJ(aweme))) {
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ce_contentsale_type", LIZIZ(aweme)));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long lValueOf = null;
        String strJoinToString$default = "";
        if (aweme.isSeriesAweme()) {
            mixId = aweme.getSeriesId();
            Intrinsics.checkNotNullExpressionValue(mixId, "getSeriesId(...)");
            value = FeedAdsPaymentTrackUtil.ContentType.SERIES.getValue();
            strValueOf = String.valueOf(aweme.getSeriesCurrentEpisode());
        } else if (aweme.isMixAweme()) {
            mixId = aweme.getMixId();
            Intrinsics.checkNotNullExpressionValue(mixId, "getMixId(...)");
            value = FeedAdsPaymentTrackUtil.ContentType.MIX.getValue();
            MixStruct mixInfo = aweme.getMixInfo();
            if (mixInfo == null || (mixStatisStruct = mixInfo.statis) == null || (strValueOf = Long.valueOf(mixStatisStruct.currentEpisode).toString()) == null) {
                strValueOf = "";
            }
        } else if (!aweme.isCopyRightLongVideo()) {
            mixId = "";
            value = "";
            strValueOf = "";
        } else {
            value = FeedAdsPaymentTrackUtil.ContentType.LVIDEO.getValue();
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                numValueOf = Integer.valueOf(episodeInfoStructNew.rank);
            } else {
                numValueOf = null;
            }
            strValueOf = String.valueOf(numValueOf);
            mixId = "";
        }
        String value3 = IsTrailer.NO.getValue();
        if (C1692470u2E.LJ(aweme) && C1693090u3E.LJ(aweme)) {
            value3 = IsTrailer.YES.getValue();
        }
        linkedHashMap.put("ce_content_id", mixId);
        boolean zLJIIJ = C1693080u3D.LJIIJ(aweme);
        String str5 = ProfileManager.VERSION;
        if (zLJIIJ) {
            LVideoAdChargeInfo lVideoAdChargeInfo = aweme.lvideoAdChargeConfig;
            if (lVideoAdChargeInfo != null && (list = lVideoAdChargeInfo.awards) != null && (adEpisodeAwardInfo = (AdEpisodeAwardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                linkedHashMap.put("ce_spu_id", String.valueOf(adEpisodeAwardInfo.spuId));
                linkedHashMap.put("ce_sku_id", String.valueOf(adEpisodeAwardInfo.skuId));
            }
            LVideoAdChargeInfo lVideoAdChargeInfo2 = aweme.lvideoAdChargeConfig;
            if (lVideoAdChargeInfo2 == null || (str4 = lVideoAdChargeInfo2.creatorIdStr) == null) {
                str4 = "";
            }
            linkedHashMap.put("creator_id", str4);
            LVideoAdChargeInfo lVideoAdChargeInfo3 = aweme.lvideoAdChargeConfig;
            if (lVideoAdChargeInfo3 != null) {
                j = lVideoAdChargeInfo3.totalAdCount;
                j2 = lVideoAdChargeInfo3.remainedAdCount;
            } else {
                j = 0;
                j2 = 0;
            }
            linkedHashMap.put("ce_finish_cnt", String.valueOf(RangesKt___RangesKt.coerceAtLeast(j - j2, 0L)));
            linkedHashMap.put("ce_need_cnt", String.valueOf(RangesKt___RangesKt.coerceAtLeast(j, 0L)));
            if (C1693090u3E.LIZLLL(aweme)) {
                linkedHashMap.put("iaa_payment_status", ProfileManager.VERSION);
            } else if (C1693090u3E.LIZJ(aweme)) {
                linkedHashMap.put("iaa_payment_status", "2");
            } else {
                linkedHashMap.put("iaa_payment_status", "0");
            }
        } else {
            EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct == null || (str2 = entertainmentProductStruct.productIdStr) == null) {
                str2 = "";
            }
            linkedHashMap.put("ce_spu_id", str2);
            EntertainmentProductStruct entertainmentProductStruct2 = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct2 == null || (str3 = entertainmentProductStruct2.skuIdStr) == null) {
                str3 = "";
            }
            linkedHashMap.put("ce_sku_id", str3);
            AdChargeConfig adChargeConfig = aweme.adChargeConfig;
            if (adChargeConfig != null) {
                lValueOf = Long.valueOf(adChargeConfig.creatorId);
            }
            linkedHashMap.put("creator_id", String.valueOf(lValueOf));
            if (!C1693090u3E.LJFF(aweme)) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("iaa_payment_status", obj);
        }
        linkedHashMap.put("ce_content_type", value);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        linkedHashMap.put("group_id", aid);
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        linkedHashMap.put("author_id", authorUid);
        linkedHashMap.put("episode_rank", strValueOf);
        linkedHashMap.put("is_trailer", value3);
        linkedHashMap.put("ce_contentsale_type", LIZIZ(aweme));
        if (!aweme.isSeriesAweme() && !aweme.isMixAweme()) {
            if (aweme.isCopyRightLongVideo()) {
                if (C1693080u3D.LIZLLL(aweme)) {
                    strJoinToString$default = CeSaleType.IAP.getValue();
                } else if (C1693080u3D.LJIIJ(aweme)) {
                    strJoinToString$default = CeSaleType.IAA.getValue();
                } else {
                    strJoinToString$default = CeSaleType.FREE.getValue();
                }
            }
        } else {
            ArrayList arrayList = new ArrayList();
            if (C1693080u3D.LJIILL(aweme)) {
                arrayList.add(CeSaleType.SERIES_VIP.getValue());
            }
            if (C1693090u3E.LJIIL(aweme) && Intrinsics.areEqual(str, "playlet")) {
                value2 = CeSaleType.IAP2IAA.getValue();
            } else if (C1693080u3D.LIZLLL(aweme)) {
                value2 = CeSaleType.IAP.getValue();
            } else if (C1693080u3D.LIZJ(aweme)) {
                value2 = CeSaleType.IAA.getValue();
            } else if (C1693080u3D.LJIILJJIL(aweme)) {
                value2 = CeSaleType.PLAY_AHEAD.getValue();
            } else {
                value2 = CeSaleType.FREE.getValue();
            }
            arrayList.add(value2);
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        linkedHashMap.put("ce_sale_type", strJoinToString$default);
        if (aweme.isMixAweme()) {
            if (!C1699130uCy.LJIJ(aweme.getMixInfo())) {
                str5 = "0";
            }
            linkedHashMap.put("is_playlet_compilation", str5);
        }
        if (C1693090u3E.LJ(aweme) && !C1693090u3E.LJFF(aweme)) {
            linkedHashMap.put("trytime", String.valueOf((int) C1693080u3D.LJIJJ(aweme)));
        }
        if (aweme.isSeriesAweme()) {
            PlayletCenterSourceHolder.INSTANCE.getClass();
            HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
            if (mapLIZIZ != null) {
                for (Map.Entry entry : mapLIZIZ.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                    if (TextUtils.equals((CharSequence) entry.getKey(), "first_page") && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                        linkedHashMap.put("enter_method", entry.getValue());
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
