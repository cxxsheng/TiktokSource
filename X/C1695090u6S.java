package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0u6S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695090u6S {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, Aweme aweme, Map map) {
        String str2;
        String authorUid;
        String aid;
        String playletFromGroupId;
        SeriesStructV2 seriesStructV2;
        String playSlideMethod;
        String str3;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        SeriesStructV2 seriesStructV22;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme != null && (seriesStructV22 = aweme.seriesInfo) != null) {
            str2 = seriesStructV22.seriesId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("playlet_id", str2);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            playletFromGroupId = aweme.getPlayletFromGroupId();
        } else {
            playletFromGroupId = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", playletFromGroupId);
        if (aweme != null) {
            seriesStructV2 = aweme.seriesInfo;
        } else {
            seriesStructV2 = null;
        }
        C1695100u6T.LIZ(eventMapBuilderNewBuilder, seriesStructV2);
        if (aweme != null) {
            playSlideMethod = aweme.getPlaySlideMethod();
        } else {
            playSlideMethod = null;
        }
        eventMapBuilderNewBuilder.appendParam("play_video_method", playSlideMethod);
        PlayletCenterSourceHolder.INSTANCE.getClass();
        HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
        if (mapLIZIZ != null) {
            for (Map.Entry entry : mapLIZIZ.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() > 0) {
            String str4 = String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration())}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            eventMapBuilderNewBuilder.appendParam("percent", str4);
        }
        eventMapBuilderNewBuilder.appendParam("percent_duration", String.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition()));
        String str5 = (String) MobTrackerChain.Companion.LJ(aweme, str).get("ce_item_pany_type");
        Object obj = MobTrackerChain.Companion.LJ(aweme, str).get("ce_item_pany_status");
        String strLJI = MobTrackerChain.Companion.LJI(str, "innerplay_enter_method");
        if ((Intrinsics.areEqual(str5, "iaa") || (str5 != null && StringsKt__StringsKt.contains$default((CharSequence) str5, (CharSequence) "new_iaa_insert", false, 2, (Object) null))) && !Intrinsics.areEqual(obj, "success")) {
            if (aweme != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((EntertainmentButtonInfo) next).type == CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
                        if (next != null) {
                        }
                    }
                }
            }
            str3 = "pany_block";
        } else if (Intrinsics.areEqual(strLJI, "feed_freebtn")) {
            str3 = "lead_inner";
        } else {
            str3 = "others";
        }
        eventMapBuilderNewBuilder.appendParam("ce_block_type", str3);
        if (map != null) {
            for (Map.Entry entry2 : map.entrySet()) {
                if (!eventMapBuilderNewBuilder.containsKey((String) entry2.getKey())) {
                    eventMapBuilderNewBuilder.appendParam((String) entry2.getKey(), (String) entry2.getValue());
                }
            }
        }
        C1697090u9g.LJIILJJIL(str, "click_playlet_entrance", eventMapBuilderNewBuilder.builder(), aweme, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.String r18, com.ss.android.ugc.aweme.feed.model.Aweme r19, java.util.Map r20) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1695090u6S.LJ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0354  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r47, com.ss.android.ugc.aweme.feed.model.Aweme r48, java.lang.String r49, java.lang.String r50, java.lang.String r51, java.lang.String r52, java.lang.String r53, java.lang.String r54, java.lang.String r55) {
        /*
            Method dump skipped, instructions count: 874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1695090u6S.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static void LJFF(String str, long j, String str2, Aweme aweme, String str3, String str4, String str5, String str6, String str7, int i) {
        String str8;
        String aid;
        SeriesStructV2 seriesStructV2;
        String authorUid;
        if ((i & 32) != 0) {
            str8 = "";
        } else {
            str8 = null;
        }
        if ((i & 128) != 0) {
            str4 = "";
        }
        if ((i & 256) != 0) {
            str5 = "";
        }
        if ((i & 512) != 0) {
            str6 = "";
        }
        if ((i & 1024) != 0) {
            str7 = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1044620dBJ.LIZ("feed_group_id", str4, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("playlet_id", str);
        eventMapBuilderNewBuilder.appendParam("ce_content_id", str);
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str8 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str8);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("previous_page", str3);
        eventMapBuilderNewBuilder.appendParamIfNotNull("barrage_status", null);
        eventMapBuilderNewBuilder.appendParam("business", "playlet");
        eventMapBuilderNewBuilder.appendParam("from_group_id", str7);
        eventMapBuilderNewBuilder.appendParam("enter_source", str5);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilderNewBuilder.appendParam("duration", j);
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && C1694880u67.LIZIZ(seriesStructV2)) {
            eventMapBuilderNewBuilder.appendParam("mix_id", seriesStructV2.seriesId);
            eventMapBuilderNewBuilder.appendParam("mix_category", "playlet");
            eventMapBuilderNewBuilder.appendParam("mix_name", seriesStructV2.seriesName);
            eventMapBuilderNewBuilder.appendParam("payment_status", String.valueOf(aweme.getSeriesPaidStatus()));
        }
        if (str6 != null) {
            AhaUtil.Companion.getClass();
            JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(str6);
            if (jSONObjectString2JSONObject != null) {
                eventMapBuilderNewBuilder.appendParam("play_video_type", jSONObjectString2JSONObject.optString("play_video_type"));
                eventMapBuilderNewBuilder.appendParam("feed_group_id", jSONObjectString2JSONObject.optString("feed_group_id"));
            }
        }
        C1697090u9g.LJIILJJIL(str2, "stay_time", eventMapBuilderNewBuilder.builder(), aweme, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(boolean r24, com.ss.ugc.aweme.SeriesStructV2 r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.util.HashMap r29, java.util.Map r30, java.util.Map r31, java.util.Map r32, com.ss.android.ugc.aweme.feed.model.Aweme r33) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1695090u6S.LIZJ(boolean, com.ss.ugc.aweme.SeriesStructV2, java.lang.String, java.lang.String, java.lang.String, java.util.HashMap, java.util.Map, java.util.Map, java.util.Map, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static void LIZLLL(boolean z, SeriesStructV2 seriesStructV2, String str, String str2, String enterMethod, Aweme aweme, String str3, String str4, String str5, String str6, Integer num, Integer num2, String str7, String str8, int i) {
        String model;
        String str9;
        String str10;
        String authorUid;
        Long lValueOf;
        String str11;
        String str12;
        String str13;
        Integer numValueOf;
        SeriesStructV2 seriesStructV22;
        SeriesStatsStruct seriesStatsStruct;
        String aid;
        String str14 = str3;
        String str15 = str6;
        String str16 = str5;
        String str17 = str4;
        String str18 = str8;
        String str19 = str7;
        Integer num3 = num2;
        Integer num4 = num;
        if ((i & 64) != 0) {
            model = "other";
        } else {
            model = null;
        }
        if ((i & 128) != 0) {
            str14 = null;
        }
        String str20 = "";
        if ((i & 256) != 0) {
            str17 = "";
        }
        if ((i & 512) != 0) {
            str16 = "";
        }
        if ((i & 1024) != 0) {
            str15 = null;
        }
        if ((i & 2048) != 0) {
            num4 = null;
        }
        if ((i & 4096) != 0) {
            num3 = null;
        }
        if ((i & 8192) != 0) {
            str19 = null;
        }
        if ((i & 16384) != 0) {
            str18 = "";
        }
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(model, "model");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1044620dBJ.LIZ("feed_group_id", str17, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        if (seriesStructV2 != null) {
            str9 = seriesStructV2.seriesId;
        } else {
            str9 = null;
        }
        eventMapBuilderNewBuilder.appendParam("playlet_id", str9);
        if (seriesStructV2 != null) {
            str10 = seriesStructV2.seriesId;
        } else {
            str10 = null;
        }
        eventMapBuilderNewBuilder.appendParam("ce_content_id", str10);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str20 = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str20);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        eventMapBuilderNewBuilder.appendParam("favorite_type", str14);
        eventMapBuilderNewBuilder.appendParam("enter_source", str16);
        eventMapBuilderNewBuilder.appendParam("color", num4);
        eventMapBuilderNewBuilder.appendParam("occur_second_before_finish", num3);
        if (aweme != null && (seriesStructV22 = aweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV22.stats) != null) {
            lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("current_episode", lValueOf);
        eventMapBuilderNewBuilder.appendParam("from_group_id", str19);
        eventMapBuilderNewBuilder.appendParam("favorite_entrance", str18);
        String seriesTabInsertType = null;
        eventMapBuilderNewBuilder.appendParam(C1694610u5g.LIZIZ.LJIIJ(aweme, null));
        if (seriesStructV2 != null && C1694880u67.LIZIZ(seriesStructV2)) {
            eventMapBuilderNewBuilder.appendParam("mix_id", seriesStructV2.seriesId);
            eventMapBuilderNewBuilder.appendParam("mix_category", "playlet");
            eventMapBuilderNewBuilder.appendParam("mix_name", seriesStructV2.seriesName);
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.getSeriesPaidStatus());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("payment_status", String.valueOf(numValueOf));
        }
        if (str15 != null) {
            AhaUtil.Companion.getClass();
            JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(str15);
            if (jSONObjectString2JSONObject != null) {
                eventMapBuilderNewBuilder.appendParam("play_video_type", jSONObjectString2JSONObject.optString("play_video_type"));
                eventMapBuilderNewBuilder.appendParam("feed_group_id", jSONObjectString2JSONObject.optString("feed_group_id"));
            }
        }
        PlayletCenterSourceHolder.INSTANCE.getClass();
        HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
        if (mapLIZIZ != null && (str13 = (String) mapLIZIZ.get("first_page")) != null && StringExtKt.isNotNullOrEmpty(str13)) {
            if (aweme != null) {
                seriesTabInsertType = aweme.getSeriesTabInsertType();
            }
            if (!TextUtils.isEmpty(seriesTabInsertType)) {
                eventMapBuilderNewBuilder.appendParam("barge_in_type", seriesTabInsertType);
                eventMapBuilderNewBuilder.appendParam("is_barge_in_playlet", ProfileManager.VERSION);
            }
        }
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() > 0) {
            eventMapBuilderNewBuilder.appendParam("interact_video_progress", Float.valueOf((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration()));
        }
        C03O8 c03o8 = new C03O8();
        c03o8.LIZ(new C1692870u2s(aweme, "favouritePlaylet"));
        eventMapBuilderNewBuilder.appendParam(c03o8.LIZIZ());
        if (z) {
            str11 = "cancel_favourite_playlet";
        } else {
            str11 = "favourite_playlet";
        }
        C1697090u9g.LJIILJJIL(str2, str11, eventMapBuilderNewBuilder.builder(), aweme, null);
        if (z) {
            str12 = "cancel_favourite_selection";
        } else {
            str12 = "favourite_selection";
        }
        C1697090u9g.LJIILJJIL(str2, str12, eventMapBuilderNewBuilder.builder(), aweme, null);
    }
}
