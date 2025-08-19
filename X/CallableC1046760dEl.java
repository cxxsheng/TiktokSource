package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowPassDiffService;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class CallableC1046760dEl<V> implements Callable {
    public final /* synthetic */ C1046700dEf a;

    public CallableC1046760dEl(C1046700dEf c1046700dEf) {
        this.a = c1046700dEf;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws JSONException {
        String str;
        String str2;
        int i;
        String str3;
        Integer intOrNull;
        String seriesId;
        String watchType;
        String roomId;
        String anchorId;
        String privacyStatus;
        String coPlayUserType;
        String coPlayBelongUserType;
        String coPlayOperateUser;
        String enterFrom;
        String tabName;
        String tabName2;
        String enterFrom2;
        String coPlayOperateUser2;
        String coPlayBelongUserType2;
        String coPlayUserType2;
        String privacyStatus2;
        String anchorId2;
        String roomId2;
        String watchType2;
        Integer numValueOf;
        C1046700dEf param = this.a;
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderLIZ = C1054590dRO.LIZ(param.LIZIZ, param.LIZJ);
        eventMapBuilderLIZ.appendParam("parent_comment_id", param.LJFF);
        eventMapBuilderLIZ.appendParam("one_level_comment_id", param.LJ);
        eventMapBuilderLIZ.appendParam("parent_position", param.LJI);
        eventMapBuilderLIZ.appendParam("relation_label_type", param.LJIILJJIL);
        eventMapBuilderLIZ.appendParam("label_type", param.LJIILIIL);
        eventMapBuilderLIZ.appendParam("duration", param.LJIIIZ);
        eventMapBuilderLIZ.appendParam("relation", param.LJIILLIIL);
        eventMapBuilderLIZ.appendParam("aweme_type", param.LIZLLL);
        eventMapBuilderLIZ.appendParam("contain_text", param.LJJIFFI);
        eventMapBuilderLIZ.appendParam("contain_emoji", param.LJJII);
        eventMapBuilderLIZ.appendParam("contain_gif", param.LJJIII);
        eventMapBuilderLIZ.appendParam("contain_image", param.LJJIIJ);
        eventMapBuilderLIZ.appendParam("contain_long_image", param.LJJIIJZLJL);
        eventMapBuilderLIZ.appendParam("contain_video", param.LJJIIZ);
        eventMapBuilderLIZ.appendParam("contain_mention", param.LJJIIZI);
        eventMapBuilderLIZ.appendParam("is_high_quality_comment", param.LJJJJJL);
        String str4 = "";
        if (TextUtils.isEmpty(param.LJIILL)) {
            str = "";
        } else {
            str = param.LJIILL;
        }
        eventMapBuilderLIZ.appendParam("comment_user_id", str);
        eventMapBuilderLIZ.appendParam("is_pic_inflow", param.LJJJJI ? 1 : 0);
        eventMapBuilderLIZ.appendParam("author_id", param.LJJJJIZL);
        C1044620dBJ.LIZ("from_page", param.LJJJJL, eventMapBuilderLIZ);
        eventMapBuilderLIZ.appendParamIfNotNull("comment_board_tab_name", param.LJJJJLI);
        eventMapBuilderLIZ.appendParamIfNotNull("creative_id", param.LJJJJLL);
        boolean z = param.LJJJJJ;
        String str5 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderLIZ.appendParam("is_author", str2);
        eventMapBuilderLIZ.appendParam("relation_tag", param.LJJJJZ);
        eventMapBuilderLIZ.appendParam("comment_relation_tag", param.LJJJJZI);
        eventMapBuilderLIZ.appendParam("is_comment_author", param.LJJJLIIL);
        eventMapBuilderLIZ.appendParam("comment_id", param.LJJL);
        eventMapBuilderLIZ.appendParam("contain_audio", param.LJJIJ);
        eventMapBuilderLIZ.appendParam("contain_live_image", param.LJJIJIIJI);
        String str6 = param.LJJIJIIJIL;
        if (str6 == null) {
            str6 = "0";
        }
        eventMapBuilderLIZ.appendParam("live_image_finished", str6);
        eventMapBuilderLIZ.appendParam("live_size", param.LJJIL);
        eventMapBuilderLIZ.appendParam("live_load_result", param.LJJIJIL);
        eventMapBuilderLIZ.appendParam("live_load_error_code", param.LJJIJL);
        eventMapBuilderLIZ.appendParam("live_load_duration", param.LJJIZ);
        eventMapBuilderLIZ.appendParam("live_video_duration", param.LJJIJLIJ);
        eventMapBuilderLIZ.appendParam("avatar_load_result", param.LJJJ);
        eventMapBuilderLIZ.appendParam("avatar_load_error_code", param.LJJJI);
        eventMapBuilderLIZ.appendParam("avatar_load_size", param.LJJJIL);
        eventMapBuilderLIZ.appendParam("avatar_load_duration", param.LJJJJ);
        eventMapBuilderLIZ.appendParam("is_ai_comment", param.LJJLIIIJILLIZJL ? 1 : 0);
        eventMapBuilderLIZ.appendParam("is_reply_ai_comment", param.LJJLIIIJJI ? 1 : 0);
        int i2 = param.LJJLIIIIJ;
        if (i2 == 1) {
            eventMapBuilderLIZ.appendParam("contain_vip_emoji", i2);
            eventMapBuilderLIZ.appendParam("livevip_status", param.LJJLIIIJ);
        }
        if (1 == param.LJJIJ) {
            if (param.LJJLI != null) {
                numValueOf = Integer.valueOf(FeedDescExternalKt.LJ(r0.longValue() / 1000.0d));
            } else {
                numValueOf = null;
            }
            eventMapBuilderLIZ.appendParam("audio_duration", numValueOf);
        }
        Integer num = param.LJIIZILJ;
        if (num != null) {
            eventMapBuilderLIZ.appendParam("xigua_video_source", num.intValue());
        }
        if (!TextUtils.isEmpty(param.LJII)) {
            eventMapBuilderLIZ.appendParam("secondary_comment_id", param.LJII);
            eventMapBuilderLIZ.appendParam("secondary_position", param.LJIIIIZZ);
        }
        int i3 = param.LJIIL;
        if (i3 != 0) {
            eventMapBuilderLIZ.appendParam("is_long_item", i3);
        }
        if (param.LJIJ != null) {
            Intrinsics.checkNotNull(eventMapBuilderLIZ);
            FeedLiveShareParams feedLiveShareParams = param.LJIJ;
            if (feedLiveShareParams != null) {
                watchType = feedLiveShareParams.getWatchType();
            } else {
                watchType = null;
            }
            if (!TextUtils.isEmpty(watchType)) {
                FeedLiveShareParams feedLiveShareParams2 = param.LJIJ;
                if (feedLiveShareParams2 != null) {
                    watchType2 = feedLiveShareParams2.getWatchType();
                } else {
                    watchType2 = null;
                }
                eventMapBuilderLIZ.appendParam("watch_type", watchType2);
            }
            FeedLiveShareParams feedLiveShareParams3 = param.LJIJ;
            if (feedLiveShareParams3 != null) {
                roomId = feedLiveShareParams3.getRoomId();
            } else {
                roomId = null;
            }
            if (!TextUtils.isEmpty(roomId)) {
                FeedLiveShareParams feedLiveShareParams4 = param.LJIJ;
                if (feedLiveShareParams4 != null) {
                    roomId2 = feedLiveShareParams4.getRoomId();
                } else {
                    roomId2 = null;
                }
                eventMapBuilderLIZ.appendParam("co_play_room_id", roomId2);
            }
            FeedLiveShareParams feedLiveShareParams5 = param.LJIJ;
            if (feedLiveShareParams5 != null) {
                anchorId = feedLiveShareParams5.getAnchorId();
            } else {
                anchorId = null;
            }
            if (!TextUtils.isEmpty(anchorId)) {
                FeedLiveShareParams feedLiveShareParams6 = param.LJIJ;
                if (feedLiveShareParams6 != null) {
                    anchorId2 = feedLiveShareParams6.getAnchorId();
                } else {
                    anchorId2 = null;
                }
                eventMapBuilderLIZ.appendParam("co_play_anchor_id", anchorId2);
            }
            FeedLiveShareParams feedLiveShareParams7 = param.LJIJ;
            if (feedLiveShareParams7 != null) {
                privacyStatus = feedLiveShareParams7.getPrivacyStatus();
            } else {
                privacyStatus = null;
            }
            if (!TextUtils.isEmpty(privacyStatus)) {
                FeedLiveShareParams feedLiveShareParams8 = param.LJIJ;
                if (feedLiveShareParams8 != null) {
                    privacyStatus2 = feedLiveShareParams8.getPrivacyStatus();
                } else {
                    privacyStatus2 = null;
                }
                eventMapBuilderLIZ.appendParam("co_play_privacy_status", privacyStatus2);
            }
            FeedLiveShareParams feedLiveShareParams9 = param.LJIJ;
            if (feedLiveShareParams9 != null) {
                coPlayUserType = feedLiveShareParams9.getCoPlayUserType();
            } else {
                coPlayUserType = null;
            }
            if (!TextUtils.isEmpty(coPlayUserType)) {
                FeedLiveShareParams feedLiveShareParams10 = param.LJIJ;
                if (feedLiveShareParams10 != null) {
                    coPlayUserType2 = feedLiveShareParams10.getCoPlayUserType();
                } else {
                    coPlayUserType2 = null;
                }
                eventMapBuilderLIZ.appendParam("co_play_user_type", coPlayUserType2);
            }
            FeedLiveShareParams feedLiveShareParams11 = param.LJIJ;
            if (feedLiveShareParams11 != null) {
                coPlayBelongUserType = feedLiveShareParams11.getCoPlayBelongUserType();
            } else {
                coPlayBelongUserType = null;
            }
            if (!TextUtils.isEmpty(coPlayBelongUserType)) {
                FeedLiveShareParams feedLiveShareParams12 = param.LJIJ;
                if (feedLiveShareParams12 != null) {
                    coPlayBelongUserType2 = feedLiveShareParams12.getCoPlayBelongUserType();
                } else {
                    coPlayBelongUserType2 = null;
                }
                eventMapBuilderLIZ.appendParam("co_play_belong_user_type", coPlayBelongUserType2);
            }
            FeedLiveShareParams feedLiveShareParams13 = param.LJIJ;
            if (feedLiveShareParams13 != null) {
                coPlayOperateUser = feedLiveShareParams13.getCoPlayOperateUser();
            } else {
                coPlayOperateUser = null;
            }
            if (!TextUtils.isEmpty(coPlayOperateUser)) {
                FeedLiveShareParams feedLiveShareParams14 = param.LJIJ;
                if (feedLiveShareParams14 != null) {
                    coPlayOperateUser2 = feedLiveShareParams14.getCoPlayOperateUser();
                } else {
                    coPlayOperateUser2 = null;
                }
                eventMapBuilderLIZ.appendParam("co_play_operate_user", coPlayOperateUser2);
            }
            FeedLiveShareParams feedLiveShareParams15 = param.LJIJ;
            if (feedLiveShareParams15 != null) {
                enterFrom = feedLiveShareParams15.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (!TextUtils.isEmpty(enterFrom)) {
                FeedLiveShareParams feedLiveShareParams16 = param.LJIJ;
                if (feedLiveShareParams16 != null) {
                    enterFrom2 = feedLiveShareParams16.getEnterFrom();
                } else {
                    enterFrom2 = null;
                }
                eventMapBuilderLIZ.appendParam("enter_from", enterFrom2);
            }
            FeedLiveShareParams feedLiveShareParams17 = param.LJIJ;
            if (feedLiveShareParams17 != null) {
                tabName = feedLiveShareParams17.getTabName();
            } else {
                tabName = null;
            }
            if (!TextUtils.isEmpty(tabName)) {
                FeedLiveShareParams feedLiveShareParams18 = param.LJIJ;
                if (feedLiveShareParams18 != null) {
                    tabName2 = feedLiveShareParams18.getTabName();
                } else {
                    tabName2 = null;
                }
                eventMapBuilderLIZ.appendParam("tab_name", tabName2);
            }
        }
        if (TextUtils.equals(param.LIZIZ, "comment_board")) {
            eventMapBuilderLIZ.appendParam("inner_pic_inflow", ProfileManager.VERSION);
        }
        String str7 = param.LJIJI;
        if (str7 != null) {
            eventMapBuilderLIZ.appendParam("comment_category", str7);
        }
        if (param.LJIJJ == 1) {
            eventMapBuilderLIZ.appendParam("is_long_comment", 1);
        }
        Integer num2 = param.LJIJJLI;
        if (num2 != null && num2.intValue() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderLIZ.appendParam("is_for_long_note", i);
        eventMapBuilderLIZ.appendParam("screen_dpi", String.valueOf(AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics().densityDpi));
        eventMapBuilderLIZ.appendParam("is_waterfall_detail", FamiliarStoryFlowPassDiffService.INSTANCE.storyFlowDetailPageMob(param.LJJLIIIJLJLI, Boolean.FALSE));
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(param.LIZJ);
        if (TextUtils.equals("playlet", param.LIZIZ)) {
            eventMapBuilderLIZ.appendParam("business", "playlet");
            if (awemeById != null && (seriesId = awemeById.getSeriesId()) != null) {
                str4 = seriesId;
            }
            eventMapBuilderLIZ.appendParam("playlet_id", str4);
        }
        String strLJ = C1054590dRO.LJ(awemeById, param.LIZIZ);
        if (strLJ != null && strLJ.length() != 0) {
            eventMapBuilderLIZ.appendParam("search_params", strLJ);
        }
        eventMapBuilderLIZ.appendParam("is_first_comment", param.LJJJZ);
        if (!TextUtils.isEmpty(null)) {
            eventMapBuilderLIZ.appendParam("search_result_id", (String) null);
        }
        if (!C1066960dlL.LIZ) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderLIZ.appendParam("is_fullscreen", str3);
        String str8 = param.LJIL;
        if (str8 != null && str8.length() != 0) {
            eventMapBuilderLIZ.appendParam("panel_type", param.LJIL);
        }
        String str9 = param.LJIIJJI;
        if (str9 != null && str9.length() != 0) {
            eventMapBuilderLIZ.appendParam("sort_log_id", param.LJIIJJI);
        }
        if (Integer.valueOf(param.LJJ) != null) {
            eventMapBuilderLIZ.appendParam("is_landscape_status", param.LJJ);
            if (!param.LJJI) {
                str5 = "0";
            }
            eventMapBuilderLIZ.appendParam("is_slide_video", str5);
        }
        for (Map.Entry entry : ((LinkedHashMap) C2379609Dz.LJ(AwemeService.LJIJI().getAwemeById(param.LIZJ))).entrySet()) {
            eventMapBuilderLIZ.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        String str10 = param.LJIILIIL;
        if (str10 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str10)) != null && intOrNull.intValue() == 16) {
            eventMapBuilderLIZ.appendParam("is_loyal_fans", 1);
        }
        for (Map.Entry entry2 : ((LinkedHashMap) param.LIZ).entrySet()) {
            if (StringUtilsKt.isNonNullOrEmpty((String) entry2.getKey())) {
                eventMapBuilderLIZ.appendParam((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null || (currentActivity = AhaUtil.Companion.activity().LIZIZ()) != null) {
            Intrinsics.checkNotNull(eventMapBuilderLIZ);
            C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
            InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(currentActivity, param.LIZIZ, param.LIZJ);
            c1067490dmC.getClass();
            C1068800doJ.LJFF(eventMapBuilderLIZ, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ), CollectionsKt__CollectionsKt.emptyList());
        }
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(param.LJJJLL)) {
            eventMapBuilderLIZ.appendParam("sort_tags", param.LJJJLL);
        }
        if (loaderUtil.isNotNullOrEmpty(param.LJJJLZIJ)) {
            eventMapBuilderLIZ.appendParam("parent_sort_tags", param.LJJJLZIJ);
        }
        Intrinsics.checkNotNull(eventMapBuilderLIZ);
        C1053220dPB.LIZ(eventMapBuilderLIZ, param.LJJLIIIJJIZ, SupportedCmtTrackChainEvents.COMMENT_DURATION);
        ArrayList<ITrackContext> arrayListLJFF = C1053220dPB.LJFF(param.LJJLIIIJJIZ);
        arrayListLJFF.add(new C1056030dTi(param.LIZIZ));
        arrayListLJFF.add(new C1046770dEm(param.LJJLIIIJL));
        if (C16EO.LJJJJIZL(param.LIZIZ)) {
            eventMapBuilderLIZ.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(param.LJIIJ));
            JSONObject jSONObjectLJJJJLL = C16EO.LJJJJLL(eventMapBuilderLIZ.builder());
            Intrinsics.checkNotNullExpressionValue(jSONObjectLJJJJLL, "transformParams(...)");
            C1053230dPC.LIZIZ("comment_duration", jSONObjectLJJJJLL, arrayListLJFF);
        } else {
            Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1053230dPC.LIZ("comment_duration", mapBuilder, arrayListLJFF);
        }
        C2304211F1c.LIZLLL("MOB_COMMENT_DURATION", param.LJJL);
        return null;
    }
}
