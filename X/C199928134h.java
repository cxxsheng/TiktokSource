package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureAppExitTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.ml.utils.MLStatisticsUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.134h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199928134h extends C19948612uf implements InterfaceC19936012sd {
    public static boolean c;
    public static final C199928134h b = new C199928134h();
    public static boolean d = true;
    public static final String[] e = {"app_vv_cnt", "app_back_cnt", "app_background_cnt", "app_finish_cnt", "app_skip_cnt", "app_comment_cnt", "app_head_cnt", "app_like_cnt", "app_follow_cnt", "app_favourite_cnt", "app_music_cnt", "app_share_cnt", "app_dislike_cnt", "app_block_cnt"};
    public static final String[] f = {"app_home_hot_cnt", "app_home_follow_cnt", "app_home_familiar_cnt", "app_live_cnt", "app_shoot_cnt", "app_plus_cnt", "app_search_cnt", "app_friend_cnt", "app_message_cnt", "app_mine_cnt", "app_shop_cnt", "app_ad_clk_cnt"};
    public static final String[] g = {"app_bar_rs_show", "app_bar_rs_click", "app_bar_cd_show", "app_bar_cd_click", "app_bar_tp_show", "app_bar_tp_click", "app_bar_related_app_show", "app_bar_related_app_click", "app_bar_all_show", "app_bar_all_click", "app_anchor_live_show", "app_anchor_live_click", "app_anchor_shopping_show", "app_anchor_all_show", "app_anchor_all_click", "app_popview_show_cnt", "app_ff_waiting_time", "app_block_waiting_time", "app_first_waiting_time", "app_ff_interrupt_cnt", "app_block_interrupt_cnt", "app_first_interrupt_cnt"};
    public static final String[] h = {"hot_hard_ad_show", "hot_soft_ad_show", "hot_ec_live_show", "hot_life_live_show", "hot_live_click"};
    public static final String[] i = {"hot_vv_cnt", "hot_finish_cnt", "hot_block_cnt", "hot_skip_cnt", "hot_comment_cnt", "hot_head_cnt", "hot_like_cnt", "hot_follow_cnt", "hot_favourite_cnt", "hot_music_cnt", "hot_share_cnt", "hot_dislike_cnt", "hot_req_order"};

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureAppExitTypeConfig fTypeAppExit;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeAppExit = features.getFTypeAppExit()) != null && fTypeAppExit.getEnable()) {
            C19961712wm c19961712wm = C19961712wm.LIZIZ;
            c19961712wm.getClass();
            C19961712wm.LJIIIZ = true;
            if (d) {
                d = false;
                C595102Dq.LIZ().LJIIJ(new InterfaceC594602Dl() { // from class: X.134i
                    public static final Set<String> b = SetsKt__SetsKt.setOf((Object[]) new String[]{"bottom_bar_show", "bottom_bar_click", "feed_anchor_shopping_cart_show", "livesdk_live_show", "direct_first_frame", "livesdk_live_window_cover_click", "video_block", "video_play_quality", "video_play", "route_out_monitor_result", "route_back_monitor_result"});
                    public static final Map<String, String> c = MapsKt__MapsKt.mapOf(new Pair("click_comment_button", "app_comment_cnt"), new Pair("video_play_finish", "app_finish_cnt"), new Pair("video_block", "app_block_cnt"), new Pair("like", "app_like_cnt"), new Pair("enter_personal_detail", "app_head_cnt"), new Pair("enter_music_detail", "app_music_cnt"), new Pair("follow", "app_follow_cnt"), new Pair("click_more_button", "app_share_cnt"), new Pair("dislike", "app_dislike_cnt"), new Pair("favourite_video", "app_favourite_cnt"), new Pair("livesdk_room_enter_success", "app_live_cnt"), new Pair("click_back_quit", "app_back_cnt"), new Pair("realtime_click", "app_ad_clk_cnt"), new Pair("enter_homepage_hot", "app_home_hot_cnt"), new Pair("enter_homepage_follow", "app_home_follow_cnt"), new Pair("enter_homepage_familiar", "app_home_familiar_cnt"), new Pair("shoot", "app_shoot_cnt"), new Pair("plus_entrance_click", "app_plus_cnt"), new Pair("enter_search", "app_search_cnt"), new Pair("enter_homepage_friends", "app_friend_cnt"), new Pair("enter_homepage_message", "app_message_cnt"), new Pair("enter_personal_homepage", "app_mine_cnt"), new Pair("enter_homepage_ecom", "app_shop_cnt"), new Pair("bottom_bar_show", "app_bar_all_show"), new Pair("bottom_bar_click", "app_bar_all_click"), new Pair("anchor_entrance_show", "app_anchor_all_show"), new Pair("anchor_entrance_click", "app_anchor_all_click"), new Pair("life_anchor_entrance_show", "app_anchor_live_show"), new Pair("life_anchor_entrance_click", "app_anchor_live_click"), new Pair("popview_show", "app_popview_show_cnt"));
                    public static final Map<String, String> d = MapsKt__MapsKt.mapOf(new Pair("click_comment_button", "hot_comment_cnt"), new Pair("video_play_finish", "hot_finish_cnt"), new Pair("video_block", "hot_block_cnt"), new Pair("like", "hot_like_cnt"), new Pair("enter_personal_detail", "hot_head_cnt"), new Pair("enter_music_detail", "hot_music_cnt"), new Pair("follow", "hot_follow_cnt"), new Pair("click_more_button", "hot_share_cnt"), new Pair("dislike", "hot_dislike_cnt"), new Pair("favourite_video", "hot_favourite_cnt"));

                    @Override // X.InterfaceC594602Dl
                    public final Set<String> LIZ() {
                        return SetsKt___SetsKt.plus((Set) b, (Iterable) c.keySet());
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                    java.lang.NullPointerException
                     */
                    @Override // X.InterfaceC594602Dl
                    public final void LIZIZ(String event, C19948512ue params) {
                        float f2;
                        float f3;
                        float f4;
                        boolean z;
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(params, "params");
                        C19961712wm c19961712wm2 = C19961712wm.LIZIZ;
                        c19961712wm2.getClass();
                        if (!C19961712wm.LJIIIZ) {
                        }
                        String str = c.get(event);
                        if (str != null) {
                            c19961712wm2.LIZ(str, Float.valueOf(1.0f), false);
                        }
                        String str2 = d.get(event);
                        if (str2 != null && Intrinsics.areEqual("homepage_hot", params.LJIIIZ("enter_from"))) {
                            c19961712wm2.LIZ(str2, Float.valueOf(1.0f), false);
                        }
                        if (!b.contains(event)) {
                            return;
                        }
                        switch (event.hashCode()) {
                            case -1904927383:
                                if (event.equals("route_out_monitor_result")) {
                                    c19961712wm2.LJFF(params.LJIIIZ("route_out_type"), "last_route_out_type");
                                    c19961712wm2.LJFF(params.LJIIIZ("from_scene"), "last_route_out_from_scene");
                                    c19961712wm2.LJFF(params.LJIIIZ("target_app"), "last_target_app");
                                    c19961712wm2.LIZ("app_route_out_cnt", Float.valueOf(1.0f), false);
                                    String strLJIIIZ = params.LJIIIZ("route_out_type");
                                    if (strLJIIIZ == null) {
                                        strLJIIIZ = "";
                                    }
                                    switch (strLJIIIZ.hashCode()) {
                                        case -2023293482:
                                            if (strLJIIIZ.equals("recent_apps")) {
                                                c19961712wm2.LIZ("app_route_out_by_recent_apps", Float.valueOf(1.0f), false);
                                                break;
                                            }
                                            break;
                                        case -585030839:
                                            if (strLJIIIZ.equals("third_app")) {
                                                c19961712wm2.LIZ("app_route_out_by_third_app", Float.valueOf(1.0f), false);
                                                break;
                                            }
                                            break;
                                        case -417036516:
                                            if (strLJIIIZ.equals("screen_off")) {
                                                c19961712wm2.LIZ("app_route_out_by_screen_off", Float.valueOf(1.0f), false);
                                                break;
                                            }
                                            break;
                                        case 3015911:
                                            if (strLJIIIZ.equals("back")) {
                                                c19961712wm2.LIZ("app_route_out_by_back", Float.valueOf(1.0f), false);
                                                break;
                                            }
                                            break;
                                        case 3208415:
                                            if (strLJIIIZ.equals("home")) {
                                                c19961712wm2.LIZ("app_route_out_by_home", Float.valueOf(1.0f), false);
                                                break;
                                            }
                                            break;
                                    }
                                }
                                break;
                            case -1886261773:
                                if (event.equals("livesdk_live_window_cover_click") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_hot")) {
                                    c19961712wm2.LIZ("hot_live_click", Float.valueOf(1.0f), false);
                                    break;
                                }
                                break;
                            case -1832415740:
                                if (event.equals("route_back_monitor_result")) {
                                    c19961712wm2.LJFF(params.LJIIIZ("route_out_gap"), "last_route_out_gap");
                                    break;
                                }
                                break;
                            case -1617968008:
                                if (event.equals("video_play") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_hot")) {
                                    String strLJIIIZ2 = params.LJIIIZ("is_from_ad");
                                    if (Intrinsics.areEqual(strLJIIIZ2, ProfileManager.VERSION)) {
                                        f4 = 1.0f;
                                        z = false;
                                        c19961712wm2.LIZ("hot_soft_ad_show", Float.valueOf(1.0f), false);
                                    } else {
                                        f4 = 1.0f;
                                        z = false;
                                    }
                                    if (Intrinsics.areEqual(strLJIIIZ2, "2")) {
                                        c19961712wm2.LIZ("hot_hard_ad_show", Float.valueOf(f4), z);
                                        break;
                                    }
                                }
                                break;
                            case -497057848:
                                if (event.equals("direct_first_frame")) {
                                    float fLJ = params.LJ("fst_dur_total");
                                    c19961712wm2.LJI("app_first_waiting_time", Float.valueOf(fLJ), false);
                                    if (fLJ >= 1000.0f) {
                                        c19961712wm2.LIZ("app_first_interrupt_cnt", Float.valueOf(1.0f), false);
                                        break;
                                    }
                                }
                                break;
                            case 202178830:
                                if (event.equals("feed_anchor_shopping_cart_show")) {
                                    c19961712wm2.LIZ("app_anchor_shopping_show", Float.valueOf(params.LJ("real_show")), false);
                                    break;
                                }
                                break;
                            case 339968829:
                                if (event.equals("bottom_bar_show")) {
                                    String strLJIIIZ3 = params.LJIIIZ("bar_name");
                                    if (strLJIIIZ3 == null) {
                                        strLJIIIZ3 = "";
                                    }
                                    if (StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ3, (CharSequence) "related_search", false, 2, (Object) null)) {
                                        f3 = 1.0f;
                                        c19961712wm2.LIZ("app_bar_rs_show", Float.valueOf(1.0f), false);
                                    } else {
                                        f3 = 1.0f;
                                    }
                                    if (StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ3, (CharSequence) "compilation_detail", false, 2, (Object) null)) {
                                        c19961712wm2.LIZ("app_bar_cd_show", Float.valueOf(f3), false);
                                    }
                                    if (StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ3, (CharSequence) "trending_page", false, 2, (Object) null)) {
                                        c19961712wm2.LIZ("app_bar_tp_show", Float.valueOf(f3), false);
                                    }
                                    if (StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ3, (CharSequence) "related_xigua", false, 2, (Object) null) | StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ3, (CharSequence) "related_toutiao", false, 2, (Object) null) | StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ3, (CharSequence) "fan_qie_novel", false, 2, (Object) null)) {
                                        c19961712wm2.LIZ("app_bar_related_app_show", Float.valueOf(1.0f), false);
                                        break;
                                    }
                                }
                                break;
                            case 956314680:
                                if (event.equals("video_play_quality")) {
                                    float fLJ2 = params.LJ("duration");
                                    c19961712wm2.LIZ("app_ff_waiting_time", Float.valueOf(fLJ2), false);
                                    if (fLJ2 >= 150.0f) {
                                        c19961712wm2.LIZ("app_ff_interrupt_cnt", Float.valueOf(1.0f), false);
                                        break;
                                    }
                                }
                                break;
                            case 1369682889:
                                if (event.equals("video_block")) {
                                    float fLJ3 = params.LJ("duration");
                                    c19961712wm2.LIZ("app_block_waiting_time", Float.valueOf(fLJ3), false);
                                    if (fLJ3 >= 500.0f) {
                                        c19961712wm2.LIZ("app_block_interrupt_cnt", Float.valueOf(1.0f), false);
                                        break;
                                    }
                                }
                                break;
                            case 1499265855:
                                if (event.equals("livesdk_live_show") && Intrinsics.areEqual(params.LJIIIZ("enter_from_merge"), "homepage_hot")) {
                                    if (Intrinsics.areEqual(params.LJIIIZ("is_ecom_live"), ProfileManager.VERSION)) {
                                        c19961712wm2.LIZ("hot_ec_live_show", Float.valueOf(1.0f), false);
                                    }
                                    if (Intrinsics.areEqual(params.LJIIIZ("if_life"), ProfileManager.VERSION)) {
                                        c19961712wm2.LIZ("hot_life_live_show", Float.valueOf(1.0f), false);
                                        break;
                                    }
                                }
                                break;
                            case 1934435656:
                                if (event.equals("bottom_bar_click")) {
                                    String strLJIIIZ4 = params.LJIIIZ("bar_name");
                                    if (strLJIIIZ4 == null) {
                                        strLJIIIZ4 = "";
                                    }
                                    if (StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ4, (CharSequence) "related_search", false, 2, (Object) null)) {
                                        f2 = 1.0f;
                                        c19961712wm2.LIZ("app_bar_rs_click", Float.valueOf(1.0f), false);
                                    } else {
                                        f2 = 1.0f;
                                    }
                                    if (StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ4, (CharSequence) "compilation_detail", false, 2, (Object) null)) {
                                        c19961712wm2.LIZ("app_bar_cd_click", Float.valueOf(f2), false);
                                    }
                                    if (StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ4, (CharSequence) "trending_page", false, 2, (Object) null)) {
                                        c19961712wm2.LIZ("app_bar_tp_click", Float.valueOf(f2), false);
                                    }
                                    if (StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ4, (CharSequence) "related_xigua", false, 2, (Object) null) | StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ4, (CharSequence) "related_toutiao", false, 2, (Object) null) | StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ4, (CharSequence) "fan_qie_novel", false, 2, (Object) null)) {
                                        c19961712wm2.LIZ("app_bar_related_app_click", Float.valueOf(1.0f), false);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                MLCommonService.Companion.getClass();
                IMLCommonService iMLCommonService = C03W1.LIZ;
                C199928134h c199928134h = b;
                iMLCommonService.addCommonEventListener("app_back_quit", c199928134h);
                iMLCommonService.addCommonEventListener("app_background", c199928134h);
                C199927134g.LIZ(c19961712wm, 1);
            }
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String aid;
        String nickname;
        MLStatisticsUtils.OneDayInfo oneDayInfo;
        ArrayList<MLStatisticsUtils.OneOpenInfo> oneDayList;
        Aweme awemeLIZ;
        User author;
        Aweme awemeLIZ2;
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent type:");
        sb.append(type);
        sb.append(" aweme:");
        MLStatisticsUtils.OneOpenInfo oneOpenInfo = null;
        if (c19948512ue != null && (awemeLIZ2 = C19947612uV.LIZ(c19948512ue)) != null) {
            aid = awemeLIZ2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (c19948512ue != null && (awemeLIZ = C19947612uV.LIZ(c19948512ue)) != null && (author = awemeLIZ.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(type, "app_back_quit")) {
            c = true;
            C199926134f.LJIIJJI("exitType", 1);
            return;
        }
        if (!Intrinsics.areEqual(type, "app_background")) {
            return;
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (!appMonitor.isAppBackground()) {
            if (c) {
                C199927134g.LIZ(C19961712wm.LIZIZ, 3);
            } else {
                long lastTimeEnterBackground = appMonitor.getLastTimeEnterBackground();
                if (lastTimeEnterBackground > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - lastTimeEnterBackground;
                    C19961712wm c19961712wm = C19961712wm.LIZIZ;
                    c19961712wm.getClass();
                    if (jCurrentTimeMillis > C19961712wm.LIZJ) {
                        C199926134f.LJIIJJI("exitType", 2);
                        C199927134g.LIZ(c19961712wm, 2);
                    } else {
                        C199926134f.LJIIJJI("exitType", 0);
                    }
                }
            }
            c = false;
            return;
        }
        if (System.currentTimeMillis() - MLStatisticsUtils.LJ >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            ArrayList<MLStatisticsUtils.OneDayInfo> arrayList = MLStatisticsUtils.LIZIZ;
            if (arrayList != null && (oneDayInfo = (MLStatisticsUtils.OneDayInfo) CollectionsKt___CollectionsKt.last((List) arrayList)) != null && (oneDayList = oneDayInfo.getOneDayList()) != null) {
                oneOpenInfo = (MLStatisticsUtils.OneOpenInfo) CollectionsKt___CollectionsKt.last((List) oneDayList);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            MLStatisticsUtils.LIZLLL = jCurrentTimeMillis2;
            if (oneOpenInfo != null) {
                oneOpenInfo.setEndTime(jCurrentTimeMillis2);
            }
            MLStatisticsUtils.LJFF();
            MLStatisticsUtils.LJ = System.currentTimeMillis();
        }
        C19961712wm.LIZIZ.LIZ("app_background_cnt", Float.valueOf(1.0f), false);
        if (c) {
            return;
        }
        C199926134f.LJIIJJI("exitType", 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0369  */
    @Override // X.C19948612uf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig r15, com.ss.ugc.clientai.core.api.SmartInputData r16) {
        /*
            Method dump skipped, instructions count: 1025
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199928134h.LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig, com.ss.ugc.clientai.core.api.SmartInputData):void");
    }
}
