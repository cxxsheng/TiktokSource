package X;

import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mob.SearchMetricsParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.metrics.AbsDetailEnterEvent;
import com.ss.android.ugc.aweme.metrics.EnterMusicDetailEvent;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAddGeneralMobForVideoExp;
import com.ss.android.ugc.aweme.search.mob.FeedEnterMobEvent;
import com.ss.android.ugc.aweme.search.mob.GeneralMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YSV, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YSV {
    public static final Map<Integer, String> LIZ;

    static {
        HashMap map = new HashMap();
        LIZ = map;
        map.put(3, "general_search");
        map.put(4, "search_result");
        map.put(6, "search_sug");
        map.put(11, "homepage_fresh_search");
        map.put(23, "search_result_lifeservice_video");
    }

    public static String LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "click_search_recommend";
        }
        return "click_search_result";
    }

    public static String LIZ(int i) {
        String str = (String) ((HashMap) LIZ).get(Integer.valueOf(i));
        if (str != null && !TextUtils.isEmpty(str)) {
            return str;
        }
        return "search_result";
    }

    public static void LJII(C0YSW c0ysw) {
        final String str = c0ysw.LIZIZ;
        final View view = c0ysw.LIZ;
        final Aweme aweme = c0ysw.LIZJ;
        final int i = c0ysw.LJ;
        final String str2 = c0ysw.LJII;
        final String str3 = c0ysw.LIZLLL;
        final String str4 = c0ysw.LJFF;
        final String str5 = "";
        final String str6 = "";
        final String str7 = c0ysw.LJIIIIZZ;
        final String str8 = "";
        final long j = c0ysw.LJI;
        final Map map = null;
        final String str9 = ProfileManager.VERSION;
        final String str10 = c0ysw.LJIIIZ;
        if (!str.equals("general_search") && !str.equals("search_result") && !str.equals("similar_videos") && !str.equals("ecommerce") && !str.equals("homepage_fresh_search") && !str.equals("others_homepage") && !str.equals("personal_homepage") && !str.equals("search_ecommerce") && !str.equals("photo_search") && C1168060gOP.LIZ(view.getContext()).LJJIIJ()) {
            return;
        }
        C1176270gbe.LIZ(i, aweme.getAid(), view);
        Task.call(new Callable() { // from class: X.0YB5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strValueOf;
                ShortAnswer shortAnswer;
                String str11;
                String str12;
                String str13;
                String str14;
                String logExtra;
                String creativeIdStr;
                Aweme aweme2 = aweme;
                String str15 = str;
                View view2 = view;
                String str16 = str2;
                String str17 = str3;
                String str18 = str10;
                int i2 = i;
                String str19 = str4;
                String str20 = str5;
                String str21 = str6;
                String str22 = str7;
                String str23 = str8;
                long j2 = j;
                Map map2 = map;
                String str24 = str9;
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("request_id", C16EO.LJJIJ(aweme2));
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("feed_enter");
                mobClickObtain.setLabelName(str15);
                mobClickObtain.setValue(aweme2.getAid());
                mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
                MobClickHelper.onEvent(mobClickObtain);
                if (aweme2.videoAbstract != null && C0W41.LIZ(aweme2)) {
                    strValueOf = String.valueOf(aweme2.videoAbstract.getSectionsType());
                    shortAnswer = aweme2.videoAbstract.getShortAnswer();
                } else {
                    strValueOf = null;
                    shortAnswer = null;
                }
                FeedEnterMobEvent feedEnterMobEvent = new FeedEnterMobEvent(C1184410gom.LIZ(view2));
                feedEnterMobEvent.LJJIJIIJI(str15);
                feedEnterMobEvent.LJJJLZIJ(str16);
                feedEnterMobEvent.LJJIJIL(C16EO.LIZIZ(aweme2));
                feedEnterMobEvent.LJJZ(str17);
                feedEnterMobEvent.LJLI(C16EO.LIZIZ(aweme2));
                feedEnterMobEvent.LJJIFFI(aweme2.getAuthorUid());
                boolean zLIZ = C0W41.LIZ(aweme2);
                String str25 = ProfileManager.VERSION;
                if (zLIZ) {
                    str11 = ProfileManager.VERSION;
                } else {
                    str11 = null;
                }
                feedEnterMobEvent.LJJI("has_abstract", str11);
                if (shortAnswer == null || TextUtils.isEmpty(shortAnswer.getAnswerText())) {
                    str12 = "0";
                } else {
                    str12 = ProfileManager.VERSION;
                }
                feedEnterMobEvent.LJJI("has_summary_answer", str12);
                if (shortAnswer == null || TextUtils.isEmpty(shortAnswer.getContentText())) {
                    str13 = "0";
                } else {
                    str13 = ProfileManager.VERSION;
                }
                feedEnterMobEvent.LJJI("has_topic_sentence", str13);
                if (shortAnswer == null) {
                    str14 = "0";
                } else {
                    str14 = ProfileManager.VERSION;
                }
                feedEnterMobEvent.LJJI("is_search_selected", str14);
                feedEnterMobEvent.LJJI("has_part", strValueOf);
                feedEnterMobEvent.LJLIL(SearchAdDataService.LJI().getAdExtraData(C16EO.LIZIZ(aweme2)));
                if (str15.equals("search_result")) {
                    feedEnterMobEvent.LJJJJL();
                    feedEnterMobEvent.LJJJJLI();
                    feedEnterMobEvent.LJJJJJ();
                    feedEnterMobEvent.LJJJJJL();
                    feedEnterMobEvent.LJJJJLL();
                    feedEnterMobEvent.LJJIJ(aweme2.getDcmInfo(), true);
                    feedEnterMobEvent.LIZLLL("btm_id", str18);
                }
                if (str15.equals("general_search")) {
                    feedEnterMobEvent.LJJIJ(aweme2.getDcmInfo(), true);
                    EventTrackingUtils.mergeBtmReportParams(feedEnterMobEvent, str18, view2);
                }
                if (aweme2.isAd() && C861680XkR.LIZ()) {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                    if (awemeRawAdLIZIZ == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
                        logExtra = "";
                    }
                    feedEnterMobEvent.LJLILLLLZI(logExtra);
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                    if (awemeRawAdLIZIZ2 == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                        creativeIdStr = "";
                    }
                    feedEnterMobEvent.LJLIIL(creativeIdStr);
                    feedEnterMobEvent.LJLZ("ad");
                    if (C877410YNk.LJIILJJIL(AwemeRawAdExtensions.LIZIZ(aweme2))) {
                        feedEnterMobEvent.LIZLLL("token_type", C877410YNk.LJIIJJI(AwemeRawAdExtensions.LIZIZ(aweme2)));
                        feedEnterMobEvent.LIZLLL("is_other_channel", "effective_ad");
                    }
                }
                if (i2 >= 0) {
                    feedEnterMobEvent.LJJLIIJ(Integer.valueOf(i2));
                }
                if (!TextUtils.isEmpty(str19)) {
                    feedEnterMobEvent.LJLI(str19);
                }
                if (!TextUtils.isEmpty(str20)) {
                    feedEnterMobEvent.LJLLILLLL(str20);
                }
                if (!TextUtils.isEmpty(str21)) {
                    feedEnterMobEvent.LJJZZI(str21);
                }
                if (!TextUtils.isEmpty(str22)) {
                    feedEnterMobEvent.LJJLL(str22);
                    feedEnterMobEvent.LJJLIIIJ(str22);
                }
                if (!TextUtils.isEmpty(str23)) {
                    feedEnterMobEvent.LJLLJ(str23);
                }
                feedEnterMobEvent.LIZLLL("duration", String.valueOf(j2));
                if (map2 != null) {
                    feedEnterMobEvent.LIZLLL("search_params", GsonUtil.toJson(map2));
                }
                feedEnterMobEvent.LIZLLL("mix_pic_type", C874000YAh.LIZJ(aweme2));
                if (!"".equals(str24)) {
                    feedEnterMobEvent.LIZLLL("is_fullscreen", str24);
                }
                String strLLLLLLZZ = C1IUN.LIZJ.LLLLLLZZ(aweme2);
                if (strLLLLLLZZ != null) {
                    feedEnterMobEvent.LJIJJ.put("video_tag", strLLLLLLZZ);
                }
                Intrinsics.checkNotNull(feedEnterMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
                if (C21629519e6.LJJJIL(aweme2)) {
                    feedEnterMobEvent.LJZ(SearchCardMobHelper.LIZLLL(aweme2));
                }
                feedEnterMobEvent.LIZLLL("has_note", C874000YAh.LJI(aweme2));
                if (aweme2.chapterList == null) {
                    str25 = "0";
                }
                feedEnterMobEvent.LIZLLL("has_chapter", str25);
                feedEnterMobEvent.LIZLLL("has_summary", C874000YAh.LJII(aweme2));
                feedEnterMobEvent.LIZLLL("has_fullsummary", C874000YAh.LJFF(aweme2));
                feedEnterMobEvent.appendExtraParams(C0YR2.LJ(aweme2, "feed_enter", str15, C1184410gom.LIZ(view2)));
                feedEnterMobEvent.post();
                if (SearchAddGeneralMobForVideoExp.isOpen && str15.equals("search_result")) {
                    GeneralMobEvent generalMobEvent = new GeneralMobEvent("general_click");
                    generalMobEvent.cloneParams(feedEnterMobEvent);
                    generalMobEvent.post();
                    return null;
                }
                return null;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }

    public static void LIZJ(AbsDetailEnterEvent absDetailEnterEvent, ItemMobParam itemMobParam) {
        SearchMetricsParam searchMetricsParam = new SearchMetricsParam();
        searchMetricsParam.setSearchKeyword(itemMobParam.LJFF);
        searchMetricsParam.setRid(itemMobParam.LJIIL);
        searchMetricsParam.setEnterFrom("general_search");
        searchMetricsParam.setEnterMethod("aladdin_card");
        searchMetricsParam.installToMetrics(absDetailEnterEvent);
        absDetailEnterEvent.post();
    }

    public static void LJIIJ(int i, Music music, String str) {
        if (i != 3) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            if (!TextUtils.isEmpty(str)) {
                eventJsonBuilderNewBuilder.addValuePair("search_keyword", str);
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("song_cover");
                mobClickObtain.setLabelName("search_result");
                mobClickObtain.setExtValueString(music.getMid());
                mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
                MobClickHelper.onEvent(mobClickObtain);
                return;
            }
            eventJsonBuilderNewBuilder.addValuePair("source", "recommend");
            eventJsonBuilderNewBuilder.addValuePair("id", music.getMid());
            MobClick mobClickObtain2 = MobClick.obtain();
            mobClickObtain2.setEventName("song_cover");
            mobClickObtain2.setLabelName("search_result");
            mobClickObtain2.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain2);
            return;
        }
        MobClick mobClickObtain3 = MobClick.obtain();
        mobClickObtain3.setEventName("song_cover");
        mobClickObtain3.setLabelName("general_search");
        mobClickObtain3.setValue(music.getMid());
        MobClickHelper.onEvent(mobClickObtain3);
    }

    public static void LJIILIIL(int i, String str, String str2) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (i != 3) {
            eventJsonBuilderNewBuilder.addValuePair("group_id", "");
            eventJsonBuilderNewBuilder.addValuePair("request_id", str);
            eventJsonBuilderNewBuilder.addValuePair("enter_from", "search_result");
            eventJsonBuilderNewBuilder.addValuePair("enter_method", "click_card");
            eventJsonBuilderNewBuilder.addValuePair("enter_type", "normal_way");
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("enter_detail");
            mobClickObtain.setLabelName("personal_homepage");
            mobClickObtain.setValue(str2);
            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
            return;
        }
        eventJsonBuilderNewBuilder.addValuePair("enter_from", "general_search");
        eventJsonBuilderNewBuilder.addValuePair("enter_method", "click_card");
        eventJsonBuilderNewBuilder.addValuePair("enter_type", "normal_way");
        MobClick mobClickObtain2 = MobClick.obtain();
        mobClickObtain2.setEventName("enter_detail");
        mobClickObtain2.setLabelName("personal_homepage");
        mobClickObtain2.setValue(str2);
        mobClickObtain2.setJsonObject(eventJsonBuilderNewBuilder.build());
        MobClickHelper.onEvent(mobClickObtain2);
    }

    public static void LJIILJJIL(int i, String str, String str2) {
        if (i == 3) {
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("challenge_click");
            mobClickObtain.setLabelName("general_search");
            mobClickObtain.setValue(str);
            MobClickHelper.onEvent(mobClickObtain);
            return;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (!TextUtils.isEmpty(str2)) {
            eventJsonBuilderNewBuilder.addValuePair("search_keyword", str2);
            MobClick mobClickObtain2 = MobClick.obtain();
            mobClickObtain2.setEventName("challenge_click");
            mobClickObtain2.setLabelName("search_result");
            mobClickObtain2.setExtValueString(str);
            mobClickObtain2.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain2);
            return;
        }
        eventJsonBuilderNewBuilder.addValuePair("source", "recommend");
        eventJsonBuilderNewBuilder.addValuePair("id", str);
        MobClick mobClickObtain3 = MobClick.obtain();
        mobClickObtain3.setEventName("challenge_click");
        mobClickObtain3.setLabelName("search_result");
        mobClickObtain3.setJsonObject(eventJsonBuilderNewBuilder.build());
        MobClickHelper.onEvent(mobClickObtain3);
    }

    public static void LIZLLL(int i, String str, String str2, AbsDetailEnterEvent absDetailEnterEvent, int i2, String str3) {
        SearchMetricsParam searchMetricsParam = new SearchMetricsParam();
        searchMetricsParam.setOrder(i);
        searchMetricsParam.setSearchKeyword(str);
        searchMetricsParam.setRid(str2);
        searchMetricsParam.setEnterFrom(LIZ(i2));
        searchMetricsParam.setEnterMethod(str3);
        searchMetricsParam.installToMetrics(absDetailEnterEvent);
        absDetailEnterEvent.post();
    }

    public static void LJIIIZ(View view, int i, String str, Music music, Aweme aweme, String str2) {
        String strLIZLLL;
        C1176270gbe.LIZ(i, music.getMid(), view);
        if (aweme != null) {
            strLIZLLL = aweme.getRequestId();
        } else {
            strLIZLLL = "";
        }
        if (TextUtils.isEmpty(strLIZLLL)) {
            strLIZLLL = C1176270gbe.LIZLLL();
        }
        EnterMusicDetailEvent enterMusicDetailEvent = new EnterMusicDetailEvent();
        enterMusicDetailEvent.LJJJJJ();
        enterMusicDetailEvent.LJJL = music.getMid();
        enterMusicDetailEvent.LIZJ = LIZ(3);
        enterMusicDetailEvent.LJJJJJL();
        enterMusicDetailEvent.LJJJJLL(aweme);
        enterMusicDetailEvent.LJJLIIIJ = str2;
        enterMusicDetailEvent.LJJLIIIIJ = strLIZLLL;
        enterMusicDetailEvent.LJLIL = C16EO.LJJIJIIJIL(aweme);
        enterMusicDetailEvent.appendExtraParams(C0YR2.LJ(aweme, "enter_music_detail", LIZ(3), C1184410gom.LIZ(view)));
        LIZLLL(i, str, strLIZLLL, enterMusicDetailEvent, 3, "click_search_result_video");
        LJIIJ(3, music, str);
    }

    public static void LJI(View view, String str, Aweme aweme, String str2, int i, String str3, String str4) {
        LJFF(i, 0L, view, aweme, str, str2, str3, str4, "", "", "", "", "");
    }

    public static void LJ(int i, String str, String str2, AbsDetailEnterEvent absDetailEnterEvent, int i2, String str3, String str4, String str5) {
        SearchMetricsParam searchMetricsParam = new SearchMetricsParam();
        searchMetricsParam.setOrder(i);
        searchMetricsParam.setSearchKeyword(str);
        searchMetricsParam.setRid(str2);
        searchMetricsParam.setEnterFrom(LIZ(i2));
        searchMetricsParam.setEnterMethod(str3);
        searchMetricsParam.setSearchResultId(str4);
        searchMetricsParam.setListItemId(str5);
        searchMetricsParam.installToMetrics(absDetailEnterEvent);
        absDetailEnterEvent.post();
    }

    public static void LJIIIIZZ(View view, int i, String str, int i2, String str2, Music music, String str3, String str4) {
        String strLIZLLL = str2;
        C1176270gbe.LIZ(i, music.getMid(), view);
        if (TextUtils.isEmpty(strLIZLLL)) {
            strLIZLLL = C1176270gbe.LIZLLL();
        }
        EnterMusicDetailEvent enterMusicDetailEvent = new EnterMusicDetailEvent();
        enterMusicDetailEvent.LJJJJJ();
        enterMusicDetailEvent.LJJL = music.getMid();
        enterMusicDetailEvent.LIZJ = LIZ(i2);
        enterMusicDetailEvent.LJJJJJL();
        enterMusicDetailEvent.LJJJJL(String.valueOf(i));
        enterMusicDetailEvent.LJJLIIIJ = str4;
        enterMusicDetailEvent.LJJLIIIIJ = strLIZLLL;
        enterMusicDetailEvent.appendExtraParams(C0YR2.LJ(null, "enter_music_detail", LIZ(i2), C1184410gom.LIZ(view)));
        LIZLLL(i, str, strLIZLLL, enterMusicDetailEvent, i2, str3);
        LJIIJ(i2, music, str);
    }

    public static void LJIIJJI(View view, int i, String str, int i2, String str2, Aweme aweme, String str3, String str4) {
        String strLIZLLL;
        C1176270gbe.LIZ(i, str2, view);
        if (aweme != null) {
            strLIZLLL = aweme.getRequestId();
        } else {
            strLIZLLL = "";
        }
        if (TextUtils.isEmpty(strLIZLLL)) {
            strLIZLLL = C1176270gbe.LIZLLL();
        }
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        enterPersonalDetailEvent.LJJJJJ();
        String strLIZ = LIZ(i2);
        enterPersonalDetailEvent.LIZJ = strLIZ;
        enterPersonalDetailEvent.LLIIJI = strLIZ;
        enterPersonalDetailEvent.LJJLIIIJILLIZJL = strLIZLLL;
        enterPersonalDetailEvent.LJJLI = str2;
        enterPersonalDetailEvent.LJJJJJL();
        enterPersonalDetailEvent.LJJJJZ(aweme);
        enterPersonalDetailEvent.LJJJJZ = str;
        Intrinsics.checkNotNull(enterPersonalDetailEvent, "null cannot be cast to non-null type E of com.ss.android.ugc.aweme.metrics.AbsDetailEnterEvent");
        enterPersonalDetailEvent.LJJIL = aweme.getRequestId();
        enterPersonalDetailEvent.LJJLIIIJLLLLLLLZ = LIZ(i2);
        enterPersonalDetailEvent.appendExtraParams(C0YR2.LJ(aweme, "enter_personal_detail", LIZ(i2), null));
        LJ(i, str, strLIZLLL, enterPersonalDetailEvent, i2, "video_at", str3, str4);
        LJIILIIL(i2, strLIZLLL, str2);
    }

    public static void LJIIL(View view, String str, int i, String str2, int i2, String str3, String str4, Aweme aweme, String str5, String str6) {
        String strLIZLLL;
        String str7;
        C1176270gbe.LIZ(i, str3, view);
        if (aweme == null) {
            strLIZLLL = "";
        } else {
            strLIZLLL = aweme.getRequestId();
        }
        if (TextUtils.isEmpty(strLIZLLL)) {
            strLIZLLL = C1176270gbe.LIZLLL();
        }
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        enterPersonalDetailEvent.LJJJJJ();
        String strLIZ = LIZ(i2);
        enterPersonalDetailEvent.LIZJ = strLIZ;
        enterPersonalDetailEvent.LLIIJI = strLIZ;
        enterPersonalDetailEvent.LJJLIIIJILLIZJL = strLIZLLL;
        enterPersonalDetailEvent.LJJLI = str3;
        enterPersonalDetailEvent.LJJJJJL();
        if (!iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(aweme)) {
            str7 = "0";
        } else {
            str7 = ProfileManager.VERSION;
        }
        enterPersonalDetailEvent.LJJJJLI = str7;
        enterPersonalDetailEvent.LJJJJJL = iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(aweme, TokenCert.with("bpea-nearby_search_statistics_enter_personal_get_mob_distance_from_cache"));
        enterPersonalDetailEvent.LJJJJL = iNearbyServiceLIZIZ.getCurrentCityCode();
        enterPersonalDetailEvent.LJJJJZ(aweme);
        Map<String, String> mapLIZLLL = C0YR2.LIZLLL(aweme, "enter_personal_detail", LIZ(i2));
        HashMap map = (HashMap) mapLIZLLL;
        map.put("search_trace_button_type", str5);
        if (aweme.getAid() != null) {
            map.put("search_result_id", aweme.getAid());
        }
        if (C21629519e6.LJJJIL(aweme)) {
            map.put("enter_from", LIZ(i2));
            map.put("is_fullscreen", "0");
            map.put("token_type", SearchCardMobHelper.LIZLLL(aweme));
        }
        if (map.containsKey("search_params")) {
            try {
                map.put("hashtag_from_group_id", new JSONObject((String) map.get("search_params")).optString("hashtag_from_group_id", ""));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mob.SearchStatistics", "sendEnterPersonalDetail", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (str6 != null) {
            enterPersonalDetailEvent.LIZLLL("position_type", str6);
        }
        enterPersonalDetailEvent.LJ("search_params", GsonUtil.toJson(mapLIZLLL), InterfaceC1992507kW.LIZ);
        enterPersonalDetailEvent.appendExtraParams(mapLIZLLL);
        EventTrackingUtils.mergeBtmReportParams(enterPersonalDetailEvent, str, view);
        EventTrackingUtils.mergeSearchParamsFromDcm(enterPersonalDetailEvent, aweme.getDcmInfo(), Boolean.FALSE);
        LIZLLL(i, str2, strLIZLLL, enterPersonalDetailEvent, i2, str4);
        LJIILIIL(i2, strLIZLLL, str3);
    }

    public static void LJFF(final int i, final long j, final View view, final Aweme aweme, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9) {
        if (!str.equals("general_search") && !str.equals("search_result") && !str.equals("similar_videos") && !str.equals("ecommerce") && !str.equals("homepage_fresh_search") && !str.equals("others_homepage") && !str.equals("personal_homepage") && !str.equals("search_ecommerce") && !str.equals("photo_search") && C1168060gOP.LIZ(view.getContext()).LJJIIJ()) {
            return;
        }
        C1176270gbe.LIZ(i, aweme.getAid(), view);
        Task.call(new Callable() { // from class: X.0YB4

            /* renamed from: m, reason: collision with root package name */
            public final /* synthetic */ Map f2555m = null;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strValueOf;
                ShortAnswer shortAnswer;
                String str10;
                String str11;
                String str12;
                String str13;
                String str14;
                String logExtra;
                String creativeIdStr;
                Aweme aweme2 = aweme;
                String str15 = str;
                View view2 = view;
                String str16 = str5;
                String str17 = str2;
                int i2 = i;
                String str18 = str3;
                String str19 = str4;
                String str20 = str6;
                String str21 = str7;
                String str22 = str9;
                long j2 = j;
                Map map = this.f2555m;
                String str23 = str8;
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("request_id", C16EO.LJJIJ(aweme2));
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("feed_enter");
                mobClickObtain.setLabelName(str15);
                mobClickObtain.setValue(aweme2.getAid());
                mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
                MobClickHelper.onEvent(mobClickObtain);
                if (aweme2.videoAbstract != null && C0W41.LIZ(aweme2)) {
                    strValueOf = String.valueOf(aweme2.videoAbstract.getSectionsType());
                    shortAnswer = aweme2.videoAbstract.getShortAnswer();
                } else {
                    strValueOf = null;
                    shortAnswer = null;
                }
                FeedEnterMobEvent feedEnterMobEvent = new FeedEnterMobEvent(C1184410gom.LIZ(view2));
                feedEnterMobEvent.LJJIJIIJI(str15);
                feedEnterMobEvent.LJJJLZIJ(str16);
                feedEnterMobEvent.LJJIJIL(C16EO.LIZIZ(aweme2));
                feedEnterMobEvent.LJJZ(str17);
                feedEnterMobEvent.LJLI(C16EO.LIZIZ(aweme2));
                feedEnterMobEvent.LJJIFFI(aweme2.getAuthorUid());
                boolean zLIZ = C0W41.LIZ(aweme2);
                String str24 = ProfileManager.VERSION;
                if (zLIZ) {
                    str10 = ProfileManager.VERSION;
                } else {
                    str10 = null;
                }
                feedEnterMobEvent.LJJI("has_abstract", str10);
                if (shortAnswer == null || TextUtils.isEmpty(shortAnswer.getAnswerText())) {
                    str11 = "0";
                } else {
                    str11 = ProfileManager.VERSION;
                }
                feedEnterMobEvent.LJJI("has_summary_answer", str11);
                if (shortAnswer == null || TextUtils.isEmpty(shortAnswer.getContentText())) {
                    str12 = "0";
                } else {
                    str12 = ProfileManager.VERSION;
                }
                feedEnterMobEvent.LJJI("has_topic_sentence", str12);
                if (shortAnswer == null) {
                    str13 = "0";
                } else {
                    str13 = ProfileManager.VERSION;
                }
                feedEnterMobEvent.LJJI("is_search_selected", str13);
                feedEnterMobEvent.LJJI("has_part", strValueOf);
                feedEnterMobEvent.LJJI("pay_status", String.valueOf(aweme2.getSeriesPaidStatus()));
                feedEnterMobEvent.LJLIL(SearchAdDataService.LJI().getAdExtraData(C16EO.LIZIZ(aweme2)));
                if (str15.equals("search_result")) {
                    feedEnterMobEvent.LJJJJL();
                    feedEnterMobEvent.LJJJJLI();
                    feedEnterMobEvent.LJJJJJ();
                    feedEnterMobEvent.LJJJJJL();
                    feedEnterMobEvent.LJJJJLL();
                }
                if (aweme2.isAd() && C861680XkR.LIZ()) {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                    if (awemeRawAdLIZIZ == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
                        logExtra = "";
                    }
                    feedEnterMobEvent.LJLILLLLZI(logExtra);
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                    if (awemeRawAdLIZIZ2 == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                        creativeIdStr = "";
                    }
                    feedEnterMobEvent.LJLIIL(creativeIdStr);
                    feedEnterMobEvent.LJLZ("ad");
                    if (C877410YNk.LJIILJJIL(AwemeRawAdExtensions.LIZIZ(aweme2))) {
                        feedEnterMobEvent.LIZLLL("token_type", C877410YNk.LJIIJJI(AwemeRawAdExtensions.LIZIZ(aweme2)));
                        feedEnterMobEvent.LIZLLL("is_other_channel", "effective_ad");
                    }
                }
                if (i2 >= 0) {
                    feedEnterMobEvent.LJJLIIJ(Integer.valueOf(i2));
                }
                if (!TextUtils.isEmpty(str18)) {
                    feedEnterMobEvent.LJLI(str18);
                }
                if (!TextUtils.isEmpty(str19)) {
                    feedEnterMobEvent.LJLLILLLL(str19);
                }
                if (!TextUtils.isEmpty(str20)) {
                    feedEnterMobEvent.LJJZZI(str20);
                }
                if (!TextUtils.isEmpty(str21)) {
                    feedEnterMobEvent.LJJLL(str21);
                }
                if (!TextUtils.isEmpty(str22)) {
                    feedEnterMobEvent.LJLLJ(str22);
                }
                feedEnterMobEvent.LIZLLL("duration", String.valueOf(j2));
                if (map != null) {
                    feedEnterMobEvent.LIZLLL("search_params", GsonUtil.toJson(map));
                }
                feedEnterMobEvent.LIZLLL("mix_pic_type", C874000YAh.LIZJ(aweme2));
                if (!"".equals(str23)) {
                    feedEnterMobEvent.LIZLLL("is_fullscreen", str23);
                }
                String strLLLLLLZZ = C1IUN.LIZJ.LLLLLLZZ(aweme2);
                if (strLLLLLLZZ != null) {
                    feedEnterMobEvent.LJIJJ.put("video_tag", strLLLLLLZZ);
                }
                Intrinsics.checkNotNull(feedEnterMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
                if (C21629519e6.LJJJIL(aweme2)) {
                    feedEnterMobEvent.LJZ(SearchCardMobHelper.LIZLLL(aweme2));
                }
                feedEnterMobEvent.LIZLLL("has_note", C874000YAh.LJI(aweme2));
                if (aweme2.chapterList == null) {
                    str14 = "0";
                } else {
                    str14 = ProfileManager.VERSION;
                }
                feedEnterMobEvent.LIZLLL("has_chapter", str14);
                feedEnterMobEvent.LIZLLL("has_summary", C874000YAh.LJII(aweme2));
                feedEnterMobEvent.LIZLLL("has_fullsummary", C874000YAh.LJFF(aweme2));
                if (!aweme2.isEcomAweme()) {
                    str24 = "0";
                }
                feedEnterMobEvent.LIZLLL("is_ecom_aweme", str24);
                feedEnterMobEvent.appendExtraParams(C0YR2.LJ(aweme2, "feed_enter", str15, C1184410gom.LIZ(view2)));
                feedEnterMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(view2, aweme2));
                feedEnterMobEvent.post();
                return null;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }
}
