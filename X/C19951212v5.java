package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ml.infra.FeatureUserTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12v5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19951212v5 extends C19948612uf {
    public static boolean c;
    public static final C19951212v5 b = new C19951212v5();
    public static boolean d = true;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureUserTypeConfig fTypeUser;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeUser = features.getFTypeUser()) != null && fTypeUser.getEnable()) {
            C0ISE.LIZIZ.getClass();
            C0ISE.LIZJ = true;
            if (d) {
                d = false;
                C595102Dq.LIZ().LJIIJ(new InterfaceC594602Dl() { // from class: X.12v6
                    public static final Map<String, String> b = MapsKt__MapsKt.mapOf(new Pair("click_comment_button", "u_e_comment_cnt"), new Pair("video_play_finish", "u_finish_cnt"), new Pair("like", "u_clk_like_cnt"), new Pair("enter_personal_detail", "u_profile_cnt"), new Pair("enter_music_detail", "u_clk_music_cnt"), new Pair("follow", "u_clk_follow_cnt"), new Pair("post_comment", "u_comment_cnt"), new Pair("click_more_button", "u_clk_share_cnt"), new Pair("favourite_video", "u_clk_fav_cnt"), new Pair("poi_click", "u_clk_poi_cnt"), new Pair("livesdk_room_enter_success", "u_live_cnt"), new Pair("livesdk_live_duration", "u_live_dur"), new Pair("search_open_schema", "u_search_open_schema"), new Pair("search_back_to_feed", "u_search_back_to_feed"), new Pair("livesdk_live_play", "u_livesdk_live_play"));

                    @Override // X.InterfaceC594602Dl
                    public final Set<String> LIZ() {
                        return b.keySet();
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // X.InterfaceC594602Dl
                    public final void LIZIZ(String event, C19948512ue params) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(params, "params");
                        String str = b.get(event);
                        if (str == null) {
                            return;
                        }
                        switch (event.hashCode()) {
                            case -1311716065:
                                if (event.equals("search_open_schema")) {
                                    C0ISE.LIZIZ.LJI("enter_search_time", Long.valueOf(System.currentTimeMillis()), false);
                                    return;
                                }
                                break;
                            case -1115849514:
                                if (event.equals("livesdk_live_duration")) {
                                    C0ISE c0ise = C0ISE.LIZIZ;
                                    c0ise.LIZ(str, Integer.valueOf(C19948812uh.LIZLLL(params)), false);
                                    if (Intrinsics.areEqual(params.LJIIIZ("leave_type"), "leave_live")) {
                                        c0ise.LJI("enter_live_time", -1L, false);
                                        return;
                                    }
                                    return;
                                }
                                break;
                            case 241086145:
                                if (event.equals("search_back_to_feed")) {
                                    C0ISE.LIZIZ.LJI("enter_search_time", -1L, false);
                                    return;
                                }
                                break;
                            case 1499179894:
                                if (event.equals("livesdk_live_play")) {
                                    C0ISE.LIZIZ.LJI("enter_live_time", Long.valueOf(System.currentTimeMillis()), false);
                                    return;
                                }
                                break;
                        }
                        C0ISE.LIZIZ.LIZ(str, Float.valueOf(1.0f), false);
                    }
                });
            }
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureUserTypeConfig fTypeUser;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeUser = features.getFTypeUser()) == null || !fTypeUser.getEnable()) {
            return;
        }
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        C0ISE c0ise = C0ISE.LIZIZ;
        mapLIZLLL.put("u_vv_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_vv_cnt", 0)));
        mapLIZLLL.put("u_comment_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_comment_cnt", 0)));
        mapLIZLLL.put("u_profile_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_profile_cnt", 0)));
        mapLIZLLL.put("u_skip_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_skip_cnt", 0)));
        mapLIZLLL.put("u_continue_skip", Integer.valueOf(C19948712ug.LJ(c0ise, "u_continue_skip", 0)));
        mapLIZLLL.put("u_continue_skip_over4", Integer.valueOf(C19948712ug.LJ(c0ise, "u_continue_skip_over4", 0)));
        mapLIZLLL.put("u_e_comment_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_e_comment_cnt", 0)));
        mapLIZLLL.put("u_live_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_live_cnt", 0)));
        mapLIZLLL.put("u_live_dur", Integer.valueOf(C19948712ug.LJ(c0ise, "u_live_dur", 0)));
        mapLIZLLL.put("u_clk_like_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_clk_like_cnt", 0)));
        mapLIZLLL.put("u_finish_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_finish_cnt", 0)));
        mapLIZLLL.put("u_clk_follow_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_clk_follow_cnt", 0)));
        mapLIZLLL.put("u_clk_fav_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_clk_fav_cnt", 0)));
        mapLIZLLL.put("u_clk_poi_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_clk_poi_cnt", 0)));
        mapLIZLLL.put("u_clk_music_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_clk_music_cnt", 0)));
        mapLIZLLL.put("u_clk_share_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_clk_share_cnt", 0)));
        if (!c) {
            c = true;
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null) {
                c0ise.LJI("u_frd_cnt", Integer.valueOf(curUser.getFriendCount()), false);
                c0ise.LJI("u_follower_cnt", Integer.valueOf(curUser.getFollowerCount()), false);
                c0ise.LJI("u_following_cnt", Integer.valueOf(curUser.getFollowingCount()), false);
                c0ise.LJI("u_aweme_cnt", Integer.valueOf(curUser.getAwemeCount()), false);
                c0ise.LJI("u_fav_cnt", Integer.valueOf(curUser.getFavoritingCount()), false);
                c0ise.LJI("u_be_fav", Long.valueOf(curUser.getTotalFavorited()), false);
            }
        }
        mapLIZLLL.put("u_frd_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_frd_cnt", 0)));
        mapLIZLLL.put("u_follower_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_follower_cnt", 0)));
        mapLIZLLL.put("u_following_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_following_cnt", 0)));
        mapLIZLLL.put("u_aweme_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_aweme_cnt", 0)));
        mapLIZLLL.put("u_fav_cnt", Integer.valueOf(C19948712ug.LJ(c0ise, "u_fav_cnt", 0)));
        mapLIZLLL.put("u_be_fav", Integer.valueOf(C19948712ug.LJ(c0ise, "u_be_fav", 0)));
        long jCurrentTimeMillis2 = -1;
        if (C19948712ug.LJIIIIZZ(c0ise, "enter_search_time", 0L) > 0) {
            jCurrentTimeMillis = (System.currentTimeMillis() - C19948712ug.LJIIIIZZ(c0ise, "enter_search_time", 0L)) / 1000;
        } else {
            jCurrentTimeMillis = -1;
        }
        mapLIZLLL.put("u_enter_search_gap", Long.valueOf(jCurrentTimeMillis));
        if (C19948712ug.LJIIIIZZ(c0ise, "enter_live_time", 0L) > 0) {
            jCurrentTimeMillis2 = (System.currentTimeMillis() - C19948712ug.LJIIIIZZ(c0ise, "enter_live_time", 0L)) / 1000;
        }
        mapLIZLLL.put("u_enter_live_gap", Long.valueOf(jCurrentTimeMillis2));
    }
}
